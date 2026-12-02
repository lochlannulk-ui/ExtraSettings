package com.lochlan.extrasettings.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ModConfig {
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
	private static final File CONFIG_FILE = FabricLoader.getInstance().getConfigDir().resolve("extrasettings.json").toFile();

	// HUD
	public static boolean showNametags = true;
	public static boolean showCoordinates = true;
	public static boolean showFPS = true;
	public static boolean showBiome = true;
	public static boolean showLightLevel = false;
	public static boolean showFacing = false;
	public static boolean showSpeed = false;
	public static boolean showTime = false;

	// Visual
	public static boolean fullbright = false;
	public static boolean noViewBobbing = false;
	public static boolean bigRedPotionParticles = false;

	// Movement
	public static boolean autoSprint = false;
	public static boolean forceAutoJump = false;

	// Sounds (toggles only for now)
	public static boolean muteMinecart = false;
	public static boolean muteTnt = false;

	public static void load() {
		if (CONFIG_FILE.exists()) {
			try (FileReader reader = new FileReader(CONFIG_FILE)) {
				ModConfigData data = GSON.fromJson(reader, ModConfigData.class);
				if (data != null) {
					showNametags = data.showNametags;
					showCoordinates = data.showCoordinates;
					showFPS = data.showFPS;
					showBiome = data.showBiome;
					showLightLevel = data.showLightLevel;
					showFacing = data.showFacing;
					showSpeed = data.showSpeed;
					showTime = data.showTime;
					fullbright = data.fullbright;
					noViewBobbing = data.noViewBobbing;
					bigRedPotionParticles = data.bigRedPotionParticles;
					autoSprint = data.autoSprint;
					forceAutoJump = data.forceAutoJump;
					muteMinecart = data.muteMinecart;
					muteTnt = data.muteTnt;
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		} else {
			save();
		}
	}

	public static void save() {
		ModConfigData data = new ModConfigData();
		data.showNametags = showNametags;
		data.showCoordinates = showCoordinates;
		data.showFPS = showFPS;
		data.showBiome = showBiome;
		data.showLightLevel = showLightLevel;
		data.showFacing = showFacing;
		data.showSpeed = showSpeed;
		data.showTime = showTime;
		data.fullbright = fullbright;
		data.noViewBobbing = noViewBobbing;
		data.bigRedPotionParticles = bigRedPotionParticles;
		data.autoSprint = autoSprint;
		data.forceAutoJump = forceAutoJump;
		data.muteMinecart = muteMinecart;
		data.muteTnt = muteTnt;

		try (FileWriter writer = new FileWriter(CONFIG_FILE)) {
			GSON.toJson(data, writer);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private static class ModConfigData {
		boolean showNametags = true;
		boolean showCoordinates = true;
		boolean showFPS = true;
		boolean showBiome = true;
		boolean showLightLevel = false;
		boolean showFacing = false;
		boolean showSpeed = false;
		boolean showTime = false;
		boolean fullbright = false;
		boolean noViewBobbing = false;
		boolean bigRedPotionParticles = false;
		boolean autoSprint = false;
		boolean forceAutoJump = false;
		boolean muteMinecart = false;
		boolean muteTnt = false;
	}
}
