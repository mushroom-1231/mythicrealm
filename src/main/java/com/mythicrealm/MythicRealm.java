package com.mythicrealm;

import com.mojang.logging.LogUtils;
import com.mythicrealm.registry.ModBlocks;
import com.mythicrealm.registry.ModCreativeTabs;
import com.mythicrealm.registry.ModItems;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import org.slf4j.Logger;

/**
 * 模组主入口。
 */
@Mod(MythicRealm.MODID)
public class MythicRealm {

    public static final String MODID = "mythicrealm";
    public static final Logger LOGGER = LogUtils.getLogger();

    public MythicRealm(IEventBus modEventBus, ModContainer modContainer) {
        ModBlocks.register(modEventBus);
        ModItems.register(modEventBus);
        ModCreativeTabs.register(modEventBus);

        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);

        LOGGER.info("[Mythic Realm] init done");
    }
}
