package io.github.chakyl.fertileflowerbeds.registry;


import com.mojang.serialization.Codec;
import io.github.chakyl.fertileflowerbeds.data.FlowerMutations;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.datamaps.DataMapType;

import static io.github.chakyl.fertileflowerbeds.FertileFlowerBeds.loc;

public class DataMapRegistry {
    public static final DataMapType<Block, FlowerMutations> FLOWER_MUTATIONS = DataMapType.builder(
            loc("flower_mutations"),
            Registries.BLOCK,
            FlowerMutations.CODEC
    ).synced(FlowerMutations.CODEC, false).build();

    public static final DataMapType<Block, Float> SPREADING_FLOWERS = DataMapType.builder(
            loc("spreading_flowers"),
            Registries.BLOCK,
            Codec.FLOAT
    ).synced(Codec.FLOAT, false).build();

    static <T> T getOrDefault(Block block, DataMapType<Block, T> dataMap, T d) {
        T data = block.builtInRegistryHolder().getData(dataMap);
        if(data == null) return d;
        return data;
    }

    static <T> T getOrDefault(Item item, DataMapType<Item, T> dataMap, T d) {
        T data = item.builtInRegistryHolder().getData(dataMap);
        if(data == null) return d;
        return data;
    }
}