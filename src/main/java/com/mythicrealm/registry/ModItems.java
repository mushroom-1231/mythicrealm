package com.mythicrealm.registry;

import com.mythicrealm.MythicRealm;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * 物品注册表。方块对应的方块物品（BlockItem）也在这里注册。
 */
public class ModItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MythicRealm.MODID);

    public static final DeferredItem<Item> MYTHRIL_INGOT =
            ITEMS.registerSimpleItem("mythril_ingot", new Item.Properties());

    public static final DeferredItem<Item> RAW_MYTHRIL =
            ITEMS.registerSimpleItem("raw_mythril", new Item.Properties());

    public static final DeferredItem<BlockItem> MYTHRIL_ORE_ITEM =
            ITEMS.registerSimpleBlockItem("mythril_ore", ModBlocks.MYTHRIL_ORE);

    public static final DeferredItem<BlockItem> MYTHRIL_BLOCK_ITEM =
            ITEMS.registerSimpleBlockItem("mythril_block", ModBlocks.MYTHRIL_BLOCK);

    public static final DeferredItem<BlockItem> RAW_MYTHRIL_BLOCK_ITEM =
            ITEMS.registerSimpleBlockItem("raw_mythril_block", ModBlocks.RAW_MYTHRIL_BLOCK);

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}
