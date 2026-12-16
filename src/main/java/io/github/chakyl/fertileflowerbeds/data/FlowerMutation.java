package io.github.chakyl.fertileflowerbeds.data;


import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.world.level.block.Block;

import java.util.List;

public class FlowerMutation {
    float chance;
    Block requiredFlower;
    Block mutationFlower;


    public FlowerMutation(float chance, Block requiredFlower, Block mutationFlower) {
        this.chance = chance;
        this.requiredFlower = requiredFlower;
        this.mutationFlower = mutationFlower;
    }


    public Block getMutationFlower() {
        return mutationFlower;
    }

    public void setMutationFlower(Block mutationFlower) {
        this.mutationFlower = mutationFlower;
    }

    public float getChance() {
        return chance;
    }

    public void setChance(float chance) {
        this.chance = chance;
    }

    public Block getRequiredFlower() {
        return requiredFlower;
    }

    public void setRequiredFlower(Block requiredFlower) {
        this.requiredFlower = requiredFlower;
    }



    public static final Codec<FlowerMutation> CODEC = RecordCodecBuilder.create(inst -> inst.group(
            Codec.FLOAT.optionalFieldOf("chance", 1.0f).forGetter(FlowerMutation::getChance),
            BuiltInRegistries.BLOCK.byNameCodec().fieldOf("required_flower").forGetter(FlowerMutation::getRequiredFlower),
            BuiltInRegistries.BLOCK.byNameCodec().fieldOf("mutation_flower").forGetter(FlowerMutation::getMutationFlower)
    ).apply(inst, FlowerMutation::new));
}