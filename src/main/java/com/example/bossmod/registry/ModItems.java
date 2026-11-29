package com.example.bossmod.registry;

import com.example.bossmod.BossMod;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ToolMaterial;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public class ModItems {
    private static final List<Item> ITEMS_IN_ORDER = new ArrayList<>();

    public static final Item FRAGMENTO_OSCURO = registerItem(
        "fragmento_oscuro",
        new Item(new Item.Settings()
            .registryKey(itemKey("fragmento_oscuro")))
    );

    public static final Item ESPADA_OSCURA = registerItem(
        "espada_oscura",
        new Item(new Item.Settings()
            .registryKey(itemKey("espada_oscura"))
            .sword(ToolMaterial.NETHERITE, 11.0f, -2.2f))
    );

    public static final Item ESPADA_BLANCA_FANTASMA = registerItem(
        "espada_blanca_fantasma",
        new Item(new Item.Settings()
            .registryKey(itemKey("espada_blanca_fantasma"))
            .sword(ToolMaterial.IRON, 1.0f, -1.8f))
    );

    public static final Item MINERAL_OSCURO_ITEM = registerItem(
        "mineral_oscuro",
        new BlockItem(ModBlocks.MINERAL_OSCURO, new Item.Settings()
            .registryKey(itemKey("mineral_oscuro")))
    );

    // Huevos generadores para cada mob del mod
    public static final Item BOSS_OSCURIDAD_SPAWN_EGG = registerSpawnEggItem("boss_oscuridad_spawn_egg");
    public static final Item MINI_BOSS_OSCURO_SPAWN_EGG = registerSpawnEggItem("mini_boss_oscuro_spawn_egg");
    public static final Item ESQUELETO_FANTASMA_SPAWN_EGG = registerSpawnEggItem("esqueleto_fantasma_spawn_egg");
    public static final Item CONSUMED_SKELETON_SPAWN_EGG = registerSpawnEggItem("consumed_skeleton_spawn_egg");
    public static final Item DARK_SKELETON_SPAWN_EGG = registerSpawnEggItem("dark_skeleton_spawn_egg");
    public static final Item COBBLESTONE_ZOMBIE_SPAWN_EGG = registerSpawnEggItem("cobblestone_zombie_spawn_egg");
    public static final Item DARK_COBBLESTONE_ZOMBIE_SPAWN_EGG = registerSpawnEggItem("dark_cobblestone_zombie_spawn_egg");
    public static final Item CONSUMED_ZOMBIE_SPAWN_EGG = registerSpawnEggItem("consumed_zombie_spawn_egg");
    public static final Item ARANA_COBBLESTONE_SOMBRAS_SPAWN_EGG = registerSpawnEggItem("arana_cobblestone_sombras_spawn_egg");
    public static final Item ESQUIRLA_ESTALLANTE_SPAWN_EGG = registerSpawnEggItem("esquirla_estallante_spawn_egg");
    public static final Item MINI_CREEPER_ELECTRICO_SPAWN_EGG = registerSpawnEggItem("mini_creeper_electrico_spawn_egg");

    private static RegistryKey<Item> itemKey(String path) {
        return RegistryKey.of(RegistryKeys.ITEM, Identifier.of(BossMod.MOD_ID, path));
    }

    private static Item registerSpawnEggItem(String path) {
        // Sustituye por SpawnEggItem(entityType, ..., settings) cuando conectes cada EntityType en ModEntities
        return registerItem(path, new Item(new Item.Settings().registryKey(itemKey(path))));
    }

    private static Item registerItem(String path, Item item) {
        Item registered = Registry.register(Registries.ITEM, itemKey(path), item);
        ITEMS_IN_ORDER.add(registered);
        return registered;
    }

    public static List<Item> getAllItems() {
        return Collections.unmodifiableList(ITEMS_IN_ORDER);
    }

    public static void register() {
        // Ítems y huevos registrados en Registries.ITEM
    }
}
