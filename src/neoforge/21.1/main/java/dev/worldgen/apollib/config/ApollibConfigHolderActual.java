package dev.worldgen.apollib.config;

import net.msrandom.multiplatform.annotations.Actual;
import net.neoforged.fml.loading.FMLPaths;

import java.nio.file.Path;

public class ApollibConfigHolderActual {
	@Actual
	public static final Path CONFIG_DIRECTORY = FMLPaths.CONFIGDIR.get();
}
