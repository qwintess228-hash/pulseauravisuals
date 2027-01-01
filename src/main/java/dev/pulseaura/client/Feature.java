package dev.pulseaura.client;

import java.util.Locale;

public final class Feature {
    public final String category;
    public final String name;
    private boolean enabled;
    private int mode;

    public Feature(String category, String name) {
        this.category = category;
        this.name = name;
    }

    public boolean enabled() {
        return enabled;
    }

    public void toggle() {
        enabled = !enabled;
    }

    public int mode() {
        return mode;
    }

    public void nextMode() {
        mode++;
    }

    public String modeName() {
        String[] modes = switch (name) {
            case "Custom Hand" -> new String[]{"Smooth", "Slide", "Static"};
            case "Target ESP" -> new String[]{"Ghosts", "Circle", "Crystals"};
            case "Crosshair" -> new String[]{"Dot", "Plus", "Classic"};
            case "Aspect Ratio" -> new String[]{"16:9", "4:3", "Square"};
            case "Sound Controller" -> new String[]{"Balanced", "Quiet", "Focused"};
            default -> new String[]{"Default", "Alternate", "Minimal"};
        };
        return modes[Math.floorMod(mode, modes.length)];
    }

    public String label() {
        return name.toLowerCase(Locale.ROOT);
    }
}
