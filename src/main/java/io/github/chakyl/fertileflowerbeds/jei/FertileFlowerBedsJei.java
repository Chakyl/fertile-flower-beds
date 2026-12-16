package io.github.chakyl.fertileflowerbeds.jei;

import io.github.chakyl.fertileflowerbeds.data.FlowerMutation;
import io.github.chakyl.fertileflowerbeds.registry.DataMapRegistry;
import io.github.chakyl.fertileflowerbeds.registry.ModElements;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;

import java.util.ArrayList;
import java.util.List;

import static io.github.chakyl.fertileflowerbeds.FertileFlowerBeds.loc;


@JeiPlugin
public class FertileFlowerBedsJei implements IModPlugin {

    public static final ResourceLocation UID = loc("plugin");

    @Override
    public void registerCategories(IRecipeCategoryRegistration reg) {
        reg.addRecipeCategories(new FlowerMutationCategory(reg.getJeiHelpers().getGuiHelper()));
    }
    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        ClientLevel level = Minecraft.getInstance().level;
        if (level == null) {
            return;
        }
        List<FlowerMutationRecipe> mutationRecipes = new ArrayList<>();
        Registry<Block> blockRegistry = level.registryAccess().registryOrThrow(Registries.BLOCK);

        blockRegistry.getDataMap(DataMapRegistry.FLOWER_MUTATIONS).forEach((blockKey, value) -> {
            blockRegistry.getOptional(blockKey).ifPresent(block -> {
                Item item = block.asItem();
                if (item != Items.AIR) {
                    for (FlowerMutation mutation : value) {
                        mutationRecipes.add(new FlowerMutationRecipe(item.getDefaultInstance(), mutation));

                    }
                }
            });
        });
        registration.addRecipes(FlowerMutationCategory.TYPE, mutationRecipes);
    }
    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration reg) {
        reg.addRecipeCatalyst(new ItemStack(ModElements.BlockRegistry.WOODEN_FLOWER_BED.get()), FlowerMutationCategory.TYPE);
    }

    @Override
    public ResourceLocation getPluginUid() {
        return UID;
    }
}