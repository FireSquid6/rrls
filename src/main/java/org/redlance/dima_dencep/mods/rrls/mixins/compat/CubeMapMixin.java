/*
 * Copyright 2023 - 2026 dima_dencep.
 *
 * Licensed under the Open Software License, Version 3.0 (the "License");
 * you may not use this file except in compliance with the License.
 *
 * You may obtain a copy of the License at
 *     https://spdx.org/licenses/OSL-3.0.txt
 */

package org.redlance.dima_dencep.mods.rrls.mixins.compat;

import net.minecraft.client.renderer.CubeMap;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.resources.Identifier;
import org.redlance.dima_dencep.mods.rrls.utils.OverlayHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CubeMap.class)
public class CubeMapMixin {
    @Shadow
    @Final
    private Identifier location;

    @Inject(method = "registerTextures", at = @At("TAIL"))
    private void rrls$preloadPanorama(TextureManager textureManager, CallbackInfo ci) {
        if (OverlayHelper.isCurrentRenderingState()) {
            // An early title screen can draw before the reload uploads the cubemap, but a render pass cannot upload it.
            textureManager.getTexture(this.location);
        }
    }
}
