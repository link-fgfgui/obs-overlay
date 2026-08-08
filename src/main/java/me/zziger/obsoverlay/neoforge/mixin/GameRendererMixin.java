package me.zziger.obsoverlay.neoforge.mixin;

//? if neoforge {
/*import com.llamalad7.mixinextras.sugar.Local;
import me.zziger.obsoverlay.ScreenOverlayRenderer;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public class GameRendererMixin {
    @Inject(method = "render", at = @At(value = "INVOKE", target = "Lnet/neoforged/neoforge/client/ClientHooks;drawScreen(Lnet/minecraft/client/gui/screens/Screen;Lnet/minecraft/client/gui/GuiGraphics;IIF)V", shift = At.Shift.BEFORE))
    private void beforeScreenRender(DeltaTracker tickCounter, boolean tick, CallbackInfo ci) {
        Screen screen = ((GameRenderer) (Object) this).getMinecraft().screen;
        if (screen != null) ScreenOverlayRenderer.beforeScreenRender(screen);
    }

    @Inject(method = "render", at = @At(value = "INVOKE", target = "Lnet/neoforged/neoforge/client/ClientHooks;drawScreen(Lnet/minecraft/client/gui/screens/Screen;Lnet/minecraft/client/gui/GuiGraphics;IIF)V", shift = At.Shift.AFTER))
    private void afterScreenRender(DeltaTracker tickCounter, boolean tick, CallbackInfo ci, @Local GuiGraphics context) {
        Screen screen = ((GameRenderer) (Object) this).getMinecraft().screen;
        if (screen != null) ScreenOverlayRenderer.afterScreenRender(screen, context);
    }
}
*///?}
