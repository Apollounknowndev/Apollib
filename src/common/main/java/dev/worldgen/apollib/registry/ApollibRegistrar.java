package dev.worldgen.apollib.registry;

import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;

import java.util.function.Supplier;

public interface ApollibRegistrar {
	String modId();
	<T> Supplier<T> register(Registry<? super T> registry, String name, Supplier<T> value);
	<T> T register(Registry<? super T> registry, String name, T value);
	void registerAll();
	
	default Identifier createId(String name) {
		return Identifier.fromNamespaceAndPath(this.modId(), name);
	}
}
