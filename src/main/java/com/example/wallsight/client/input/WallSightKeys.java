package com.example.wallsight.client.input;

import com.example.wallsight.client.ui.WallSightScreen;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

/** Right Shift opens the WallSight settings. */
public final class WallSightKeys {
    private static final KeyMapping.Category CATEGORY =
            KeyMapping.Category.register(Identifier.fromNamespaceAndPath("wallsight", "general"));
    private static final KeyMapping OPEN_SETTINGS = KeyMappingHelper.registerKeyMapping(
            new KeyMapping("key.wallsight.open_settings", InputConstants.Type.KEYBOARD, InputConstants.KEY_RSHIFT, CATEGORY));

    private WallSightKeys() {}

    public static void register() {
        ClientTickEvents.END_CLIENT_TICK.register(WallSightKeys::poll);
    }

    private static void poll(Minecraft minecraft) {
        if (OPEN_SETTINGS.consumeClick()) {
            minecraft.gui.setScreen(new WallSightScreen());
        }
    }
}
