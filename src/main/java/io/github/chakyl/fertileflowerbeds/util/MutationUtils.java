package io.github.chakyl.fertileflowerbeds.util;

import io.github.chakyl.fertileflowerbeds.data.FlowerMutation;
import io.github.chakyl.fertileflowerbeds.data.FlowerMutations;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;

import static io.github.chakyl.fertileflowerbeds.registry.DataMapRegistry.FLOWER_MUTATIONS;

public class MutationUtils {
    public static boolean isInOtherMutation(Block target) {
        for (FlowerMutations mutations : BuiltInRegistries.BLOCK.getDataMap(FLOWER_MUTATIONS).values()) {
            for (FlowerMutation mutation : mutations) {
                if (mutation.getRequiredFlower() == target || mutation.getMutationFlower() == target) {
                    return true;
                }
            }
        }
        return false;
    }
    // Computationally expensive!!!
    public static boolean canMutate(Block target) {
        return target.builtInRegistryHolder().getData(FLOWER_MUTATIONS) != null || isInOtherMutation(target);
    }
}
