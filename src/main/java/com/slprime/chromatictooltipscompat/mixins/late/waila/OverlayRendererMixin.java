package com.slprime.chromatictooltipscompat.mixins.late.waila;

import java.awt.Dimension;

import net.minecraft.client.gui.ScaledResolution;

import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.slprime.chromatictooltips.ChromaticTooltips;
import com.slprime.chromatictooltips.api.TooltipContext;
import com.slprime.chromatictooltips.util.TooltipUtils;
import com.slprime.chromatictooltipscompat.ChromaticTooltipsCompat;

import mcp.mobius.waila.overlay.OverlayConfig;
import mcp.mobius.waila.overlay.OverlayRenderer;
import mcp.mobius.waila.overlay.RayTracing;
import mcp.mobius.waila.overlay.Tooltip;

@Mixin(OverlayRenderer.class)
public class OverlayRendererMixin {

    /**
     * @author SLPrime
     * @reason Redirect WAILA tooltip rendering through Chromatic Tooltips
     */
    @Overwrite(remap = false)
    private static void doRenderOverlay(Tooltip tooltip) {
        final TooltipContext context = ChromaticTooltipsCompat.clientProxy()
            .getWailaTooltipManager()
            .getOrCreateContext(tooltip);
        final TooltipInvoker tooltipInvoker = (TooltipInvoker) tooltip;
        final ScaledResolution screenSize = TooltipUtils.getScaledResolution();
        final Dimension tooltipSize = context.getTooltipSize();
        final int x = ((int) (screenSize.getScaledWidth() / OverlayConfig.scale) - tooltipSize.width - 1)
            * tooltipInvoker.getPos().x
            / 10000;
        final int y = ((int) (screenSize.getScaledHeight() / OverlayConfig.scale) - tooltipSize.height - 1)
            * tooltipInvoker.getPos().y
            / 10000;

        if (!OverlayRenderer.beginBox(ChromaticTooltips.NAME, x, y, tooltipSize.width, tooltipSize.height)) {
            return;
        }

        GL11.glScalef(OverlayConfig.scale, OverlayConfig.scale, 1.0f);
        context.drawAt(x, y);
        GL11.glScalef(1.0f / OverlayConfig.scale, 1.0f / OverlayConfig.scale, 1.0f);
        OverlayRenderer.endBox();
    }

    /**
     * @author SLPrime
     * @reason Clear the previous tooltip context when the tooltip is closed or the player looks away from the target
     */
    @Inject(method = "renderOverlay", at = @At("HEAD"), remap = false)
    private static void renderOverlay(Tooltip tooltip, CallbackInfo ci) {
        if (OverlayRenderer.isOverlayVisible() && (tooltip == null || RayTracing.instance()
            .getTarget() == null)) {
            ChromaticTooltipsCompat.clientProxy()
                .getWailaTooltipManager()
                .clear();
        }
    }

}
