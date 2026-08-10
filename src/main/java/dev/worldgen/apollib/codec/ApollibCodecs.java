package dev.worldgen.apollib.codec;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;

import java.util.Map;
import java.util.Optional;

public class ApollibCodecs {
	public static <A> CommentedMapCodec<A> commented(Codec<A> delegate, String key, String comment) {
		return commented(delegate.fieldOf(key), key, comment);
	}
	
	public static <A> CommentedMapCodec<A> optionalCommented(Codec<A> delegate, A fallback, String key, String comment) {
		return commented(delegate.fieldOf(key).orElse(fallback), key, comment);
	}
	
	public static <A> CommentedMapCodec<Optional<A>> lenientOptionalCommented(Codec<A> delegate, String key, String comment) {
		return commented(delegate.lenientOptionalFieldOf(key), key, comment);
	}
	
	public static <A> CommentedMapCodec<A> commented(MapCodec<A> delegate, String key, String comment) {
		return new CommentedMapCodec<>(delegate, key, comment);
	}
	
	public static <K, V> CommentedUnboundedMapCodec<K, V> commentedUnboundedMap(Codec<K> keyCodec, Codec<V> elementCodec, Map<K, String> comments) {
		return  new CommentedUnboundedMapCodec<>(keyCodec, elementCodec, comments);
	}
}
