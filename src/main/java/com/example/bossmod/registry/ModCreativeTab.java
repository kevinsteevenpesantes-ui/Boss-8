package com.example.bossmod.registry;

import com.example.bossmod.BossMod;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModCreativeTab {
    public static final RegistryKey<ItemGroup> BOSSMOD_TAB_KEY = RegistryKey.of(
        RegistryKeys.ITEM_GROUP,
        Identifier.of(BossMod.MOD_ID, "bossmod_tab")
    );

    public static final ItemGroup BOSSMOD_TAB = FabricItemGroup.builder()
        .icon(() -> new ItemStack(ModItems.ESPADA_OSCURA))
        .displayName(Text.translatable("itemGroup.bossmod.bossmod_tab"))
        .entries((displayContext, entries) -> {
            for (Item item : ModItems.getAllItems()) {
                entries.add(item);
            }
        })
        .build();

    public static void register() {
        Registry.register(Registries.ITEM_GROUP, BOSSMOD_TAB_KEY, BOSSMOD_TAB);
    }
}
