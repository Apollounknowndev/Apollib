package dev.worldgen.apollib.registry;

import com.mojang.serialization.Codec;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;

import java.util.function.Supplier;

public interface ApollibRegistrar {
	String modId();
	<T> Supplier<T> registerSupplier(Registry<? super T> registry, String name, Supplier<T> value);
	<T> T register(Registry<? super T> registry, String name, T value);
	<T> void registerRegistry(ResourceKey<Registry<T>> key, Codec<T> codec);
	void registerAll();
	
	default Identifier createId(String name) {
		return Identifier.fromNamespaceAndPath(this.modId(), name);
	}
}
