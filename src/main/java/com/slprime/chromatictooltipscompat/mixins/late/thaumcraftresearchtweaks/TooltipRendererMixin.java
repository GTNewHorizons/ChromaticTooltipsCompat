package com.slprime.chromatictooltipscompat.mixins.late.thaumcraftresearchtweaks;

import java.util.Arrays;

import net.minecraft.client.gui.FontRenderer;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

import com.slprime.chromatictooltips.TooltipHandler;

import elan.tweaks.common.gui.dto.Scale;
import elan.tweaks.common.gui.dto.VectorXY;
import elan.tweaks.common.gui.rendering.TooltipRenderer;

@Mixin(value = TooltipRenderer.class, remap = false)
public class TooltipRendererMixin {

    /**
     * @author SLPrime
     * @reason Replace Thaumcraft Research Tweaks tooltip rendering with Chromatic Tooltips.
     */
    @Overwrite
    public final void draw(FontRenderer fontRenderer, String[] lines, Scale textScale, VectorXY origin,
        String subTipColorColorHex) {
        TooltipHandler.drawHoveringText(Arrays.asList(lines));
    }
}
