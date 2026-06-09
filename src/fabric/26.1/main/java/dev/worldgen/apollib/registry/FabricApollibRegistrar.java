package dev.worldgen.apollib.registry;

import net.minecraft.core.Registry;

import java.util.function.Supplier;

public record FabricApollibRegistrar(String modId) implements ApollibRegistrar {
	public <T> Supplier<T> register(Registry<? super T> registry, String name, Supplier<T> value) {
		return () -> Registry.register(registry, this.createId(name), value.get());
	}
	
	public <T> T register(Registry<? super T> registry, String name, T value) {
		return Registry.register(registry, this.createId(name), value);
	}
	
	public void registerAll() {
	
	}
}
