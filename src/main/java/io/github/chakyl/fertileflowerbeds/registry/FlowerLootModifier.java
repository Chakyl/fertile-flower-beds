package io.github.chakyl.fertileflowerbeds.registry;


import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;

public class FlowerLootModifier extends LootModifier {
    public static final MapCodec<FlowerLootModifier> CODEC = RecordCodecBuilder.mapCodec(inst ->
            LootModifier.codecStart(inst).and(
                    TagKey.codec(Registries.ITEM).fieldOf("harvests_flowers").forGetter(m -> m.allowedToolTag)
            ).apply(inst, FlowerLootModifier::new)
    );

    private final TagKey<Item> allowedToolTag;

    public FlowerLootModifier(LootItemCondition[] conditionsIn, TagKey<Item> allowedToolTag) {
        super(conditionsIn);
        this.allowedToolTag = allowedToolTag;
    }

    @Override
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        BlockState state = context.getParamOrNull(LootContextParams.BLOCK_STATE);
        if (state == null || !state.is(BlockTags.FLOWERS)) return generatedLoot;
        Vec3 origin = context.getParamOrNull(LootContextParams.ORIGIN);
        if (origin != null) {
            BlockState belowState = context.getLevel().getBlockState(BlockPos.containing(origin).below());
            if (belowState.is(FertileTags.FLOWER_BED)) {
                return generatedLoot;
            }
        }
        ItemStack tool = context.getParamOrNull(LootContextParams.TOOL);
        if (tool != null && !tool.isEmpty()) {
            if (tool.is(this.allowedToolTag)) return generatedLoot;
            HolderLookup.RegistryLookup<Enchantment> enchantments = context.getLevel().registryAccess().lookupOrThrow(Registries.ENCHANTMENT);
            int silkTouchLevel = tool.getEnchantmentLevel(enchantments.getOrThrow(Enchantments.SILK_TOUCH));
            if (silkTouchLevel > 0) return generatedLoot;
        }
        generatedLoot.clear();
        return generatedLoot;
    }

    @Override
    public MapCodec<? extends IGlobalLootModifier> codec() {
        return CODEC;
    }
}