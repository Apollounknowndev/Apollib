//? if < 26.1 {
/*package dev.worldgen.apollib.client.gui.element.backport;

import net.minecraft.client.gui.ComponentPath;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.events.ContainerEventHandler;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.navigation.FocusNavigationEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.Nullable;

public abstract class AbstractScrollArea extends AbstractWidget implements ContainerEventHandler {
	private double scrollAmount;
	private static final Identifier SCROLLER_SPRITE = Identifier.withDefaultNamespace("widget/scroller");
	private static final Identifier SCROLLER_BACKGROUND_SPRITE = Identifier.withDefaultNamespace("widget/scroller_background");
	private boolean scrolling;
	@Nullable
	private GuiEventListener focused;
	private boolean isDragging;
	
	public AbstractScrollArea(int x, int y, int width, int height, Component title) {
		super(x, y, width, height, title);
	}
	
	@Override
	public final boolean isDragging() {
		return this.isDragging;
	}
	
	@Override
	public final void setDragging(boolean isDragging) {
		this.isDragging = isDragging;
	}
	
	@Override
	@Nullable
	public GuiEventListener getFocused() {
		return this.focused;
	}
	
	@Override
	public void setFocused(@Nullable GuiEventListener focused) {
		if (this.focused != null) {
			this.focused.setFocused(false);
		}
		if (focused != null) {
			focused.setFocused(true);
		}
		this.focused = focused;
	}
	
	@Override
	@Nullable
	public ComponentPath nextFocusPath(FocusNavigationEvent event) {
		return ContainerEventHandler.super.nextFocusPath(event);
	}
	
	@Override
	public boolean mouseClicked(double mouseX, double mouseY, int button) {
		boolean scrolling = this.updateScrolling(mouseX, mouseY, button);
		return ContainerEventHandler.super.mouseClicked(mouseX, mouseY, button) || scrolling;
	}
	
	@Override
	public boolean mouseReleased(double mouseX, double mouseY, int button) {
		super.mouseReleased(mouseX, mouseY, button);
		return ContainerEventHandler.super.mouseReleased(mouseX, mouseY, button);
	}
	
	@Override
	public boolean isFocused() {
		return ContainerEventHandler.super.isFocused();
	}
	
	@Override
	public void setFocused(boolean focused) {
		ContainerEventHandler.super.setFocused(focused);
	}
	
	public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
		if (!this.visible) {
			return false;
		} else {
			this.setScrollAmount(this.scrollAmount() - scrollY * this.scrollRate());
			return true;
		}
	}
	
	public boolean mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
		if (this.scrolling) {
			if (mouseY < (double)this.getY()) {
				this.setScrollAmount(0.0F);
			} else if (mouseY > (double)this.getBottom()) {
				this.setScrollAmount(this.maxScrollAmount());
			} else {
				double d = Math.max(1, this.maxScrollAmount());
				int i = this.scrollerHeight();
				double e = Math.max(1.0F, d / (double)(this.height - i));
				this.setScrollAmount(this.scrollAmount() + dragY * e);
			}
		}
		return ContainerEventHandler.super.mouseDragged(mouseX, mouseY, button, dragX, dragY);
	}
	
	public void onRelease(double mouseX, double mouseY) {
		this.scrolling = false;
	}
	
	public double scrollAmount() {
		return this.scrollAmount;
	}
	
	public void setScrollAmount(double scrollAmount) {
		this.scrollAmount = Mth.clamp(scrollAmount, 0.0F, this.maxScrollAmount());
	}
	
	public boolean updateScrolling(double mouseX, double mouseY, int button) {
		this.scrolling = this.scrollbarVisible() && this.isValidClickButton(button) && mouseX >= (double)this.scrollBarX() && mouseX <= (double)(this.scrollBarX() + 6) && mouseY >= (double)this.getY() && mouseY < (double)this.getBottom();
		return this.scrolling;
	}
	
	public void refreshScrollAmount() {
		this.setScrollAmount(this.scrollAmount);
	}
	
	public int maxScrollAmount() {
		return Math.max(0, this.contentHeight() - this.height);
	}
	
	protected boolean scrollbarVisible() {
		return this.maxScrollAmount() > 0;
	}
	
	protected int scrollerHeight() {
		return Mth.clamp((int)((float)(this.height * this.height) / (float)this.contentHeight()), 32, this.height - 8);
	}
	
	protected int scrollBarX() {
		return this.getRight() - 6;
	}
	
	protected int scrollBarY() {
		return Math.max(this.getY(), (int)this.scrollAmount * (this.height - this.scrollerHeight()) / this.maxScrollAmount() + this.getY());
	}
	
	protected void renderScrollbar(GuiGraphics guiGraphics) {
		if (this.scrollbarVisible()) {
			int i = this.scrollBarX();
			int j = this.scrollerHeight();
			int k = this.scrollBarY();
			guiGraphics.blitSprite(SCROLLER_BACKGROUND_SPRITE, i, this.getY(), 6, this.getHeight());
			guiGraphics.blitSprite(SCROLLER_SPRITE, i, k, 6, j);
		}
	}
	
	protected abstract int contentHeight();
	
	protected abstract double scrollRate();
}
*///? }