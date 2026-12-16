package io.github.chakyl.fertileflowerbeds;

import io.github.chakyl.fertileflowerbeds.registry.ModElements;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


@Mod(FertileFlowerBeds.MODID)
public class FertileFlowerBeds {
    public static final String MODID = "fertileflowerbeds";
    public static final Logger LOGGER = LogManager.getLogger(MODID);

    public FertileFlowerBeds(ModContainer container) {
        IEventBus bus = container.getEventBus();
        ModElements.register(bus);
        bus.addListener(this::commonSetup);

    }

    private void commonSetup(final FMLCommonSetupEvent event) {
    }
    public static ResourceLocation loc(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }

}