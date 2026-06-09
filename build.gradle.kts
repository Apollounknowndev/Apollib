import earth.terrarium.cloche.cloche

plugins {
    kotlin("jvm") version "2.1.0"
    id("earth.terrarium.cloche") version "0.18.14"
}

repositories {
    cloche {
        mavenNeoforgedMeta()
        mavenNeoforged()
        mavenForge()
        mavenFabric()
        mavenParchment()
        librariesMinecraft()
        main()
    }
    mavenLocal()
    mavenCentral()
}

group = "dev.worldgen.apollib"
version = "1.0.0"

cloche {
    metadata {
        modId = "apollib"
        name = "Apollib"
        description = "A small config library for Apollo's mods."
        license = "MIT"
        icon = "pack.png"

        author("Apollo")
    }

    common {
        dependencies {
            implementation("de.marhali:json5-java:3.0.0")
        }
    }

    val sharedOld = common("shared:21.1") {}
    val sharedNew = common("shared:26.1") {}
    //val sharedBleedingEdge = common("shared:26.2") {}

    fabric("fabric:21.1") {
        dependsOn(sharedOld)

        loaderVersion = "0.19.2"
        minecraftVersion = "1.21.1"

        mappings {
            official()
            custom(minecraftVersion.map {
                project.dependencies.create(files("mappings/21.1.tiny"))
            })
        }

        dependencies {
            fabricApi("0.116.12")

            include("de.marhali:json5-java:3.0.0")
        }

        includedClient()
        runs {
            client()
            server()
        }
    }

    fabric("fabric:26.1") {
        dependsOn(sharedNew)

        loaderVersion = "0.19.2"
        minecraftVersion = "26.1.2"

        dependencies {
            fabricApi("0.151.0")

            include("de.marhali:json5-java:3.0.0")
        }

        includedClient()
        runs {
            client()
            server()
        }
    }

    neoforge("neoforge:21.1") {
        dependsOn(sharedOld)

        loaderVersion = "21.1.222"
        minecraftVersion = "1.21.1"

        mappings {
            official()
            custom(minecraftVersion.map {
                project.dependencies.create(files("mappings/21.1.tiny"))
            })
        }

        dependencies {
            legacyClasspath("de.marhali:json5-java:3.0.0")
            include("de.marhali:json5-java:3.0.0")
        }

        runs {
            client()
            server()
        }
    }

    neoforge("neoforge:26.1") {
        dependsOn(sharedNew)

        loaderVersion = "26.1.2.71"
        minecraftVersion = "26.1.2"

        dependencies {
            legacyClasspath("de.marhali:json5-java:3.0.0")
            include("de.marhali:json5-java:3.0.0")
        }

        runs {
            client()
            server()
        }
    }
}