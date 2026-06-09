package dev.worldgen.apollib;

import dev.worldgen.apollib.registry.ApollibRegistrar;
import dev.worldgen.apollib.registry.FabricApollibRegistrar;
import net.msrandom.multiplatform.annotations.Actual;

public class ApollibActual {
	@Actual
	public static ApollibRegistrar createRegistrar(String modId) {
		return new FabricApollibRegistrar(modId);
	}
}
