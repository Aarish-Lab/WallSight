package com.example.wallsight.client.ui;

import com.example.wallsight.client.config.ConfigPaths;
import com.example.wallsight.client.config.WallSightConfig;
import com.example.wallsight.client.logic.ColorTarget;
import com.example.wallsight.client.logic.HexColor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.Nullable;

/** Native Minecraft settings screen, with no external GUI-library dependency. */
public final class WallSightScreen extends Screen {
    private static final int[] COLOR_PRESETS = {
            0x55FFFF, 0xFF5555, 0xFFAA00, 0x55FF55, 0xFF55FF, 0xFFFFFF, 0x5555FF
    };

    private final WallSightConfig config = WallSightConfig.get();

    @Nullable
    private final Screen parent;

    /** Opened from the keybind: closing returns to the game. */
    public WallSightScreen() {
        this(null);
    }

    /** Opened from Mod Menu: closing returns to {@code parent}. */
    public WallSightScreen(@Nullable Screen parent) {
        super(Component.literal("WallSight Settings"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int buttonWidth = Math.min(280, this.width - 24);
        int x = (this.width - buttonWidth) / 2;
        int totalHeight = 10 * 24;
        int y = Math.max(28, (this.height - totalHeight) / 2);

        addToggle(x, y, buttonWidth, "Master toggle", () -> config.masterEnabled,
                value -> config.masterEnabled = value);
        y += 24;
        addToggle(x, y, buttonWidth, "Cancel my own knockback", () -> config.noKnockback,
                value -> config.noKnockback = value);
        y += 24;
        addToggle(x, y, buttonWidth, "Highlight players", () -> config.highlightPlayers,
                value -> config.highlightPlayers = value);
        y += 24;
        addToggle(x, y, buttonWidth, "Highlight hostile mobs", () -> config.highlightHostile,
                value -> config.highlightHostile = value);
        y += 24;
        addToggle(x, y, buttonWidth, "Highlight containers", () -> config.highlightContainers,
                value -> config.highlightContainers = value);
        y += 24;

        addButton(x, y, buttonWidth, "Radius: " + config.espRadius + " blocks", button -> {
            int[] radii = {8, 16, 32, 64, 96, 128};
            int next = 0;
            while (next < radii.length && radii[next] <= config.espRadius) {
                next++;
            }
            config.espRadius = radii[next == radii.length ? 0 : next];
            button.setMessage(Component.literal("Radius: " + config.espRadius + " blocks"));
        });
        y += 24;

        addColorButton(x, y, buttonWidth, ColorTarget.PLAYERS);
        y += 24;
        addColorButton(x, y, buttonWidth, ColorTarget.HOSTILE);
        y += 24;
        addColorButton(x, y, buttonWidth, ColorTarget.CONTAINERS);
        y += 24;

        addButton(x, y, buttonWidth, "Done", button -> onClose());
    }

    private void addToggle(int x, int y, int width, String label, java.util.function.BooleanSupplier read,
                           java.util.function.Consumer<Boolean> write) {
        boolean value = read.getAsBoolean();
        addButton(x, y, width, label + ": " + (value ? "ON" : "OFF"), button -> {
            boolean next = !read.getAsBoolean();
            write.accept(next);
            button.setMessage(Component.literal(label + ": " + (next ? "ON" : "OFF")));
        });
    }

    private void addColorButton(int x, int y, int width, ColorTarget target) {
        int current = config.colorRgb(target);
        addButton(x, y, width, target.label + " colour: " + HexColor.format(current), button -> {
            int next = COLOR_PRESETS[0];
            for (int i = 0; i < COLOR_PRESETS.length; i++) {
                if (COLOR_PRESETS[i] == config.colorRgb(target)) {
                    next = COLOR_PRESETS[(i + 1) % COLOR_PRESETS.length];
                    break;
                }
            }
            config.setColor(target, next);
            button.setMessage(Component.literal(target.label + " colour: " + HexColor.format(next)));
        });
    }

    private void addButton(int x, int y, int width, String label, java.util.function.Consumer<Button> action) {
        this.addRenderableWidget(Button.builder(Component.literal(label), action::accept)
                .bounds(x, y, width, 20)
                .build());
    }

    @Override
    public void onClose() {
        this.minecraft.gui.setScreen(this.parent);
    }

    @Override
    public void removed() {
        super.removed();
        config.sanitize();
        config.save(ConfigPaths.file());
    }
}
