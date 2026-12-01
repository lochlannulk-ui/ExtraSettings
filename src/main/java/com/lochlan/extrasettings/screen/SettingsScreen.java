package com.lochlan.extrasettings.screen;

import com.lochlan.extrasettings.config.ModConfig;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class SettingsScreen extends Screen {
	public SettingsScreen() {
		super(Component.literal("Extra Settings"));
	}

	private static Component label(String name, boolean on) {
		return Component.literal(name + ": " + (on ? "ON" : "OFF"));
	}

	@Override
	protected void init() {
		int centerX = this.width / 2;
		int y = 40;
		int spacing = 24;

		// Show Nametags
		this.addRenderableWidget(Button.builder(label("Show Nametags", ModConfig.showNametags), btn -> {
			ModConfig.showNametags = !ModConfig.showNametags;
			ModConfig.save();
			btn.setMessage(label("Show Nametags", ModConfig.showNametags));
		}).bounds(centerX - 100, y, 200, 20).build());
		y += spacing;

		// Show Coordinates
		this.addRenderableWidget(Button.builder(label("Show Coordinates", ModConfig.showCoordinates), btn -> {
			ModConfig.showCoordinates = !ModConfig.showCoordinates;
			ModConfig.save();
			btn.setMessage(label("Show Coordinates", ModConfig.showCoordinates));
		}).bounds(centerX - 100, y, 200, 20).build());
		y += spacing;

		// Big Red Potion Particles
		this.addRenderableWidget(Button.builder(label("Big Red Potion Particles", ModConfig.bigRedPotionParticles), btn -> {
			ModConfig.bigRedPotionParticles = !ModConfig.bigRedPotionParticles;
			ModConfig.save();
			btn.setMessage(label("Big Red Potion Particles", ModConfig.bigRedPotionParticles));
		}).bounds(centerX - 100, y, 200, 20).build());
		y += spacing;

		// Mute Minecart
		this.addRenderableWidget(Button.builder(label("Mute Minecart Sounds", ModConfig.muteMinecart), btn -> {
			ModConfig.muteMinecart = !ModConfig.muteMinecart;
			ModConfig.save();
			btn.setMessage(label("Mute Minecart Sounds", ModConfig.muteMinecart));
		}).bounds(centerX - 100, y, 200, 20).build());
		y += spacing;

		// Mute TNT
		this.addRenderableWidget(Button.builder(label("Mute TNT Sounds", ModConfig.muteTnt), btn -> {
			ModConfig.muteTnt = !ModConfig.muteTnt;
			ModConfig.save();
			btn.setMessage(label("Mute TNT Sounds", ModConfig.muteTnt));
		}).bounds(centerX - 100, y, 200, 20).build());
		y += spacing + 10;

		// Done
		this.addRenderableWidget(Button.builder(Component.literal("Done"), btn -> this.onClose())
				.bounds(centerX - 100, y, 200, 20)
				.build());
	}

	@Override
	public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
		super.render(graphics, mouseX, mouseY, delta);
		graphics.drawString(this.font, this.title, this.width / 2 - this.font.width(this.title) / 2, 15, 0xFFFFFFFF, true);
	}

	@Override
	public boolean isPauseScreen() {
		return false;
	}
}
