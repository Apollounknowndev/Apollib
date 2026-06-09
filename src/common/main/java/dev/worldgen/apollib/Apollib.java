package dev.worldgen.apollib;

import com.mojang.serialization.Codec;
import dev.worldgen.apollib.config.ApollibCopyable;
import dev.worldgen.apollib.config.ApollibConfigHolder;
import dev.worldgen.apollib.registry.ApollibRegistrar;
import net.minecraft.resources.Identifier;
import net.msrandom.multiplatform.annotations.Expect;

import java.nio.file.Path;
import java.util.function.UnaryOperator;

public class Apollib {
	public static final String MOD_ID = "apollib";
	
	@Expect public static ApollibRegistrar createRegistrar(String modId);
	
	public static <T extends ApollibCopyable<T>> ApollibConfigHolder<T> createConfigHolder(Identifier id, UnaryOperator<Path> path, Codec<T> codec, T defaultState) {
		return new ApollibConfigHolder<>(id, path, codec, defaultState);
	}
}
