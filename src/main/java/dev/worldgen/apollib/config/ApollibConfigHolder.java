package dev.worldgen.apollib.config;

import com.google.gson.JsonParseException;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import de.marhali.json5.Json5Element;
import de.marhali.json5.stream.Json5Lexer;
import de.marhali.json5.stream.Json5Parser;
import dev.worldgen.apollib.codec.Json5Ops;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;

//? if fabric {
import net.fabricmc.loader.api.FabricLoader;
//? } else {
/*import net.neoforged.fml.loading.FMLPaths;
*///? }

public class ApollibConfigHolder<T extends ApollibCopyable<T>> {
	public static final Logger LOGGER = LoggerFactory.getLogger("apollib");
	//? if fabric {
	public static final Path CONFIG_DIRECTORY = FabricLoader.getInstance().getConfigDir();
	//? } else {
	/*public static final Path CONFIG_DIRECTORY = FMLPaths.CONFIGDIR.get();
	 *///? }
	
	private final Identifier id;
	private final Path path;
	private final Codec<T> codec;
	private T state;
	
	public ApollibConfigHolder(Identifier id, Path path, Codec<T> codec, T defaultState) {
		this.id = id;
		this.path = path;
		this.codec = codec;
		this.state = defaultState;
	}
	
	public Codec<T> getCodec() {
		return this.codec;
	}
	
	public T getState() {
		return this.state;
	}
	
	public void setState(T state) {
		this.state = state;
	}
	
	public void load() {
		if (!Files.isRegularFile(this.path)) {
			this.save();
		}
		
		try (BufferedReader reader = Files.newBufferedReader(this.path)) {
			Json5Element json = Json5Parser.parse(new Json5Lexer(reader, Json5Ops.OPTIONS));
			DataResult<T> parsed = codec.parse(Json5Ops.INSTANCE, json);
			Optional<T> result = parsed.result();
			if (result.isPresent()) {
				this.state = result.get();
				this.save();
			} else {
				throw new JsonParseException("Invalid codec");
			}
		} catch (JsonParseException e) {
			LOGGER.error("Couldn't load {} config file, loading default config.", this.id);
		} catch (Exception e) {
			LOGGER.error(e.getLocalizedMessage());
			throw new RuntimeException(e);
		}
	}
	
	public void save() {
		try (BufferedWriter writer = Files.newBufferedWriter(this.path)) {
			Optional<Json5Element> element = this.codec.encodeStart(Json5Ops.INSTANCE, this.state).result();
			if (element.isEmpty()) {
				LOGGER.error("Couldn't save {} config file, any changes made will not be saved.", this.id);
				return;
			}
			writer.write(element.get().toString(Json5Ops.OPTIONS));
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}
}
