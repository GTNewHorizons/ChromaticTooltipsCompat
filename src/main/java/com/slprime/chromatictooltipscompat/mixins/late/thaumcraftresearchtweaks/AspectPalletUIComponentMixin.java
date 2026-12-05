package com.slprime.chromatictooltipscompat.mixins.late.thaumcraftresearchtweaks;

import java.util.ArrayList;
import java.util.List;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

import com.slprime.chromatictooltips.TooltipHandler;
import com.slprime.chromatictooltipscompat.util.AspectComponentsComponent;

import elan.tweaks.common.gui.component.UIContext;
import elan.tweaks.common.gui.dto.VectorXY;
import elan.tweaks.thaumcraft.research.frontend.domain.ports.provided.ResearcherKnowledgePort;
import elan.tweaks.thaumcraft.research.frontend.integration.table.gui.component.AspectPalletUIComponent;
import thaumcraft.api.aspects.Aspect;

@Mixin(value = AspectPalletUIComponent.class, remap = false)
public class AspectPalletUIComponentMixin {

    @Shadow
    @Final
    private ResearcherKnowledgePort researcher;

    /**
     * @author SLPrime
     * @reason Draw aspect components inside the Chromatic Tooltips tooltip instead of over it.
     */
    @Overwrite
    private void drawTooltip(Aspect aspect, VectorXY uiOrigin, UIContext context) {
        final List<Object> lines = new ArrayList<>();
        lines.add(aspect.getName());
        lines.add(aspect.getLocalizedDescription());

        if (!aspect.isPrimal() && this.researcher.hasDiscovered(ResearcherKnowledgePort.Knowledge.ResearchExpertise)) {
            lines.add(new AspectComponentsComponent(aspect.getComponents()));
        }

        TooltipHandler.drawHoveringText(lines);
    }
}
