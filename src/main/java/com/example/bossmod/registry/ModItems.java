package com.example.bossmod.registry;

import com.example.bossmod.BossMod;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public class ModItems {
    private static final List<Item> ITEMS_IN_ORDER = new ArrayList<>();

    public static final Item FRAGMENTO_OSCURO = registerItem(
        "fragmento_oscuro",
        new Item(new Item.Settings().registryKey(itemKey("fragmento_oscuro")))
    );

    public static final Item ESPADA_OSCURA = registerItem(
        "espada_oscura",
        new Item(new Item.Settings().registryKey(itemKey("espada_oscura")))
    );

    public static final Item ESPADA_BLANCA_FANTASMA = registerItem(
        "espada_blanca_fantasma",
        new Item(new Item.Settings().registryKey(itemKey("espada_blanca_fantasma")))
    );

    public static final Item MINERAL_OSCURO_ITEM = registerItem(
        "mineral_oscuro",
        new BlockItem(ModBlocks.MINERAL_OSCURO, new Item.Settings().registryKey(itemKey("mineral_oscuro")))
    );

    // Sustituye cada EntityType por el EntityType<? extends MobEntity> registrado en ModEntities
    public static final Item BOSS_OSCURIDAD_SPAWN_EGG = registerSpawnEgg(
        "boss_oscuridad_spawn_egg", EntityType.ZOMBIE, 0x201434, 0x9B2DEB
    );
    public static final Item MINI_BOSS_OSCURO_SPAWN_EGG = registerSpawnEgg(
        "mini_boss_oscuro_spawn_egg", EntityType.ZOMBIE, 0x2D2341, 0x7841C3
    );
    public static final Item ESQUELETO_FANTASMA_SPAWN_EGG = registerSpawnEgg(
        "esqueleto_fantasma_spawn_egg", EntityType.SKELETON, 0xD7EEFF, 0x6EE6FF
    );
    public static final Item CONSUMED_SKELETON_SPAWN_EGG = registerSpawnEgg(
        "consumed_skeleton_spawn_egg", EntityType.SKELETON, 0x465541, 0x91D24B
    );
    public static final Item DARK_SKELETON_SPAWN_EGG = registerSpawnEgg(
        "dark_skeleton_spawn_egg", EntityType.SKELETON, 0x32323A, 0xB9B9CD
    );
    public static final Item COBBLESTONE_ZOMBIE_SPAWN_EGG = registerSpawnEgg(
        "cobblestone_zombie_spawn_egg", EntityType.ZOMBIE, 0x737373, 0x5A9155
    );
    public static final Item DARK_COBBLESTONE_ZOMBIE_SPAWN_EGG = registerSpawnEgg(
        "dark_cobblestone_zombie_spawn_egg", EntityType.ZOMBIE, 0x3E3E48, 0x8737A5
    );
    public static final Item CONSUMED_ZOMBIE_SPAWN_EGG = registerSpawnEgg(
        "consumed_zombie_spawn_egg", EntityType.ZOMBIE, 0x415F3C, 0xAFE141
    );
    public static final Item ARANA_COBBLESTONE_SOMBRAS_SPAWN_EGG = registerSpawnEgg(
        "arana_cobblestone_sombras_spawn_egg", EntityType.SPIDER, 0x373441, 0xD22D41
    );
    public static final Item ESQUIRLA_ESTALLANTE_SPAWN_EGG = registerSpawnEgg(
        "esquirla_estallante_spawn_egg", EntityType.CREEPER, 0xC34B2D, 0xFFC337
    );
    public static final Item MINI_CREEPER_ELECTRICO_SPAWN_EGG = registerSpawnEgg(
        "mini_creeper_electrico_spawn_egg", EntityType.CREEPER, 0x3791B9, 0x82EBFF
    );

    private static RegistryKey<Item> itemKey(String path) {
        return RegistryKey.of(RegistryKeys.ITEM, Identifier.of(BossMod.MOD_ID, path));
    }

    private static <T extends MobEntity> Item registerSpawnEgg(
        String path, EntityType<T> type, int primaryColor, int secondaryColor
    ) {
        return registerItem(
            path,
            new SpawnEggItem(
                type,
                primaryColor,
                secondaryColor,
                new Item.Settings().registryKey(itemKey(path))
            )
        );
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
    }
}
