package com.slprime.chromatictooltipscompat.util;

import java.util.Arrays;

import org.lwjgl.opengl.GL11;

import com.slprime.chromatictooltips.api.ITooltipComponent;
import com.slprime.chromatictooltips.api.TooltipContext;

import thaumcraft.api.aspects.Aspect;
import thaumcraft.client.lib.UtilsFX;

public class AspectComponentsComponent implements ITooltipComponent {

    private static final int ICON_SIZE = 16;
    private static final int STEP = 18;

    protected final Aspect[] aspects;

    public AspectComponentsComponent(Aspect[] aspects) {
        this.aspects = aspects;
    }

    @Override
    public int getWidth() {
        return STEP * (this.aspects.length - 1) + ICON_SIZE;
    }

    @Override
    public int getHeight() {
        return ICON_SIZE;
    }

    @Override
    public int getSpacing() {
        return 0;
    }

    @Override
    public void draw(int x, int y, int availableWidth, TooltipContext context) {
        GL11.glPushAttrib(GL11.GL_ENABLE_BIT | GL11.GL_COLOR_BUFFER_BIT | GL11.GL_LIGHTING_BIT);

        for (int i = 0; i < this.aspects.length; i++) {
            UtilsFX.drawTag(x + i * STEP, y, this.aspects[i], 0, 0, 0);
        }

        GL11.glPopAttrib();
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(this.aspects);
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof AspectComponentsComponent other && Arrays.equals(this.aspects, other.aspects);
    }
}
