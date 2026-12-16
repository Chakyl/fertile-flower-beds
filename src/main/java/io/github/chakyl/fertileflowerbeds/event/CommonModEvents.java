package io.github.chakyl.fertileflowerbeds.event;

import io.github.chakyl.fertileflowerbeds.FertileFlowerBeds;
import io.github.chakyl.fertileflowerbeds.registry.DataMapRegistry;
import io.github.chakyl.fertileflowerbeds.registry.ModElements;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.datamaps.RegisterDataMapTypesEvent;

@EventBusSubscriber(modid = FertileFlowerBeds.MODID)
public class CommonModEvents {
    @SubscribeEvent
    public static void registerDataMapTypes(RegisterDataMapTypesEvent event) {
        event.register(DataMapRegistry.FLOWER_MUTATIONS);
        event.register(DataMapRegistry.SPREADING_FLOWERS);
    }

    @SubscribeEvent
    private static void addToTabs(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
            event.accept(ModElements.BlockRegistry.WOODEN_FLOWER_BED.get());
        }
    }
}
