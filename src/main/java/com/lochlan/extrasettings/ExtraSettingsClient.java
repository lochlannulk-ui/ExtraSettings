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
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.biome.Biome;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ExtraSettingsClient implements ClientModInitializer {
	public static final String MOD_ID = "extrasettings";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	private static double savedGamma = -1;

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

				// Fullbright handling
				try {
					if (client.options != null) {
						if (ModConfig.fullbright) {
							if (savedGamma < 0) {
								savedGamma = client.options.gamma().get();
							}
							client.options.gamma().set(16.0);
						} else if (savedGamma >= 0) {
							client.options.gamma().set(savedGamma);
							savedGamma = -1;
						}
					}
				} catch (Exception ignored) {
				}
			});

			HudElementRegistry.attachElementBefore(
					VanillaHudElements.CHAT,
					Identifier.fromNamespaceAndPath(MOD_ID, "info_hud"),
					ExtraSettingsClient::renderHud
			);

			LOGGER.info("ExtraSettings loaded! Press ~ to open settings.");
		} catch (Exception e) {
			LOGGER.error("ExtraSettings failed to initialize", e);
		}
	}

	private static void renderHud(GuiGraphics graphics, DeltaTracker tickCounter) {
		try {
			Minecraft mc = Minecraft.getInstance();
			if (mc.player == null || mc.level == null || mc.options.hideGui) return;

			int y = 5;
			int color = 0xFFFFFFFF;

			if (ModConfig.showFPS) {
				graphics.drawString(mc.font, "FPS: " + mc.getFps(), 5, y, color, true);
				y += 12;
			}

			if (ModConfig.showCoordinates) {
				int x = (int) mc.player.getX();
				int py = (int) mc.player.getY();
				int z = (int) mc.player.getZ();
				graphics.drawString(mc.font, String.format("XYZ: %d / %d / %d", x, py, z), 5, y, color, true);
				y += 12;
			}

			if (ModConfig.showFacing) {
				Direction dir = mc.player.getDirection();
				String facing = dir.getSerializedName().toUpperCase();
				graphics.drawString(mc.font, "Facing: " + facing, 5, y, color, true);
				y += 12;
			}

			if (ModConfig.showBiome) {
				BlockPos pos = mc.player.blockPosition();
				Biome biome = mc.level.getBiome(pos).value();
				String biomeName = mc.level.registryAccess()
						.lookupOrThrow(net.minecraft.core.registries.Registries.BIOME)
						.getResourceKey(biome)
						.map(key -> key.location().getPath().replace('_', ' '))
						.orElse("unknown");
				graphics.drawString(mc.font, "Biome: " + biomeName, 5, y, color, true);
				y += 12;
			}

			if (ModConfig.showLightLevel) {
				BlockPos pos = mc.player.blockPosition();
				int blockLight = mc.level.getBrightness(net.minecraft.world.level.LightLayer.BLOCK, pos);
				int skyLight = mc.level.getBrightness(net.minecraft.world.level.LightLayer.SKY, pos);
				graphics.drawString(mc.font, "Light: Block " + blockLight + " / Sky " + skyLight, 5, y, color, true);
			}
		} catch (Exception ignored) {
		}
	}
}
