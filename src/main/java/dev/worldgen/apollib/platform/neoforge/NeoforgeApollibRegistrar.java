//? if neoforge {
/*package dev.worldgen.apollib.platform.neoforge;

import com.mojang.serialization.Codec;
import dev.worldgen.apollib.registry.ApollibRegistrar;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.registries.DataPackRegistryEvent;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Supplier;

public final class NeoforgeApollibRegistrar implements ApollibRegistrar {
	private final String modId;
	private final Map<ResourceKey, DeferredRegister> registerCache;
	private final List<Consumer<DataPackRegistryEvent.NewRegistry>> dynamicRegistries;
	
	public NeoforgeApollibRegistrar(String modId) {
		this.modId = modId;
		this.registerCache = new HashMap<>();
		this.dynamicRegistries = new ArrayList<>();
	}
	
	public <T> Supplier<T> registerSupplier(Registry<? super T> registry, String name, Supplier<T> value) {
		return this.registerCache.computeIfAbsent(registry.key(), key -> DeferredRegister.create(registry.key().identifier(), this.modId)).register(name, value);
	}
	
	public <T> T register(Registry<? super T> registry, String name, T value) {
		this.registerCache.computeIfAbsent(registry.key(), key -> DeferredRegister.create(registry.key().identifier(), this.modId)).register(name, () -> value);
		return value;
	}
	
	@Override
	public <T> void registerRegistry(ResourceKey<Registry<T>> key, Codec<T> codec) {
		this.dynamicRegistries.add(event -> event.dataPackRegistry(key, codec));
	}
	
	public void registerAll() {
		ModContainer container = ModList.get().getModContainerById(this.modId).get();
		IEventBus bus = container.getEventBus();
		this.registerCache.values().forEach(deferredRegister -> deferredRegister.register(bus));
		bus.addListener((DataPackRegistryEvent.NewRegistry event) -> {
			this.dynamicRegistries.forEach(consumer -> consumer.accept(event));
		});
	}
	
	@Override
	public String modId() {
		return modId;
	}
}
*///? }