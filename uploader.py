import os
import requests
import json

# Per-mod: Update this for each mod!!!

MOD_ID = "apollib"
MOD_VERSION = "1.1.6"
CHANGELOG = """
- Added ability for Registrars to register dynamic registries
- Added `Apollib#isModLoaded` and `Apollib#registry` helper methods
"""
UPLOAD_VERSIONS = [
    ("fabric", "21.1"),
    ("neoforge", "21.1"),
    ("fabric", "26.1"),
    ("neoforge", "26.1"),
    ("fabric", "26.2"),
    ("neoforge", "26.2"),
]

MODRINTH_ID = "VDI2Ytax"
CURSEFORGE_ID = ""

RELEASE_TYPE = "release"

# Global: Should never need to be touched!

BASE_FOLDER = os.path.dirname(os.path.abspath(__file__))


MODRINTH_TOKEN = os.getenv('TOKEN_MR')
if not MODRINTH_TOKEN:
    raise EnvironmentError("MODRINTH_TOKEN is unset!")
MODRINTH_GAME_VERSIONS = {
    "21.1": ["1.21.1"],
    "26.1": ["26.1", "26.1.1", "26.1.2"],
    "26.2": ["26.2"]
}

# Code

def upload_modrinth(loader: str, version: str, file_path: str):

    game_versions = MODRINTH_GAME_VERSIONS.get(version)

    metadata = {
        "name": f"v{MOD_VERSION} ~ {loader.title()} {version}",
        "version_number": f"{MOD_VERSION}-{loader}-{version}",
        "project_id": MODRINTH_ID,
        "game_versions": game_versions,
        "loaders": [loader],
        "featured": True,
        "changelog": CHANGELOG,
        "version_type": RELEASE_TYPE,
        "file_parts": ["file"],
        "dependencies": []
    }

    with open(file_path, 'rb') as mod_file:
        response = requests.post(
            "https://api.modrinth.com/v2/version",
            headers={
                "Authorization": MODRINTH_TOKEN
            },
            files={
                'file': (os.path.basename(file_path), mod_file, 'application/java-archive'),
            },
            data={
                'data': json.dumps(metadata)
            }
        )

        name = f"MR {loader.title()} {version}: "

        if response.status_code == 200:
            print(name + "Success")
            print(response.json())
        else:
            print(name + f"Failed ({response.status_code})")
            print(response.text)

for modloader, game_version in UPLOAD_VERSIONS:
    mod_path = os.path.join(
        BASE_FOLDER,
        'versions',
        f'{game_version}-{modloader}',
        'build',
        'libs',
        f'{MOD_ID}-{MOD_VERSION}-{modloader}-{game_version}.jar'
    )

    if not os.path.exists(mod_path):
        print(f"File not found, skipping: {mod_path}")
        continue

    upload_modrinth(modloader, game_version, mod_path)

input("Press any key to close")