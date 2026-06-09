package dev.worldgen.apollib;

import dev.worldgen.apollib.client.gui.ApollibConfigScreen;
import dev.worldgen.apollib.config.ApollibConfigHolder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.DyeColor;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = "apollib", dist = Dist.CLIENT)
public class ApollibNeoClient {
	public ApollibNeoClient(ModContainer container) {
		ApollibConfigHolder<TestObject> configHolder = Apollib.createConfigHolder(Identifier.withDefaultNamespace("apollib"), p -> p.resolve("apollib.json"), TestObject.CODEC, TestObject.OBJECT);
		configHolder.save();
		
		container.registerExtensionPoint(IConfigScreenFactory.class, (__, parent) -> new ApollibConfigScreen<>("apollib", parent, configHolder, helper -> {
			helper.category("1").addBig();
			helper.multilineText("lore").addBig();
			helper.multilineText("lore2").addBig();
			helper.multilineText("lore3").addBig();
			helper.multilineText("lore4").addBig();
			helper.multilineText("lore5").addBig();
			helper.booleanButton("itty_bitty_option", b -> {}, false).addBig();
			helper.booleanButton("increased_height", b -> {}, false).withTooltip(true).addBig();
			helper.spacer();
			helper.category("2").withTooltip(3).addBig();
			helper.enumButton("color", c -> {}, DyeColor.RED, DyeColor.values()).addSmall();
			helper.multilineText("antidisestablishmentarianism").modifyWidget(w -> w.setMaxWidth(150)).addSmall();
			helper.multilineText("lore6").addBig();
			helper.multilineText("lore7").addBig();
			helper.doubleSlider("multiplier", 0, 2, 0.25f, v -> {}, 0.5f).addBig();
			helper.spacer();
			helper.category("3");
			helper.intSlider("steps", 0, 20, 2, v -> {}, 4).addSmall();
		}));
	}
}
