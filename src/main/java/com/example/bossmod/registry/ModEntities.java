package com.example.bossmod.registry;

import com.example.bossmod.BossMod;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.CreeperEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.SkeletonEntity;
import net.minecraft.entity.mob.SpiderEntity;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public class ModEntities {
    public static final Map<String, Double> MAX_HEALTH_HEARTS = new LinkedHashMap<>();

    static {
        MAX_HEALTH_HEARTS.put("boss_oscuridad_phase1", 3000.0);
        MAX_HEALTH_HEARTS.put("boss_oscuridad_phase2", 7000.0);
        MAX_HEALTH_HEARTS.put("boss_oscuridad_phase3", 18000.0);
        MAX_HEALTH_HEARTS.put("mini_boss_oscuro", 250.0);
        MAX_HEALTH_HEARTS.put("esqueleto_fantasma", 20.0);
        MAX_HEALTH_HEARTS.put("consumed_skeleton", 24.0);
        MAX_HEALTH_HEARTS.put("dark_skeleton", 22.0);
        MAX_HEALTH_HEARTS.put("cobblestone_zombie", 24.0);
        MAX_HEALTH_HEARTS.put("dark_cobblestone_zombie", 32.0);
        MAX_HEALTH_HEARTS.put("consumed_zombie", 36.0);
        MAX_HEALTH_HEARTS.put("arana_cobblestone_sombras", 26.0);
        MAX_HEALTH_HEARTS.put("esquirla_estallante", 12.0);
        MAX_HEALTH_HEARTS.put("mini_creeper_electrico", 10.0);
    }

    public static final EntityType<ZombieEntity> BOSS_OSCURIDAD = registerEntity(
        "boss_oscuridad",
        EntityType.Builder.<ZombieEntity>create(ZombieEntity::new, SpawnGroup.MONSTER)
            .dimensions(0.9F, 2.4F)
    );

    public static final EntityType<ZombieEntity> MINI_BOSS_OSCURO = registerEntity(
        "mini_boss_oscuro",
        EntityType.Builder.<ZombieEntity>create(ZombieEntity::new, SpawnGroup.MONSTER)
            .dimensions(0.75F, 2.1F)
    );

    public static final EntityType<SkeletonEntity> ESQUELETO_FANTASMA = registerEntity(
        "esqueleto_fantasma",
        EntityType.Builder.<SkeletonEntity>create(SkeletonEntity::new, SpawnGroup.MONSTER)
            .dimensions(0.6F, 1.99F)
    );

    public static final EntityType<SkeletonEntity> CONSUMED_SKELETON = registerEntity(
        "consumed_skeleton",
        EntityType.Builder.<SkeletonEntity>create(SkeletonEntity::new, SpawnGroup.MONSTER)
            .dimensions(0.6F, 1.99F)
    );

    public static final EntityType<SkeletonEntity> DARK_SKELETON = registerEntity(
        "dark_skeleton",
        EntityType.Builder.<SkeletonEntity>create(SkeletonEntity::new, SpawnGroup.MONSTER)
            .dimensions(0.6F, 1.99F)
    );

    public static final EntityType<ZombieEntity> COBBLESTONE_ZOMBIE = registerEntity(
        "cobblestone_zombie",
        EntityType.Builder.<ZombieEntity>create(ZombieEntity::new, SpawnGroup.MONSTER)
            .dimensions(0.6F, 1.95F)
    );

    public static final EntityType<ZombieEntity> DARK_COBBLESTONE_ZOMBIE = registerEntity(
        "dark_cobblestone_zombie",
        EntityType.Builder.<ZombieEntity>create(ZombieEntity::new, SpawnGroup.MONSTER)
            .dimensions(0.6F, 1.95F)
    );

    public static final EntityType<ZombieEntity> CONSUMED_ZOMBIE = registerEntity(
        "consumed_zombie",
        EntityType.Builder.<ZombieEntity>create(ZombieEntity::new, SpawnGroup.MONSTER)
            .dimensions(0.6F, 1.95F)
    );

    public static final EntityType<SpiderEntity> ARANA_COBBLESTONE_SOMBRAS = registerEntity(
        "arana_cobblestone_sombras",
        EntityType.Builder.<SpiderEntity>create(SpiderEntity::new, SpawnGroup.MONSTER)
            .dimensions(1.4F, 0.9F)
    );

    public static final EntityType<CreeperEntity> ESQUIRLA_ESTALLANTE = registerEntity(
        "esquirla_estallante",
        EntityType.Builder.<CreeperEntity>create(CreeperEntity::new, SpawnGroup.MONSTER)
            .dimensions(0.6F, 1.7F)
    );

    public static final EntityType<CreeperEntity> MINI_CREEPER_ELECTRICO = registerEntity(
        "mini_creeper_electrico",
        EntityType.Builder.<CreeperEntity>create(CreeperEntity::new, SpawnGroup.MONSTER)
            .dimensions(0.45F, 1.1F)
    );

    private static <T extends MobEntity> EntityType<T> registerEntity(
        String name, EntityType.Builder<T> builder
    ) {
        RegistryKey<EntityType<?>> key = RegistryKey.of(
            RegistryKeys.ENTITY_TYPE, Identifier.of(BossMod.MOD_ID, name)
        );
        return Registry.register(Registries.ENTITY_TYPE, key, builder.build(key));
    }

    public static void register() {
        FabricDefaultAttributeRegistry.register(
            BOSS_OSCURIDAD, ZombieEntity.createZombieAttributes()
                .add(EntityAttributes.MAX_HEALTH, MAX_HEALTH_HEARTS.getOrDefault("boss_oscuridad_phase1", 20.0))
        );
        FabricDefaultAttributeRegistry.register(
            MINI_BOSS_OSCURO, ZombieEntity.createZombieAttributes()
                .add(EntityAttributes.MAX_HEALTH, MAX_HEALTH_HEARTS.getOrDefault("mini_boss_oscuro", 20.0))
        );
        FabricDefaultAttributeRegistry.register(
            ESQUELETO_FANTASMA, SkeletonEntity.createAbstractSkeletonAttributes()
                .add(EntityAttributes.MAX_HEALTH, MAX_HEALTH_HEARTS.getOrDefault("esqueleto_fantasma", 20.0))
        );
        FabricDefaultAttributeRegistry.register(
            CONSUMED_SKELETON, SkeletonEntity.createAbstractSkeletonAttributes()
                .add(EntityAttributes.MAX_HEALTH, MAX_HEALTH_HEARTS.getOrDefault("consumed_skeleton", 24.0))
        );
        FabricDefaultAttributeRegistry.register(
            DARK_SKELETON, SkeletonEntity.createAbstractSkeletonAttributes()
                .add(EntityAttributes.MAX_HEALTH, MAX_HEALTH_HEARTS.getOrDefault("dark_skeleton", 22.0))
        );
        FabricDefaultAttributeRegistry.register(
            COBBLESTONE_ZOMBIE, ZombieEntity.createZombieAttributes()
                .add(EntityAttributes.MAX_HEALTH, MAX_HEALTH_HEARTS.getOrDefault("cobblestone_zombie", 24.0))
        );
        FabricDefaultAttributeRegistry.register(
            DARK_COBBLESTONE_ZOMBIE, ZombieEntity.createZombieAttributes()
                .add(EntityAttributes.MAX_HEALTH, MAX_HEALTH_HEARTS.getOrDefault("dark_cobblestone_zombie", 32.0))
        );
        FabricDefaultAttributeRegistry.register(
            CONSUMED_ZOMBIE, ZombieEntity.createZombieAttributes()
                .add(EntityAttributes.MAX_HEALTH, MAX_HEALTH_HEARTS.getOrDefault("consumed_zombie", 36.0))
        );
        FabricDefaultAttributeRegistry.register(
            ARANA_COBBLESTONE_SOMBRAS, SpiderEntity.createSpiderAttributes()
                .add(EntityAttributes.MAX_HEALTH, MAX_HEALTH_HEARTS.getOrDefault("arana_cobblestone_sombras", 26.0))
        );
        FabricDefaultAttributeRegistry.register(
            ESQUIRLA_ESTALLANTE, CreeperEntity.createCreeperAttributes()
                .add(EntityAttributes.MAX_HEALTH, MAX_HEALTH_HEARTS.getOrDefault("esquirla_estallante", 12.0))
        );
        FabricDefaultAttributeRegistry.register(
            MINI_CREEPER_ELECTRICO, CreeperEntity.createCreeperAttributes()
                .add(EntityAttributes.MAX_HEALTH, MAX_HEALTH_HEARTS.getOrDefault("mini_creeper_electrico", 10.0))
        );
    }

    public static Map<String, Double> getMaxHealthHearts() {
        return Collections.unmodifiableMap(MAX_HEALTH_HEARTS);
    }
}
