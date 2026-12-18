package com.dovhal.hideoffhand.mixins;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.dovhal.hideoffhand.HideOffhandMod;

import xonin.backhand.client.hooks.ItemRendererHooks;

@Mixin(value = ItemRendererHooks.class, remap = false)
public class MixinBackhandOffhand {

    @Inject(method = "renderOffhandReturn", at = @At("HEAD"), cancellable = true)
    private static void onRenderOffhandReturn(float frame, CallbackInfo ci) {
        if (HideOffhandMod.hideOffhand) {
            ci.cancel();
        }
    }
}
