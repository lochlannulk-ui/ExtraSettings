package com.lochlan.extrasettings.screen;

import com.lochlan.extrasettings.config.ModConfig;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.CycleButton;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class SettingsScreen extends Screen {
	public SettingsScreen() {
		super(Component.literal("Extra Settings"));
	}

	@Override
	protected void init() {
		int centerX = this.width / 2;
		int y = 40;
		int spacing = 24;

		this.addRenderableWidget(CycleButton.onOffBuilder(ModConfig.showNametags)
				.create(centerX - 100, y, 200, 20, Component.literal("Show Nametags"),
						(button, value) -> {
							ModConfig.showNametags = value;
							ModConfig.save();
						}));
		y += spacing;

		this.addRenderableWidget(CycleButton.onOffBuilder(ModConfig.showCoordinates)
				.create(centerX - 100, y, 200, 20, Component.literal("Show Coordinates"),
						(button, value) -> {
							ModConfig.showCoordinates = value;
							ModConfig.save();
						}));
		y += spacing;

		this.addRenderableWidget(CycleButton.onOffBuilder(ModConfig.bigRedPotionParticles)
				.create(centerX - 100, y, 200, 20, Component.literal("Big Red Potion Particles"),
						(button, value) -> {
							ModConfig.bigRedPotionParticles = value;
							ModConfig.save();
						}));
		y += spacing;

		this.addRenderableWidget(CycleButton.onOffBuilder(ModConfig.muteMinecart)
				.create(centerX - 100, y, 200, 20, Component.literal("Mute Minecart Sounds"),
						(button, value) -> {
							ModConfig.muteMinecart = value;
							ModConfig.save();
						}));
		y += spacing;

		this.addRenderableWidget(CycleButton.onOffBuilder(ModConfig.muteTnt)
				.create(centerX - 100, y, 200, 20, Component.literal("Mute TNT Sounds"),
						(button, value) -> {
							ModConfig.muteTnt = value;
							ModConfig.save();
						}));
		y += spacing + 10;

		this.addRenderableWidget(Button.builder(Component.literal("Done"), button -> this.onClose())
				.bounds(centerX - 100, y, 200, 20)
				.build());
	}

	@Override
	public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
		// Let Screen handle background + widgets correctly for 1.21.11
		super.render(graphics, mouseX, mouseY, delta);
		// Title text (full ARGB color required)
		graphics.drawString(this.font, this.title, this.width / 2 - this.font.width(this.title) / 2, 15, 0xFFFFFFFF, true);
	}

	@Override
	public boolean isPauseScreen() {
		return false;
	}
}
