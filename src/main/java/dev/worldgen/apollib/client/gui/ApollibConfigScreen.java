package dev.worldgen.apollib.client.gui;

import com.google.gson.JsonElement;
import com.google.gson.stream.JsonWriter;
import com.mojang.serialization.JsonOps;
import dev.worldgen.apollib.Apollib;
import dev.worldgen.apollib.client.gui.element.ApollibRowHelper;
import dev.worldgen.apollib.config.ApollibCopyable;
import dev.worldgen.apollib.config.ApollibConfigHolder;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.layouts.GridLayout;
import net.minecraft.client.gui.layouts.HeaderAndFooterLayout;
import net.minecraft.client.gui.layouts.LinearLayout;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.Identifier;
import net.minecraft.util.GsonHelper;

import java.io.StringWriter;
import java.util.Comparator;
import java.util.function.Consumer;

//? if >= 26.1 {
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.ScrollableLayout;
import net.minecraft.client.renderer.RenderPipelines;
//? } else {
/*import dev.worldgen.apollib.client.gui.element.backport.ScrollableLayout;
import net.minecraft.client.gui.GuiGraphics;
import com.mojang.blaze3d.systems.RenderSystem;
*///? }

public class ApollibConfigScreen<T extends ApollibCopyable<T>> extends Screen {
	public static final Identifier BACKGROUND = Identifier.fromNamespaceAndPath(Apollib.MOD_ID, "background");
	
	protected final String modId;
	protected final Screen parent;
	protected final ApollibConfigHolder<T> configHolder;
	protected final Consumer<ApollibRowHelper> listBuilder;
	
	public T modifiedState;
	protected HeaderAndFooterLayout layout;
	protected ScrollableLayout bodyScroll;
	
	public ApollibConfigScreen(String modId, Screen parent, ApollibConfigHolder<T> configHolder, Consumer<ApollibRowHelper> listBuilder) {
		super(CommonComponents.EMPTY);
		this.modId = modId;
		this.parent = parent;
		this.configHolder = configHolder;
		this.modifiedState = this.configHolder.getState().copy();
		this.listBuilder = listBuilder;
	}
	
	@Override
	public void init() {
		this.layout = new HeaderAndFooterLayout(this);
		this.layout.addTitleHeader(text("title"), this.font);
		
		GridLayout body = new GridLayout();
		body.defaultCellSetting().padding(4, 4, 4, 0);
		ApollibRowHelper helper = new ApollibRowHelper(this, body.createRowHelper(2));
		this.listBuilder.accept(helper);
		this.bodyScroll = new ScrollableLayout(this.minecraft, body, this.layout.getContentHeight());
		this.layout.addToContents(this.bodyScroll);
		
		LinearLayout footer = this.layout.addToFooter(LinearLayout.horizontal().spacing(5));
		footer.addChild(create("done", b -> this.close(true)));
		footer.addChild(create("export", this::export));
		footer.addChild(create("back", b -> this.close(false)));
		
		this.layout.visitWidgets(this::addRenderableWidget);
		this.repositionElements();
	}
	
	protected Button create(String name, Button.OnPress onPress) {
		return Button
			.builder(Component.translatable("config.apollib." + name), onPress)
			.width(100)
			.tooltip(Tooltip.create(Component.translatable("config.apollib." + name + ".tooltip")))
			.build()
		;
	}
	
	@Override
	protected void repositionElements() {
		this.bodyScroll.arrangeElements();
		this.bodyScroll.setMaxHeight(this.layout.getContentHeight());
		this.layout.arrangeElements();
	}
	
	private void export(Button button) {
		try {
			JsonElement element = this.configHolder.getCodec().encodeStart(JsonOps.INSTANCE, this.modifiedState).result().get();
			StringWriter stringWriter = new StringWriter();
			JsonWriter jsonWriter = new JsonWriter(stringWriter);
			jsonWriter.setIndent("  ");
			GsonHelper.writeValue(jsonWriter, element, Comparator.naturalOrder());
			this.minecraft.keyboardHandler.setClipboard(stringWriter.toString());
		} catch (Exception e) {
			button.active = false;
			button.setTooltip(Tooltip.create(Component.literal("Cannot export due to an error. Please report this to the mod's bug report page.")));
		}
	}
	
	public Font getFont() {
		return this.font;
	}
	
	protected void close(boolean save) {
		if (save) {
			this.configHolder.setState(this.modifiedState);
			this.configHolder.save();
		}
		this.onClose();
	}
	
	@Override
	public void onClose() {
		this.minecraft.gui.setScreen(this.parent);
	}
	
	//? if >= 26.1 {
	@Override
	public void extractRenderState(GuiGraphicsExtractor guiGraphics, int f, int g, float tickDelta) {
		guiGraphics.blitSprite(RenderPipelines.GUI_TEXTURED, BACKGROUND, 0, 31, this.width, this.height - 62);
		super.extractRenderState(guiGraphics, f, g, tickDelta);
	}
	//? } else {
	/*@Override
	public void renderBackground(GuiGraphics graphics, int f, int g, float tickDelta) {
		super.renderBackground(graphics, f, g, tickDelta);
		RenderSystem.enableBlend();
		graphics.blitSprite(BACKGROUND, 0, 31, this.width, this.height - 62);
		RenderSystem.disableBlend();
	}
	*///? }
	
	public MutableComponent text(String name) {
		return Component.translatable(String.format("config.%s.%s", this.modId, name));
	}
}
