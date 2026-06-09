package dev.worldgen.apollib.registry;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public final class NeoforgeApollibRegistrar implements ApollibRegistrar {
	private final String modId;
	private final Map<ResourceKey, DeferredRegister> registerCache;
	
	public NeoforgeApollibRegistrar(String modId) {
		this.modId = modId;
		this.registerCache = new HashMap<>();
	}
	
	public <T> Supplier<T> register(Registry<? super T> registry, String name, Supplier<T> value) {
		return this.registerCache.computeIfAbsent(registry.key(), key -> DeferredRegister.create(registry.key().identifier(), this.modId)).register(name, value);
	}
	
	public <T> T register(Registry<? super T> registry, String name, T value) {
		this.registerCache.computeIfAbsent(registry.key(), key -> DeferredRegister.create(registry.key().identifier(), this.modId)).register(name, () -> value);
		return value;
	}
	
	public void registerAll() {
		ModContainer container = ModList.get().getModContainerById(this.modId).get();
		IEventBus bus = container.getEventBus();
		this.registerCache.values().forEach(bus::register);
	}
	
	@Override
	public String modId() {
		return modId;
	}
}
