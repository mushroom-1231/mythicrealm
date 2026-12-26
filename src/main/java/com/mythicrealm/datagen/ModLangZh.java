package com.mythicrealm.datagen;

import com.mythicrealm.MythicRealm;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

/**
 * 中文语言文件。
 */
public class ModLangZh extends LanguageProvider {

    public ModLangZh(PackOutput output) {
        super(output, MythicRealm.MODID, "zh_cn");
    }

    @Override
    protected void addTranslations() {
        add("itemGroup." + MythicRealm.MODID + ".main", "神话之境");

        add("block.mythicrealm.mythril_ore", "密银矿石");
        add("block.mythicrealm.mythril_block", "密银块");
        add("block.mythicrealm.raw_mythril_block", "粗密银块");

        add("item.mythicrealm.mythril_ingot", "密银锥");
        add("item.mythicrealm.raw_mythril", "粗密银");
    }
}
