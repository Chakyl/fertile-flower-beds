package io.github.chakyl.fertileflowerbeds.data;

import com.mojang.serialization.Codec;
import net.minecraft.world.level.block.Block;

import java.util.ArrayList;
import java.util.List;

import static io.github.chakyl.fertileflowerbeds.registry.DataMapRegistry.FLOWER_MUTATIONS;

public class FlowerMutations extends ArrayList<FlowerMutation> {

    public static final Codec<FlowerMutations> CODEC = FlowerMutation.CODEC.listOf().xmap(
            FlowerMutations::new,
            list -> list
    );

    public FlowerMutations() {
    }

    public FlowerMutations(List<FlowerMutation> list) {
        super(list);
    }
}