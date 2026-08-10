package dev.worldgen.apollib.client.gui.element;

import dev.worldgen.apollib.client.gui.ApollibConfigScreen;
import dev.worldgen.apollib.client.gui.element.ApollibSlider.SliderConfig;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.components.*;
import net.minecraft.client.gui.layouts.GridLayout;
import net.minecraft.client.gui.layouts.SpacerElement;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.StringRepresentable;

import java.util.function.Consumer;

public class ApollibRowHelper {
	private final ApollibConfigScreen<?> screen;
	private final Font font;
	private final GridLayout.RowHelper wrapped;
	
	public ApollibRowHelper(ApollibConfigScreen<?> screen, GridLayout.RowHelper wrapped) {
		this.screen = screen;
		this.font = screen.getFont();
		this.wrapped = wrapped;
	}
	
	public ApollibConfigScreen<?> screen() {
		return this.screen;
	}
	
	public Font font() {
		return this.font;
	}
	
	public GridLayout.RowHelper wrapped() {
		return this.wrapped;
	}
	
	public MutableComponent text(String name) {
		return this.screen.text(name);
	}
	
	public MutableComponent option(String name) {
		return this.screen.text("option." + name);
	}
	
	
	
	
	
	public void spacer() {
		this.wrapped.addChild(SpacerElement.height(4), 2);
	}
	
	public Builder<StringWidget> singleLineText(String name) {
		return builder(new StringWidget(this.text(name), this.font), name);
	}
	
	public Builder<MultiLineTextWidget> multiLineText(String name) {
		return builder(new MultiLineTextWidget(this.text(name), this.font), name);
	}
	
	public Builder<CycleButton<Boolean>> booleanButton(String name, Consumer<Boolean> setter, boolean initial) {
		CycleButton<Boolean> button = CycleButton.onOffBuilder(initial).create(option(name), (__, bool) -> setter.accept(bool));
		return optionBuilder(button, name);
	}
	
	public <T extends StringRepresentable> Builder<CycleButton<T>> enumButton(String name, Consumer<T> setter, T initial, T[] values) {
		//? if >= 26.1
		CycleButton<T> button = CycleButton.builder(t -> Component.literal(t.getSerializedName()), initial).withValues(values).create(option(name), (__, t) -> setter.accept(t));
		//? if < 26.1
		//CycleButton<T> button = CycleButton.<T>builder(t -> Component.literal(t.getSerializedName())).withInitialValue(initial).withValues(values).create(option(name), (__, t) -> setter.accept(t));
		
		return optionBuilder(button, name);
	}
	
	public Builder<ApollibSlider> doubleSlider(String name, float start, float end, float step, Consumer<Float> setter, float initial) {
		ApollibSlider slider = new ApollibSlider(option(name), new SliderConfig(start, end, step, initial), setter);
		return optionBuilder(slider, name);
	}
	
	public Builder<ApollibSlider> intSlider(String name, int start, int end, int step, Consumer<Float> setter, int initial) {
		ApollibSlider slider = new ApollibSlider(option(name), new SliderConfig(start, end, step, initial), setter);
		return optionBuilder(slider, name);
	}
	
	
	
	
	
	public <T extends AbstractWidget> Builder<T> optionBuilder(T widget, String name) {
		return new Builder<>(widget, "option." + name);
	}
	
	public <T extends AbstractWidget> Builder<T> builder(T widget, String name) {
		return new Builder<>(widget, name);
	}
	
	public <T extends AbstractWidget> T addSmall(T element) {
		return this.wrapped.addChild(element);
	}
	
	public <T extends AbstractWidget> T addBig(T element) {
		return this.wrapped.addChild(element, 2);
	}
	
	public class Builder<T extends AbstractWidget> {
		protected final T widget;
		protected final String name;
		protected boolean fixedWidth = true;
		
		public Builder(T widget, String name) {
			this.widget = widget;
			this.name = name;
		}
		
		public Builder<T> withTooltip() {
			this.widget.setTooltip(Tooltip.create(text(this.name).copy()));
			return this;
		}
		
		public Builder<T> withTooltip(Object defaultValue) {
			this.widget.setTooltip(Tooltip.create(
				text(this.name + ".tooltip")
				.append(CommonComponents.NEW_LINE)
				.append(Component.translatable("config.apollib.default"))
				.append(Component.literal(defaultValue.toString()).withStyle(ChatFormatting.YELLOW))
			));
			return this;
		}
		
		public Builder<T> format(ChatFormatting formatting) {
			this.widget.setMessage(this.widget.getMessage().copy().withStyle(formatting));
			return this;
		}
		
		public Builder<T> variableWidth() {
			this.fixedWidth = false;
			return this;
		}
		
		public Builder<T> modifyWidget(Consumer<T> consumer) {
			consumer.accept(this.widget);
			return this;
		}
		
		public void addSmall() {
			if (this.fixedWidth) {
				this.widget.setWidth(150);
			}
			ApollibRowHelper.this.addSmall(this.widget);
		}
		
		public void addBig() {
			if (this.fixedWidth) {
				this.widget.setWidth(310);
			}
			ApollibRowHelper.this.addBig(this.widget);
		}
	}
}
