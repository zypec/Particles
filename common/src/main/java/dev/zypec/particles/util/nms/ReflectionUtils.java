package dev.zypec.particles.util.nms;

import org.bukkit.Bukkit;

import java.util.ArrayList;

public class ReflectionUtils {

    public static final int LATEST_MAJOR_VERSION = 21, LATEST_MINOR_VERSION = 10;

    public static final int MAJOR_MINECRAFT_VERSION, MINOR_MINECRAFT_VERSION;

    public static final String MINECRAFT_VERSION_CONVERTED;

    static {
        // Bukkit reports "1.21.4-R0.1-SNAPSHOT" up to 1.21 and "26.1-R0.1-SNAPSHOT" from Minecraft 26 on.
        // The old scheme drops its leading "1." so both read as major.minor ("21.4", "26.1"). Anything
        // that can't be read becomes "0", which no handler matches, so the plugin says the version
        // isn't supported instead of failing to load.
        var bukkitVersion = Bukkit.getBukkitVersion();
        var dashIndex = bukkitVersion.indexOf('-');
        var version = bukkitVersion.substring(0, dashIndex > -1 ? dashIndex : bukkitVersion.length());
        if (version.startsWith("1."))
            version = version.substring(2);

        var parts = new ArrayList<String>();
        for (var part : version.split("\\.")) {
            if (!part.matches("\\d+")) break;
            parts.add(part);
        }
        if (parts.isEmpty()) parts.add("0");

        MINECRAFT_VERSION_CONVERTED = String.join(".", parts);
        MAJOR_MINECRAFT_VERSION = Integer.parseInt(parts.get(0));
        MINOR_MINECRAFT_VERSION = parts.size() == 1 ? 0 : Integer.parseInt(parts.get(1));
    }
}