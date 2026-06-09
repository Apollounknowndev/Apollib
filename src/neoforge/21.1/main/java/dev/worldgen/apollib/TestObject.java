package dev.worldgen.apollib;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.worldgen.apollib.codec.ApollibCodecs;
import dev.worldgen.apollib.config.ApollibCloneable;

public record TestObject(String name, int color) implements ApollibCloneable {
	public static final TestObject OBJECT = new TestObject("Hai :3", 0x55ff55);
	
	public static final Codec<TestObject> CODEC = RecordCodecBuilder.create(i -> i.group(
		ApollibCodecs.commented(Codec.STRING, "name", "the name of this object.").forGetter(TestObject::name),
		ApollibCodecs.commented(Codec.INT, "color", "the color REEEEEE").forGetter(TestObject::color)
	).apply(i, TestObject::new));


	@Override
	public TestObject clone() {
		try {
			return (TestObject) super.clone();
		} catch (CloneNotSupportedException e) {
			throw new AssertionError();
		}
	}
}
