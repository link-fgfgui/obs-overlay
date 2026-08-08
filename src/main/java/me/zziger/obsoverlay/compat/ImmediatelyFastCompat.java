package me.zziger.obsoverlay.compat;

import me.zziger.obsoverlay.LoaderPlatform;

public class ImmediatelyFastCompat {
    private static boolean initialized = false;
    private static boolean hasMod = false;

    public static boolean hasImmediatelyFast() {
        if (initialized) return hasMod;
        hasMod = LoaderPlatform.isModLoaded("immediatelyfast");
        initialized = true;
        return hasMod;
    }
}
