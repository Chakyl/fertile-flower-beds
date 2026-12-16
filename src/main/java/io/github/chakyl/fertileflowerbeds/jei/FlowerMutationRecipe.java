package io.github.chakyl.fertileflowerbeds.jei;

import io.github.chakyl.fertileflowerbeds.data.FlowerMutation;
import net.minecraft.world.item.ItemStack;

public class FlowerMutationRecipe {
    final ItemStack primaryFlower;
    final ItemStack secondaryFlower;
    final ItemStack mutatedFlower;
    final float chance;


    public FlowerMutationRecipe(ItemStack flower, FlowerMutation mutation) {
        this.primaryFlower = flower;
        this.secondaryFlower = mutation.getRequiredFlower().asItem().getDefaultInstance();
        this.mutatedFlower = mutation.getMutationFlower().asItem().getDefaultInstance();
        this.chance = mutation.getChance();
    }
}
