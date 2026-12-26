package com.mythicrealm.registry;

import com.mythicrealm.MythicRealm;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * 创造模式物品栅。
 */
public class ModCreativeTabs {

    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MythicRealm.MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MAIN = TABS.register("main",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup." + MythicRealm.MODID + ".main"))
                    .icon(() -> new ItemStack(ModItems.MYTHRIL_INGOT.get()))
                    .displayItems((params, output) -> {
                        output.accept(ModItems.MYTHRIL_INGOT.get());
                        output.accept(ModItems.RAW_MYTHRIL.get());
                        output.accept(ModItems.MYTHRIL_ORE_ITEM.get());
                        output.accept(ModItems.RAW_MYTHRIL_BLOCK_ITEM.get());
                        output.accept(ModItems.MYTHRIL_BLOCK_ITEM.get());
                    })
                    .build());

    public static void register(IEventBus bus) {
        TABS.register(bus);
    }
}
