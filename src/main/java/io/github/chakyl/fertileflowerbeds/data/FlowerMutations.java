package io.github.chakyl.fertileflowerbeds.data;

import com.mojang.serialization.Codec;

import java.util.ArrayList;
import java.util.List;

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