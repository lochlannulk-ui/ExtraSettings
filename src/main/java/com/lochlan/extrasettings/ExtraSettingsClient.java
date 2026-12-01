package com.lochlan.extrasettings;

import com.lochlan.extrasettings.config.ModConfig;
import com.lochlan.extrasettings.keybind.ModKeybinds;
import com.lochlan.extrasettings.screen.SettingsScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.DeltaTracker;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ExtraSettingsClient implements ClientModInitializer {
	public static final String MOD_ID = "extrasettings";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitializeClient() {
		try {
			ModConfig.load();
			ModKeybinds.register();

			ClientTickEvents.END_CLIENT_TICK.register(client -> {
				while (ModKeybinds.OPEN_SETTINGS.consumeClick()) {
					if (client.player != null && client.screen == null) {
						try {
							client.setScreen(new SettingsScreen());
						} catch (Exception e) {
							LOGGER.error("Failed to open ExtraSettings screen", e);
						}
					}
				}
			});

			HudElementRegistry.attachElementBefore(
					VanillaHudElements.CHAT,
					Identifier.fromNamespaceAndPath(MOD_ID, "coordinates"),
					ExtraSettingsClient::renderCoordinates
			);

			LOGGER.info("ExtraSettings loaded! Press ~ to open settings.");
		} catch (Exception e) {
			LOGGER.error("ExtraSettings failed to initialize", e);
		}
	}

	private static void renderCoordinates(GuiGraphics graphics, DeltaTracker tickCounter) {
		try {
			if (!ModConfig.showCoordinates) return;

			Minecraft mc = Minecraft.getInstance();
			if (mc.player == null || mc.options.hideGui) return;

			int x = (int) mc.player.getX();
			int y = (int) mc.player.getY();
			int z = (int) mc.player.getZ();
			String coords = String.format("XYZ: %d / %d / %d", x, y, z);
			graphics.drawString(mc.font, coords, 5, 5, 0xFFFFFFFF, true);
		} catch (Exception ignored) {
		}
	}
}
