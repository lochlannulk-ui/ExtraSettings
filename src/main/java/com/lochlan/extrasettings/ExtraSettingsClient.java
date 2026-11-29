package com.lochlan.extrasettings;

import com.lochlan.extrasettings.config.ModConfig;
import com.lochlan.extrasettings.keybind.ModKeybinds;
import com.lochlan.extrasettings.screen.SettingsScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ExtraSettingsClient implements ClientModInitializer {
	public static final String MOD_ID = "extrasettings";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitializeClient() {
		ModConfig.load();
		ModKeybinds.register();

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (ModKeybinds.OPEN_SETTINGS.consumeClick()) {
				if (client.player != null) {
					client.setScreen(new SettingsScreen());
				}
			}
		});

		// Coordinates HUD
		HudRenderCallback.EVENT.register((graphics, tickDelta) -> {
			if (ModConfig.showCoordinates && Minecraft.getInstance().player != null) {
				var player = Minecraft.getInstance().player;
				int x = (int) player.getX();
				int y = (int) player.getY();
				int z = (int) player.getZ();
				String coords = String.format("XYZ: %d / %d / %d", x, y, z);
				graphics.drawString(Minecraft.getInstance().font, coords, 5, 5, 0xFFFFFF, true);
			}
		});

		LOGGER.info("ExtraSettings loaded! Press ~ to open settings.");
	}
}
