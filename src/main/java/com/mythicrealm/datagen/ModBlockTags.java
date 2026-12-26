package com.mythicrealm.datagen;

import com.mythicrealm.MythicRealm;
import com.mythicrealm.registry.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.BlockTagsProvider;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import javax.annotation.Nullable;
import java.util.concurrent.CompletableFuture;

/**
 * 方块标签：决定用什么工具挖、需要什么等级。
 */
public class ModBlockTags extends BlockTagsProvider {

    public ModBlockTags(PackOutput output,
                        CompletableFuture<HolderLookup.Provider> lookupProvider,
                        @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, MythicRealm.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(
                ModBlocks.MYTHRIL_ORE.get(),
                ModBlocks.MYTHRIL_BLOCK.get(),
                ModBlocks.RAW_MYTHRIL_BLOCK.get());

        tag(BlockTags.NEEDS_IRON_TOOL).add(
                ModBlocks.MYTHRIL_ORE.get(),
                ModBlocks.MYTHRIL_BLOCK.get(),
                ModBlocks.RAW_MYTHRIL_BLOCK.get());
    }
}
