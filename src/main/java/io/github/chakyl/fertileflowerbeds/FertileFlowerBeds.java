package io.github.chakyl.fertileflowerbeds;

import io.github.chakyl.fertileflowerbeds.registry.ModElements;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.ModConfigSpec;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


@Mod(FertileFlowerBeds.MODID)
public class FertileFlowerBeds {
    public static final String MODID = "fertileflowerbeds";
    public static final Logger LOGGER = LogManager.getLogger(MODID);
    private static final ModConfigSpec.Builder CONFIG_BUILDER = new ModConfigSpec.Builder();
    public static final FertileConfig CONFIG = new FertileConfig(CONFIG_BUILDER);

    public FertileFlowerBeds(ModContainer container) {
        IEventBus bus = container.getEventBus();
        ModElements.register(bus);
        bus.addListener(this::commonSetup);
        container.registerConfig(ModConfig.Type.COMMON, CONFIG_BUILDER.build());
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
    }
    public static ResourceLocation loc(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }

}