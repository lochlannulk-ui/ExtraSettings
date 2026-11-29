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

	public static boolean showNametags = true;
	public static boolean showCoordinates = true;
	public static boolean bigRedPotionParticles = false;
	public static boolean muteMinecart = false;
	public static boolean muteTnt = false;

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
				}
			} catch (IOException e) {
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
	}
}
