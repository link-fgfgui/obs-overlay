package me.zziger.obsoverlay;

import java.nio.file.Path;

//? if fabric {
import net.fabricmc.loader.api.FabricLoader;
//?} elif neoforge {
/*import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.fml.loading.LoadingModList;
*///?}

/**
 * Replacement for Architectury's {@code Platform}, implemented per loader with Stonecutter.
 */
public final class LoaderPlatform {
    private LoaderPlatform() {
    }

    public static Path getGameFolder() {
        //? if fabric {
        return FabricLoader.getInstance().getGameDir();
        //?} elif neoforge {
        /*return FMLPaths.GAMEDIR.get();
        *///?}
    }

    public static Path getConfigFolder() {
        //? if fabric {
        return FabricLoader.getInstance().getConfigDir();
        //?} elif neoforge {
        /*return FMLPaths.CONFIGDIR.get();
        *///?}
    }

    public static boolean isModLoaded(String id) {
        //? if fabric {
        return FabricLoader.getInstance().isModLoaded(id);
        //?} elif neoforge {
        /*return LoadingModList.get().getModFileById(id) != null;
        *///?}
    }
}
