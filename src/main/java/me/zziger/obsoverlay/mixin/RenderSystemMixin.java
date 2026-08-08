package me.zziger.obsoverlay.mixin;

import com.mojang.blaze3d.TracyFrameCapture;
import com.mojang.blaze3d.systems.RenderSystem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(RenderSystem.class)
public class RenderSystemMixin {
    @Inject(method = "flipFrame(JLcom/mojang/blaze3d/TracyFrameCapture;)V", at = @At("HEAD"))
    private static void onSwap(long window, TracyFrameCapture capturer, CallbackInfo ci) {
//        OverlayRenderer renderer = OBSOverlay.getRenderer();
//        if (renderer != null)
//            renderer.renderFrame();
    }
}
