package io.github.chakyl.fertileflowerbeds.registry;


import com.google.common.base.Suppliers;
import com.mojang.serialization.MapCodec;
import io.github.chakyl.fertileflowerbeds.FertileFlowerBeds;
import io.github.chakyl.fertileflowerbeds.block.FlowerBedBlock;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

import static io.github.chakyl.fertileflowerbeds.FertileFlowerBeds.MODID;

public class ModElements {
    private static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);
    private static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);
    private static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
    private static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, MODID);
    private static final DeferredRegister<MapCodec<? extends IGlobalLootModifier>> LOOT_MODIFIERS = DeferredRegister.create(NeoForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, MODID);

    public static final class BlockRegistry {
        /**
         * Forces initialization of this class and all its static fields.
         * Called during mod initialization to ensure all blocks are registered.
         */
        public static void init() {
        }
        public static final DeferredHolder<Block, Block> WOODEN_FLOWER_BED = registerWithItem("wooden_flower_bed", () ->
                new FlowerBedBlock(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).sound(SoundType.WOOD).noOcclusion().strength(1.5F, 6.0F)));

        private static DeferredHolder<Block, Block> registerWithItem(final String name, final Supplier<Block> supplier) {
            return registerWithItem(name, supplier, ItemRegistry::registerBlockItem);
        }

        private static DeferredHolder<Block, Block> registerWithItem(final String name, final Supplier<Block> blockSupplier, final Function<DeferredHolder<Block, Block>, DeferredHolder<Item, Item>> itemSupplier) {
            final DeferredHolder<Block, Block> block = BLOCKS.register(name, blockSupplier);
            final DeferredHolder<Item, Item> item = itemSupplier.apply(block);
            return block;
        }
    }

    public static final class ItemRegistry {
        /**
         * Forces initialization of this class and all its static fields.
         * Called during mod initialization to ensure all items are registered.
         */
        public static void init() {
            // Method intentionally empty - the act of calling it triggers class initialization
        }

        private static final List<DeferredHolder<Item, Item>> ALL_ITEMS = new ArrayList<>();

        /**
         * Creates a registry object for a block item and adds it to the mod creative tab
         *
         * @param block the block
         * @return the registry object
         */
        private static DeferredHolder<Item, Item> registerBlockItem(final DeferredHolder<Block, Block> block) {
            return register(block.getId().getPath(), () -> new BlockItem(block.get(), new Item.Properties()));
        }

        /**
         * Creates a registry object for the given item and adds it to the mod creative tab
         *
         * @param name     the registry name
         * @param supplier the item supplier
         * @return the item registry object
         */
        private static DeferredHolder<Item, Item> register(final String name, final Supplier<Item> supplier) {
            final DeferredHolder<Item, Item> item = ITEMS.register(name, supplier);
            ALL_ITEMS.add(item);
            return item;
        }
    }

    public static final class LootModifierRegistry {
        /**
         * Forces initialization of this class and all its static fields.
         * Called during mod initialization to ensure all blocks are registered.
         */
        public static void init() {
        }

        public static final Supplier<MapCodec<FlowerLootModifier>> FLOWER_LOOT_MODIFIER = LOOT_MODIFIERS.register("flower_loot_modifier", () -> FlowerLootModifier.CODEC);

    }


    public static void register(IEventBus modEventBus) {
        BLOCKS.register(modEventBus);
        ITEMS.register(modEventBus);
        LOOT_MODIFIERS.register(modEventBus);
        CREATIVE_MODE_TABS.register(modEventBus);
        BLOCK_ENTITY_TYPES.register(modEventBus);

        // Force initialization of all registry holder classes
        // This ensures all static fields are initialized during the registration phase
        BlockRegistry.init();
        LootModifierRegistry.init();
        ItemRegistry.init();
    }

}