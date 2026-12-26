package com.mythicrealm.datagen;

import com.mythicrealm.MythicRealm;
import com.mythicrealm.registry.ModBlocks;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

/**
 * 生成 blockstates/*.json 与 models/block/*.json。
 */
public class ModBlockStateProvider extends BlockStateProvider {

    public ModBlockStateProvider(PackOutput output, ExistingFileHelper helper) {
        super(output, MythicRealm.MODID, helper);
    }

    @Override
    protected void registerStatesAndModels() {
        simpleBlockWithItem(ModBlocks.MYTHRIL_ORE.get(), cubeAll(ModBlocks.MYTHRIL_ORE.get()));
        simpleBlockWithItem(ModBlocks.MYTHRIL_BLOCK.get(), cubeAll(ModBlocks.MYTHRIL_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.RAW_MYTHRIL_BLOCK.get(), cubeAll(ModBlocks.RAW_MYTHRIL_BLOCK.get()));
    }
}
