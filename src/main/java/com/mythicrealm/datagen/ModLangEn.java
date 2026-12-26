package com.mythicrealm.datagen;

import com.mythicrealm.MythicRealm;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

/**
 * 英文语言文件。
 */
public class ModLangEn extends LanguageProvider {

    public ModLangEn(PackOutput output) {
        super(output, MythicRealm.MODID, "en_us");
    }

    @Override
    protected void addTranslations() {
        add("itemGroup." + MythicRealm.MODID + ".main", "Mythic Realm");

        add("block.mythicrealm.mythril_ore", "Mythril Ore");
        add("block.mythicrealm.mythril_block", "Block of Mythril");
        add("block.mythicrealm.raw_mythril_block", "Block of Raw Mythril");

        add("item.mythicrealm.mythril_ingot", "Mythril Ingot");
        add("item.mythicrealm.raw_mythril", "Raw Mythril");
    }
}
