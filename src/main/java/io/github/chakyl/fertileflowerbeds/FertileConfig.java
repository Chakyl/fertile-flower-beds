package io.github.chakyl.fertileflowerbeds;

import net.neoforged.neoforge.common.ModConfigSpec;

public class FertileConfig {
    public final ModConfigSpec.DoubleValue globalSpreadChance;

    public FertileConfig(final ModConfigSpec.Builder builder) {
        globalSpreadChance = builder.comment("Allows splash water bottles to water farmland").defineInRange("splash_potion_watering", 0.2, 0.01, 1);



    }
}
