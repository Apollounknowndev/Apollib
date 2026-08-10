//? if fabric {
package dev.worldgen.apollib.platform.fabric;

import com.mojang.serialization.Codec;
import dev.worldgen.apollib.registry.ApollibRegistrar;
import net.fabricmc.fabric.api.event.registry.DynamicRegistries;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;

import java.util.function.Supplier;

public record FabricApollibRegistrar(String modId) implements ApollibRegistrar {
	public <T> Supplier<T> registerSupplier(Registry<? super T> registry, String name, Supplier<T> value) {
		return () -> Registry.register(registry, this.createId(name), value.get());
	}
	
	public <T> T register(Registry<? super T> registry, String name, T value) {
		return Registry.register(registry, this.createId(name), value);
	}
	
	@Override
	public <T> void registerRegistry(ResourceKey<Registry<T>> key, Codec<T> codec) {
		DynamicRegistries.register(key, codec);
	}
	
	public void registerAll() {
	
	}
}
//? }