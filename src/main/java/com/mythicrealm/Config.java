package com.mythicrealm;

import net.neoforged.neoforge.common.ModConfigSpec;

/**
 * 通用配置：玩家改 config/mythicrealm-common.toml 即可调整。
 */
public class Config {

    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue ENABLE_ORE_GEN = BUILDER
            .comment("Whether mythril ore generates in the world")
            .define("enableOreGen", true);

    public static final ModConfigSpec.IntValue ORE_VEINS_PER_CHUNK = BUILDER
            .comment("Ore vein attempts per chunk")
            .defineInRange("oreVeinsPerChunk", 4, 0, 32);

    public static final ModConfigSpec SPEC = BUILDER.build();
}
