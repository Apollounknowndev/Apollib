package dev.worldgen.apollib;

import com.mojang.serialization.Codec;
import dev.worldgen.apollib.config.ApollibCopyable;
import dev.worldgen.apollib.config.ApollibConfigHolder;
import dev.worldgen.apollib.registry.ApollibRegistrar;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import java.nio.file.Path;
import java.util.function.UnaryOperator;

//? if fabric {
import net.fabricmc.loader.api.FabricLoader;
import dev.worldgen.apollib.platform.fabric.FabricApollibRegistrar;
//? } else {
/*import net.neoforged.fml.ModList;
import dev.worldgen.apollib.platform.neoforge.NeoforgeApollibRegistrar;
 *///? }

public class Apollib {
	public static final String MOD_ID = "apollib";
	
	public static ApollibRegistrar createRegistrar(String modId) {
		//? if fabric {
		return new FabricApollibRegistrar(modId);
		//? } else {
		/*return new NeoforgeApollibRegistrar(modId);
		 *///? }
	}
	
	public static <T extends ApollibCopyable<T>> ApollibConfigHolder<T> createConfigHolder(Identifier id, Path path, Codec<T> codec, T defaultState) {
		return new ApollibConfigHolder<>(id, path, codec, defaultState);
	}
	
	public static <T extends ApollibCopyable<T>> ApollibConfigHolder<T> createConfigHolder(Identifier id, UnaryOperator<Path> path, Codec<T> codec, T defaultState) {
		return new ApollibConfigHolder<>(id, path.apply(ApollibConfigHolder.CONFIG_DIRECTORY), codec, defaultState);
	}
	
	// Misc utility methods
	
	public static boolean isModLoaded(String id) {
		//? if fabric
		return FabricLoader.getInstance().isModLoaded(id);
		//? if neoforge
		//return ModList.get().isLoaded(id);
	}
	
	public static <T> Registry<T> registry(RegistryAccess registries, ResourceKey<? extends Registry<T>> key) {
		//? if >= 26.1
		return registries.lookupOrThrow(key);
		//? if < 26.1
		//return registries.registryOrThrow(key);
	}
}
