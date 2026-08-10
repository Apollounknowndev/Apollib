package dev.worldgen.apollib.client.gui.element;

import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;

import java.util.function.Consumer;

//? if >= 26.1
import net.minecraft.client.input.MouseButtonEvent;

public class ApollibSlider extends AbstractSliderButton {
	private final Component label;
	private final SliderConfig config;
	private final Consumer<Float> setter;
	
	public ApollibSlider(Component label, SliderConfig config, Consumer<Float> setter) {
		super(0, 0, 150, 20, computeMessage(label, config, initialSliderValue(config)), initialSliderValue(config));
		this.label = label;
		this.config = config;
		this.setter = setter;
	}
	
	@Override
	protected void updateMessage() {
		this.setMessage(computeMessage(this.label, this.config, this.value));
	}
	
	@Override
	protected void applyValue() {
		this.setter.accept(scaledValue(this.config, this.value));
	}
	
	//? if >= 26.1 {
	@Override
	public void onRelease(final MouseButtonEvent event) {
		super.onRelease(event);
		this.value = scaledValueToSlider(config, scaledValue(config, this.value));
	}//? } else {
	/*@Override
	public void onRelease(double mouseX, double mouseY) {
		super.onRelease(mouseX, mouseY);
		this.value = scaledValueToSlider(config, scaledValue(config, this.value));
	}
	*///? }
	
	public static float initialSliderValue(SliderConfig config) {
		return scaledValueToSlider(config, config.initial());
	}
	
	private static Component computeMessage(Component baseText, SliderConfig config, double sliderValue) {
		return baseText.copy().append(Component.literal(": " + sliderValueToString(config, sliderValue)));
	}
	
	private static String sliderValueToString(SliderConfig config, double sliderValue) {
		return valueToString(scaledValue(config, sliderValue));
	}
	
	private static float scaledValue(SliderConfig config, double sliderValue) {
		float valueInRange = Mth.lerp((float) sliderValue, config.start(), config.end());
		
		float step = config.step();
		float initialValue = config.initial();
		float deltaToInitial = valueInRange - initialValue;
		long stepsOutsideInitial = Math.round(deltaToInitial / step);
		float result = initialValue + stepsOutsideInitial * step;
		if (!isOutOfRange(config, result)) {
			return result;
		} else {
			long oneStepLess = stepsOutsideInitial - Mth.sign(stepsOutsideInitial);
			return initialValue + oneStepLess * step;
		}
	}
	
	private static boolean isOutOfRange(SliderConfig config, float sliderValue) {
		float sliderPos = scaledValueToSlider(config, sliderValue);
		return sliderPos < 0.0 || sliderPos > 1.0;
	}
	
	private static float scaledValueToSlider(SliderConfig config, float sliderValue) {
		return Mth.inverseLerp(sliderValue, config.start(), config.end());
	}
	
	private static String valueToString(float sliderValue) {
		sliderValue = Math.round(sliderValue * 10000) / 10000f;
		
		int intV = (int)sliderValue;
		return intV == sliderValue ? Integer.toString(intV) : Float.toString(sliderValue);
	}
	
	public record SliderConfig(float start, float end, float step, float initial) {}
}
