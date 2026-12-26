package com.mythicrealm.datagen;

import com.mythicrealm.MythicRealm;
import com.mythicrealm.registry.ModItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

/**
 * 生成 models/item/*.json。
 */
public class ModItemModelProvider extends ItemModelProvider {

    public ModItemModelProvider(PackOutput output, ExistingFileHelper helper) {
        super(output, MythicRealm.MODID, helper);
    }

    @Override
    protected void registerModels() {
        basicItem(ModItems.MYTHRIL_INGOT.get());
        basicItem(ModItems.RAW_MYTHRIL.get());
    }
}
