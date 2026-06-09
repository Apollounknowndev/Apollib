package dev.worldgen.apollib.config;

import net.fabricmc.loader.api.FabricLoader;
import net.msrandom.multiplatform.annotations.Actual;

import java.nio.file.Path;

public class ApollibConfigHolderActual {
	@Actual
	public static final Path CONFIG_DIRECTORY = FabricLoader.getInstance().getConfigDir();
}
