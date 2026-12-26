package com.slprime.chromatictooltipscompat;

import net.minecraft.client.resources.IReloadableResourceManager;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;

import com.slprime.chromatictooltips.TooltipRegistry;
import com.slprime.chromatictooltips.util.ItemStackFilterParser;
import com.slprime.chromatictooltips.util.TooltipUtils;
import com.slprime.chromatictooltipscompat.ChromaticTooltipsCompat.ModIds;
import com.slprime.chromatictooltipscompat.event.AdventureBackpackHandler;
import com.slprime.chromatictooltipscompat.event.AppleCoreHandler;
import com.slprime.chromatictooltipscompat.event.AppliedEnergisticsHandler;
import com.slprime.chromatictooltipscompat.event.AvaritiaHandler;
import com.slprime.chromatictooltipscompat.event.BotaniaManaBarPositionTracker;
import com.slprime.chromatictooltipscompat.event.CompatHandler;
import com.slprime.chromatictooltipscompat.event.DraconicEvolutionHandler;
import com.slprime.chromatictooltipscompat.event.EnderCoreHandler;
import com.slprime.chromatictooltipscompat.event.ForestryHandler;
import com.slprime.chromatictooltipscompat.event.GregTechHandler;
import com.slprime.chromatictooltipscompat.event.ModularUI2Handler;
import com.slprime.chromatictooltipscompat.event.NEIHandler;
import com.slprime.chromatictooltipscompat.event.TConstructHandler;
import com.slprime.chromatictooltipscompat.event.WawlaHandler;
import com.slprime.chromatictooltipscompat.filter.GTTierFilterParser;
import com.slprime.chromatictooltipscompat.util.CompatTooltipRequestResolver;
import com.slprime.chromatictooltipscompat.util.NEITargetSanitizer;
import com.slprime.chromatictooltipscompat.util.WailaTooltipManager;

import cpw.mods.fml.common.Loader;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;

public class ClientProxy extends CommonProxy implements IResourceManagerReloadListener {

    public ItemStack chromatic$currentStack;
    private WailaTooltipManager wailaTooltipManager;

    @Override
    public void postInit(FMLPostInitializationEvent event) {
        super.postInit(event);

        if (CompatConfig.notEnoughItemsEnabled && Loader.isModLoaded(ModIds.NEI)) {
            NEIHandler.registerHandler();
            TooltipRegistry.addTargetSanitizer(new NEITargetSanitizer());
        }

        if (CompatConfig.appleCoreEnabled && Loader.isModLoaded(ModIds.APPLECORE)) {
            AppleCoreHandler.registerHandler();
        }

        if (CompatConfig.gregtechEnabled && Loader.isModLoaded(ModIds.GT5uNH)) {
            ItemStackFilterParser.registerCustomFilter("tier", new GTTierFilterParser());
            GregTechHandler.registerHandler();
        }

        if (CompatConfig.enderCoreEnabled && Loader.isModLoaded(ModIds.ENDERCORE)) {
            EnderCoreHandler.registerHandler();
        }

        if (CompatConfig.tinkersConstructEnabled && Loader.isModLoaded(ModIds.TCONSTRUCT)) {
            TConstructHandler.registerHandler();
        }

        if (CompatConfig.draconicEvolutionEnabled && Loader.isModLoaded(ModIds.DRACONIC_EVOLUTION)) {
            DraconicEvolutionHandler.registerHandler();
        }

        if (CompatConfig.appliedEnergisticsEnabled && Loader.isModLoaded(ModIds.APPLIED_ENERGISTICS2)) {
            AppliedEnergisticsHandler.registerHandler();
        }

        if (CompatConfig.botaniaEnabled && Loader.isModLoaded(ModIds.BOTANIA)) {
            BotaniaManaBarPositionTracker.registerHandler();
        }

        if (CompatConfig.adventurebackpackEnabled && Loader.isModLoaded(ModIds.ADVENTUREBACKPACK)) {
            AdventureBackpackHandler.registerHandler();
        }

        if (CompatConfig.forestryEnabled && Loader.isModLoaded(ModIds.FORESTRY)) {
            ForestryHandler.registerHandler();
        }

        if (CompatConfig.wawlaEnabled && Loader.isModLoaded(ModIds.WAWLA)) {
            WawlaHandler.registerHandler();
        }

        if (CompatConfig.avaritiaEnabled && Loader.isModLoaded(ModIds.AVARITIA)) {
            AvaritiaHandler.registerHandler();
        }

        if (CompatConfig.modularUI2Enabled && Loader.isModLoaded(ModIds.MODULARUI2)) {
            ModularUI2Handler.registerHandler();
        }

        if (CompatConfig.wailaEnabled && Loader.isModLoaded(ModIds.WAILA)) {
            wailaTooltipManager = new WailaTooltipManager();
            MinecraftForge.EVENT_BUS.register(wailaTooltipManager);
        }

        if (TooltipUtils.mc()
            .getResourceManager() instanceof IReloadableResourceManager manager) {
            manager.registerReloadListener(this);
        } else {
            CompatHandler.reload();
        }

        TooltipRegistry.addRequestResolver(new CompatTooltipRequestResolver());
        CompatHandler.registerHandler();
    }

    @Override
    public void onResourceManagerReload(IResourceManager resourceManager) {
        CompatHandler.reload();
    }

    public WailaTooltipManager getWailaTooltipManager() {
        return wailaTooltipManager;
    }

}
