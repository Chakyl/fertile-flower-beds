package io.github.chakyl.fertileflowerbeds.event;


import io.github.chakyl.fertileflowerbeds.FertileFlowerBeds;
import io.github.chakyl.fertileflowerbeds.registry.DataMapRegistry;
import io.github.chakyl.fertileflowerbeds.util.MutationUtils;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;

import java.util.List;

@EventBusSubscriber(modid = FertileFlowerBeds.MODID, value = Dist.CLIENT)
public class TooltipEvents {
    @SubscribeEvent
    public static void tooltipEvent(ItemTooltipEvent event) {
        // TODO: Config
        List<Component> comp = event.getToolTip();
        ItemStack stack = event.getItemStack();

        int tooltipIndex = comp.size();
        Block flowerBlock = null;
        if (stack.getItem() instanceof BlockItem blockItem) {
            flowerBlock = blockItem.getBlock();
        }
        if (flowerBlock == null) return;
        Float spreadChance = BuiltInRegistries.BLOCK.wrapAsHolder(flowerBlock).getData(DataMapRegistry.SPREADING_FLOWERS);
        if (spreadChance == null) return;
        if (Screen.hasShiftDown()) {
            comp.add(tooltipIndex, Component.translatable("tooltip.fertileflowerbeds.spread_info").withStyle(ChatFormatting.WHITE));
            tooltipIndex++;
            comp.add(tooltipIndex, Component.translatable("tooltip.fertileflowerbeds.spread_chance", (int) Math.floor(spreadChance * 100)).withStyle(ChatFormatting.GRAY));
            tooltipIndex++;
            if (MutationUtils.canMutate(flowerBlock)) {
                comp.add(tooltipIndex, Component.translatable("tooltip.fertileflowerbeds.has_mutations").withStyle(ChatFormatting.GREEN));
            }

        } else {
            comp.add(tooltipIndex, Component.translatable("tooltip.fertileflowerbeds.spread_info_hold").withStyle(ChatFormatting.DARK_GRAY));
        }
    }

}