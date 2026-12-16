package io.github.chakyl.fertileflowerbeds.registry;

import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import static io.github.chakyl.fertileflowerbeds.FertileFlowerBeds.loc;

public class FertileTags {
    public static final TagKey<Block> FLOWER_BED = blockTag("flower_bed");
    public static final TagKey<Item> HARVESTS_FLOWERS = itemTag("harvests_flowers");
    public static TagKey<Block> blockTag(String name) {
        return BlockTags.create(loc(name));
    }

    public static TagKey<Item> itemTag(String name) {
        return ItemTags.create(loc(name));
    }
}
