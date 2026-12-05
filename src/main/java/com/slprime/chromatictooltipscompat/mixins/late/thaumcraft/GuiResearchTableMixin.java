package com.slprime.chromatictooltipscompat.mixins.late.thaumcraft;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.entity.RenderItem;

import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import com.llamalad7.mixinextras.sugar.Local;
import com.slprime.chromatictooltips.TooltipHandler;
import com.slprime.chromatictooltipscompat.util.AspectComponentsComponent;

import thaumcraft.api.aspects.Aspect;
import thaumcraft.client.gui.GuiResearchTable;

@Mixin(value = GuiResearchTable.class, remap = false)
public class GuiResearchTableMixin {

    @Shadow
    private static boolean RESEARCHER_1;

    @Redirect(
        method = "drawAspectText",
        at = @At(
            value = "INVOKE",
            target = "Lthaumcraft/client/lib/UtilsFX;drawCustomTooltip(Lnet/minecraft/client/gui/GuiScreen;Lnet/minecraft/client/renderer/entity/RenderItem;Lnet/minecraft/client/gui/FontRenderer;Ljava/util/List;III)V",
            ordinal = 0))
    private void drawAspectTooltip(GuiScreen gui, RenderItem itemRender, FontRenderer fontRenderer, List<String> lines,
        int x, int y, int subTipColor, @Local Aspect aspect) {
        final List<Object> tooltip = new ArrayList<>(lines);

        if (RESEARCHER_1 && !aspect.isPrimal()) {
            tooltip.add(new AspectComponentsComponent(aspect.getComponents()));
        }

        TooltipHandler.drawHoveringText(tooltip);
    }

    @Redirect(
        method = "drawAspectText",
        at = @At(
            value = "FIELD",
            target = "Lthaumcraft/client/gui/GuiResearchTable;RESEARCHER_1:Z",
            opcode = Opcodes.GETSTATIC))
    private boolean skipComponentsOverlay() {
        return false;
    }
}
