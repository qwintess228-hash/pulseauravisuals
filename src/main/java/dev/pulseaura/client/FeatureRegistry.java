package dev.pulseaura.client;

import java.util.ArrayList;
import java.util.List;

public final class FeatureRegistry {
    public static final List<Feature> ALL = new ArrayList<>();

    static {
        add("Visuals", "Custom Hand");
        add("Visuals", "Jump Circles");
        add("Visuals", "Hit Color");
        add("Visuals", "Hitbox Customizer");
        add("Visuals", "Block Overlay");
        add("Visuals", "Target ESP");
        add("Visuals", "Trails");
        add("Visuals", "Firefly");
        add("Visuals", "Fullbright");
        add("Visuals", "Body Glow");
        add("Visuals", "Item Physics");
        add("Visuals", "Aspect Ratio");
        add("Visuals", "Crosshair");

        add("HUD", "Watermark");
        add("HUD", "Armor HUD");
        add("HUD", "Cooldowns");
        add("HUD", "Potions");
        add("HUD", "Target HUD");
        add("HUD", "Hit Counter");
        add("HUD", "Low HP");

        add("Utilities", "Zoom");
        add("Utilities", "Freelook");
        add("Utilities", "Lock Slot");
        add("Utilities", "Shulker Preview");
        add("Utilities", "Predictions");
        add("Utilities", "PvP Safe");
        add("Utilities", "Streamer Mode");
        add("Utilities", "Sound Controller");
    }

    private FeatureRegistry() {}

    private static void add(String category, String name) {
        ALL.add(new Feature(category, name));
    }

    public static List<Feature> in(String category) {
        return ALL.stream().filter(feature -> feature.category.equals(category)).toList();
    }

    public static Feature find(String name) {
        return ALL.stream().filter(feature -> feature.name.equals(name)).findFirst().orElse(null);
    }
}
