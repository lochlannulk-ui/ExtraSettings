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

	private Button toggle(int x, int y, int w, int h, String name, java.util.function.BooleanSupplier getter, java.util.function.Consumer<Boolean> setter) {
		return Button.builder(label(name, getter.getAsBoolean()), btn -> {
			boolean next = !getter.getAsBoolean();
			setter.accept(next);
			ModConfig.save();
			btn.setMessage(label(name, next));
		}).bounds(x, y, w, h).build();
	}

	@Override
	protected void init() {
		int left = this.width / 2 - 210;
		int right = this.width / 2 + 10;
		int y = 30;
		int spacing = 20;
		int btnW = 200;

		// Left column - HUD
		this.addRenderableWidget(toggle(left, y, btnW, 18, "Show Coordinates", () -> ModConfig.showCoordinates, v -> ModConfig.showCoordinates = v));
		y += spacing;
		this.addRenderableWidget(toggle(left, y, btnW, 18, "Show FPS", () -> ModConfig.showFPS, v -> ModConfig.showFPS = v));
		y += spacing;
		this.addRenderableWidget(toggle(left, y, btnW, 18, "Show Biome", () -> ModConfig.showBiome, v -> ModConfig.showBiome = v));
		y += spacing;
		this.addRenderableWidget(toggle(left, y, btnW, 18, "Show Facing", () -> ModConfig.showFacing, v -> ModConfig.showFacing = v));
		y += spacing;
		this.addRenderableWidget(toggle(left, y, btnW, 18, "Show Light Level", () -> ModConfig.showLightLevel, v -> ModConfig.showLightLevel = v));
		y += spacing;
		this.addRenderableWidget(toggle(left, y, btnW, 18, "Show Speed", () -> ModConfig.showSpeed, v -> ModConfig.showSpeed = v));
		y += spacing;
		this.addRenderableWidget(toggle(left, y, btnW, 18, "Show Time", () -> ModConfig.showTime, v -> ModConfig.showTime = v));

		// Right column - Visual + Movement
		y = 30;
		this.addRenderableWidget(toggle(right, y, btnW, 18, "Fullbright", () -> ModConfig.fullbright, v -> ModConfig.fullbright = v));
		y += spacing;
		this.addRenderableWidget(toggle(right, y, btnW, 18, "No View Bobbing", () -> ModConfig.noViewBobbing, v -> ModConfig.noViewBobbing = v));
		y += spacing;
		this.addRenderableWidget(toggle(right, y, btnW, 18, "Auto Sprint", () -> ModConfig.autoSprint, v -> ModConfig.autoSprint = v));
		y += spacing;
		this.addRenderableWidget(toggle(right, y, btnW, 18, "Force Auto Jump", () -> ModConfig.forceAutoJump, v -> ModConfig.forceAutoJump = v));
		y += spacing;
		this.addRenderableWidget(toggle(right, y, btnW, 18, "Show Nametags", () -> ModConfig.showNametags, v -> ModConfig.showNametags = v));
		y += spacing;
		this.addRenderableWidget(toggle(right, y, btnW, 18, "Big Red Potion Particles", () -> ModConfig.bigRedPotionParticles, v -> ModConfig.bigRedPotionParticles = v));
		y += spacing;
		this.addRenderableWidget(toggle(right, y, btnW, 18, "Mute Minecart Sounds", () -> ModConfig.muteMinecart, v -> ModConfig.muteMinecart = v));
		y += spacing;
		this.addRenderableWidget(toggle(right, y, btnW, 18, "Mute TNT Sounds", () -> ModConfig.muteTnt, v -> ModConfig.muteTnt = v));

		this.addRenderableWidget(Button.builder(Component.literal("Done"), btn -> this.onClose())
				.bounds(this.width / 2 - 100, this.height - 28, 200, 20)
				.build());
	}

	@Override
	public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
		super.render(graphics, mouseX, mouseY, delta);
		graphics.drawString(this.font, this.title, this.width / 2 - this.font.width(this.title) / 2, 8, 0xFFFFFFFF, true);
	}

	@Override
	public boolean isPauseScreen() {
		return false;
	}
}
