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

	// Existing
	public static boolean showNametags = true;
	public static boolean showCoordinates = true;
	public static boolean bigRedPotionParticles = false;
	public static boolean muteMinecart = false;
	public static boolean muteTnt = false;

	// New
	public static boolean showFPS = true;
	public static boolean showBiome = true;
	public static boolean showLightLevel = false;
	public static boolean fullbright = false;
	public static boolean showFacing = false;

	public static void load() {
		if (CONFIG_FILE.exists()) {
			try (FileReader reader = new FileReader(CONFIG_FILE)) {
				ModConfigData data = GSON.fromJson(reader, ModConfigData.class);
				if (data != null) {
					showNametags = data.showNametags;
					showCoordinates = data.showCoordinates;
					bigRedPotionParticles = data.bigRedPotionParticles;
					muteMinecart = data.muteMinecart;
					muteTnt = data.muteTnt;
					showFPS = data.showFPS;
					showBiome = data.showBiome;
					showLightLevel = data.showLightLevel;
					fullbright = data.fullbright;
					showFacing = data.showFacing;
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
		data.bigRedPotionParticles = bigRedPotionParticles;
		data.muteMinecart = muteMinecart;
		data.muteTnt = muteTnt;
		data.showFPS = showFPS;
		data.showBiome = showBiome;
		data.showLightLevel = showLightLevel;
		data.fullbright = fullbright;
		data.showFacing = showFacing;

		try (FileWriter writer = new FileWriter(CONFIG_FILE)) {
			GSON.toJson(data, writer);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private static class ModConfigData {
		boolean showNametags = true;
		boolean showCoordinates = true;
		boolean bigRedPotionParticles = false;
		boolean muteMinecart = false;
		boolean muteTnt = false;
		boolean showFPS = true;
		boolean showBiome = true;
		boolean showLightLevel = false;
		boolean fullbright = false;
		boolean showFacing = false;
	}
}
