//? if < 26.1 {
/*package dev.worldgen.apollib.client.gui.element.backport;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.layouts.Layout;
import net.minecraft.client.gui.layouts.LayoutElement;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.network.chat.CommonComponents;
import org.jetbrains.annotations.Nullable;

public class ScrollableLayout implements Layout {
	final Layout content;
	private final Container container;
	private int minWidth;
	private int maxHeight;
	
	public ScrollableLayout(Minecraft minecraft, Layout content, int height) {
		this.content = content;
		this.container = new Container(minecraft, 0, height);
	}
	
	public void setMinWidth(int minWidth) {
		this.minWidth = minWidth;
		this.container.setWidth(Math.max(this.content.getWidth(), minWidth));
	}
	
	public void setMaxHeight(int maxHeight) {
		this.maxHeight = maxHeight;
		this.container.setHeight(Math.min(this.content.getHeight(), maxHeight));
		this.container.refreshScrollAmount();
	}
	
	public void arrangeElements() {
		this.content.arrangeElements();
		int contentWidth = this.content.getWidth();
		this.container.setWidth(Math.max(contentWidth + 20, this.minWidth));
		this.container.setHeight(Math.min(this.content.getHeight(), this.maxHeight));
		this.container.refreshScrollAmount();
	}
	
	public void visitChildren(Consumer<LayoutElement> visitor) {
		visitor.accept(this.container);
	}
	
	public void setX(int x) {
		this.container.setX(x);
	}
	
	public void setY(int y) {
		this.container.setY(y);
	}
	
	public int getX() {
		return this.container.getX();
	}
	
	public int getY() {
		return this.container.getY();
	}
	
	public int getWidth() {
		return this.container.getWidth();
	}
	
	public int getHeight() {
		return this.container.getHeight();
	}
	
	class Container extends AbstractScrollArea {
		private final Minecraft minecraft;
		private final List<AbstractWidget> children = new ArrayList<>();
		
		public Container(final Minecraft minecraft, final int width, final int height) {
			super(0, 0, width, height, CommonComponents.EMPTY);
			this.minecraft = minecraft;
			ScrollableLayout.this.content.visitWidgets(this.children::add);
		}
		
		protected int contentHeight() {
			return ScrollableLayout.this.content.getHeight();
		}
		
		protected double scrollRate() {
			return 10.0F;
		}
		
		protected void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
			guiGraphics.enableScissor(this.getX(), this.getY(), this.getX() + this.width, this.getY() + this.height);
			
			for(AbstractWidget abstractWidget : this.children) {
				abstractWidget.render(guiGraphics, mouseX, mouseY, partialTick);
			}
			
			guiGraphics.disableScissor();
			this.renderScrollbar(guiGraphics);
		}
		
		protected void updateWidgetNarration(NarrationElementOutput output) {
		}
		
		public void setFocused(@Nullable GuiEventListener focused) {
			super.setFocused(focused);
			if (focused != null && this.minecraft.getLastInputType().isKeyboard()) {
				ScreenRectangle screenRectangle = this.getRectangle();
				ScreenRectangle screenRectangle2 = focused.getRectangle();
				int i = screenRectangle2.top() - screenRectangle.top();
				int j = screenRectangle2.bottom() - screenRectangle.bottom();
				if (i < 0) {
					this.setScrollAmount(this.scrollAmount() + (double)i - (double)14.0F);
				} else if (j > 0) {
					this.setScrollAmount(this.scrollAmount() + (double)j + (double)14.0F);
				}
				
			}
		}
		
		public void setX(int x) {
			super.setX(x);
			ScrollableLayout.this.content.setX(x + 10);
		}
		
		public void setY(int y) {
			super.setY(y);
			ScrollableLayout.this.content.setY(y - (int)this.scrollAmount());
		}
		
		public void setScrollAmount(double scrollAmount) {
			super.setScrollAmount(scrollAmount);
			ScrollableLayout.this.content.setY(this.getRectangle().top() - (int)this.scrollAmount());
		}
		
		public List<? extends GuiEventListener> children() {
			return this.children;
		}
	}
}
*///? }