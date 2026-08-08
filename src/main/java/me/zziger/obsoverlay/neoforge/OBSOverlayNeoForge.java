package me.zziger.obsoverlay.neoforge;

//? if neoforge {
/*import me.zziger.obsoverlay.OBSOverlay;
import me.zziger.obsoverlay.OBSOverlayConfig;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = OBSOverlay.MOD_ID, dist = Dist.CLIENT)
public final class OBSOverlayNeoForge {
    public OBSOverlayNeoForge(ModContainer container) {
        OBSOverlay.init();

        container.registerExtensionPoint(
                IConfigScreenFactory.class,
                (modContainer, parent) -> OBSOverlayConfig.getScreenSupplier(parent).get()
        );
    }
}
*///?}
