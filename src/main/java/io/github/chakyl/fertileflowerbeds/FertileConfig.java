package io.github.chakyl.fertileflowerbeds;

import net.neoforged.neoforge.common.ModConfigSpec;

public class FertileConfig {
    public final ModConfigSpec.DoubleValue globalSpreadChance;

    public FertileConfig(final ModConfigSpec.Builder builder) {
        globalSpreadChance = builder.comment("Global chance for flower beds to spread flowers. This is rolled before the individual flower chance.").defineInRange("global_spread_chance", 0.2, 0.01, 1);



    }
}
