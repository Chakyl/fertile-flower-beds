package io.github.chakyl.fertileflowerbeds.jei;

import io.github.chakyl.fertileflowerbeds.FertileFlowerBeds;
import io.github.chakyl.fertileflowerbeds.registry.ModElements;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

import static io.github.chakyl.fertileflowerbeds.FertileFlowerBeds.loc;


public class FlowerMutationCategory implements IRecipeCategory<FlowerMutationRecipe> {
    public static final RecipeType<FlowerMutationRecipe> TYPE = RecipeType.create(FertileFlowerBeds.MODID, "flower_mutation", FlowerMutationRecipe.class);
    public static final ResourceLocation TEXTURE = loc("textures/jei/flower_mutation.png");
    private final IDrawable background;
    private final IDrawable icon;
    private final Component name;

    public FlowerMutationCategory(IGuiHelper guiHelper) {
        this.background = guiHelper.createDrawable(TEXTURE, 0, 0, 180, 24);
        this.icon = guiHelper.createDrawableIngredient(VanillaTypes.ITEM_STACK, new ItemStack(ModElements.BlockRegistry.WOODEN_FLOWER_BED.get().asItem()));
        this.name = Component.translatable("jei.fertileflowerbeds.title.flower_mutation_category");
    }

    @Override
    public IDrawable getBackground() {
        return this.background;
    }


    @Override
    public IDrawable getIcon() {
        return this.icon;
    }

    @Override
    public Component getTitle() {
        return this.name;
    }

    @Override
    public RecipeType<FlowerMutationRecipe> getRecipeType() {
        return TYPE;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, FlowerMutationRecipe recipe, IFocusGroup focuses) {
        builder.addSlot(RecipeIngredientRole.INPUT, 6, 4).addItemStack(recipe.primaryFlower);
        builder.addSlot(RecipeIngredientRole.INPUT, 47, 4).addItemStack(recipe.secondaryFlower);
        builder.addSlot(RecipeIngredientRole.OUTPUT, 97, 4).addItemStack(recipe.mutatedFlower);

    }

    @Override
    public void draw(FlowerMutationRecipe flowerMutationRecipe, IRecipeSlotsView recipeSlotsView, GuiGraphics guiGraphics, double mouseX, double mouseY) {
        IRecipeCategory.super.draw(flowerMutationRecipe, recipeSlotsView, guiGraphics, mouseX, mouseY);
        guiGraphics.drawString(Minecraft.getInstance().font, Component.translatable("jei.fertileflowerbeds.chance",(int) (flowerMutationRecipe.chance * 100) + "%"), 116, 8, 4210752, false);

    }

}