package com.lochlan.extrasettings.keybind;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

public class ModKeybinds {
	public static KeyMapping OPEN_SETTINGS;

	public static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(
			Identifier.fromNamespaceAndPath("extrasettings", "general")
	);

	public static void register() {
		OPEN_SETTINGS = KeyBindingHelper.registerKeyBinding(new KeyMapping(
				"key.extrasettings.open_settings",
				InputConstants.Type.KEYSYM,
				GLFW.GLFW_KEY_GRAVE_ACCENT, // ~ key
				CATEGORY
		));
	}
}
