package dev.worldgen.apollib;

import dev.worldgen.apollib.registry.ApollibRegistrar;
import dev.worldgen.apollib.registry.NeoforgeApollibRegistrar;
import net.msrandom.multiplatform.annotations.Actual;

public class ApollibActual {
	@Actual
	public static ApollibRegistrar createRegistrar(String modId) {
		return new NeoforgeApollibRegistrar(modId);
	}
}
