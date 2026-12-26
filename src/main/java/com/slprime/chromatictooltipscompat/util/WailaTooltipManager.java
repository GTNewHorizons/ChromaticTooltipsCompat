package com.slprime.chromatictooltipscompat.util;

import java.util.Arrays;

import net.minecraftforge.event.world.WorldEvent;

import com.slprime.chromatictooltips.TooltipHandler;
import com.slprime.chromatictooltips.api.TooltipContext;
import com.slprime.chromatictooltips.api.TooltipRequest;
import com.slprime.chromatictooltips.api.TooltipTarget;
import com.slprime.chromatictooltips.util.TooltipUtils;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import mcp.mobius.waila.overlay.Tooltip;

public class WailaTooltipManager {

    private static final TooltipRequest REQUEST = new TooltipRequest("waila", TooltipTarget.EMPTY, null, null);

    // Both hold a reference to the client world
    private TooltipContext previousContext;
    private Tooltip previousTooltip;

    @SubscribeEvent
    public void onWorldUnload(WorldEvent.Unload event) {
        if (event.world.isRemote) {
            clear();
        }
    }

    public TooltipContext getOrCreateContext(Tooltip tooltip) {
        if (previousContext == null || tooltip != previousTooltip) {
            previousTooltip = tooltip;

            if (previousContext == null) {
                previousContext = new TooltipContext(REQUEST, TooltipHandler.getRendererFor(REQUEST));
            } else {
                previousContext = new TooltipContext(REQUEST, previousContext);
            }

            previousContext.addSection("body", Arrays.asList(new WAILAComponent(tooltip)));
            previousContext.setScaleFactor(
                TooltipUtils.getScaledResolution()
                    .getScaleFactor());
        }

        return previousContext;
    }

    public void clear() {
        previousContext = null;
        previousTooltip = null;
    }

}
