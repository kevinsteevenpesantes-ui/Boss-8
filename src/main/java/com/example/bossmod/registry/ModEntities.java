package com.example.bossmod.registry;

import com.example.bossmod.BossMod;
import com.example.bossmod.entity.AranaCobblestoneSombrasEntity;
import com.example.bossmod.entity.BossOscuridadEntity;
import com.example.bossmod.entity.CobblestoneZombieEntity;
import com.example.bossmod.entity.ConsumedSkeletonEntity;
import com.example.bossmod.entity.ConsumedZombieEntity;
import com.example.bossmod.entity.DarkCobblestoneZombieEntity;
import com.example.bossmod.entity.DarkSkeletonEntity;
import com.example.bossmod.entity.EsqueletoFantasmaEntity;
import com.example.bossmod.entity.EsquirlaEstallanteEntity;
import com.example.bossmod.entity.MiniBossOscuroEntity;
import com.example.bossmod.entity.MiniCreeperElectricoEntity;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.mob.MobEntity;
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
        MAX_HEALTH_HEARTS.put("mini_boss_oscuro", 500.0);
        MAX_HEALTH_HEARTS.put("esqueleto_fantasma", 80.0);
        MAX_HEALTH_HEARTS.put("consumed_skeleton", 96.0);
        MAX_HEALTH_HEARTS.put("dark_skeleton", 88.0);
        MAX_HEALTH_HEARTS.put("cobblestone_zombie", 24.0);
        MAX_HEALTH_HEARTS.put("dark_cobblestone_zombie", 36.0);
        MAX_HEALTH_HEARTS.put("consumed_zombie", 50.0);
        MAX_HEALTH_HEARTS.put("arana_cobblestone_sombras", 28.0);
        MAX_HEALTH_HEARTS.put("esquirla_estallante", 16.0);
        MAX_HEALTH_HEARTS.put("mini_creeper_electrico", 12.0);
    }

    public static final EntityType<BossOscuridadEntity> BOSS_OSCURIDAD = registerEntity(
        "boss_oscuridad",
        EntityType.Builder.<BossOscuridadEntity>create(BossOscuridadEntity::new, SpawnGroup.MONSTER)
            .dimensions(4.5F, 19.5F)
    );

    public static final EntityType<MiniBossOscuroEntity> MINI_BOSS_OSCURO = registerEntity(
        "mini_boss_oscuro",
        EntityType.Builder.<MiniBossOscuroEntity>create(MiniBossOscuroEntity::new, SpawnGroup.MONSTER)
            .dimensions(0.9F, 2.9F)
    );

    public static final EntityType<EsqueletoFantasmaEntity> ESQUELETO_FANTASMA = registerEntity(
        "esqueleto_fantasma",
        EntityType.Builder.<EsqueletoFantasmaEntity>create(EsqueletoFantasmaEntity::new, SpawnGroup.MONSTER)
            .dimensions(0.6F, 1.99F)
    );

    public static final EntityType<ConsumedSkeletonEntity> CONSUMED_SKELETON = registerEntity(
        "consumed_skeleton",
        EntityType.Builder.<ConsumedSkeletonEntity>create(ConsumedSkeletonEntity::new, SpawnGroup.MONSTER)
            .dimensions(0.6F, 1.99F)
    );

    public static final EntityType<DarkSkeletonEntity> DARK_SKELETON = registerEntity(
        "dark_skeleton",
        EntityType.Builder.<DarkSkeletonEntity>create(DarkSkeletonEntity::new, SpawnGroup.MONSTER)
            .dimensions(0.6F, 1.99F)
    );

    public static final EntityType<CobblestoneZombieEntity> COBBLESTONE_ZOMBIE = registerEntity(
        "cobblestone_zombie",
        EntityType.Builder.<CobblestoneZombieEntity>create(CobblestoneZombieEntity::new, SpawnGroup.MONSTER)
            .dimensions(0.6F, 1.95F)
    );

    public static final EntityType<DarkCobblestoneZombieEntity> DARK_COBBLESTONE_ZOMBIE = registerEntity(
        "dark_cobblestone_zombie",
        EntityType.Builder.<DarkCobblestoneZombieEntity>create(DarkCobblestoneZombieEntity::new, SpawnGroup.MONSTER)
            .dimensions(0.6F, 1.95F)
    );

    public static final EntityType<ConsumedZombieEntity> CONSUMED_ZOMBIE = registerEntity(
        "consumed_zombie",
        EntityType.Builder.<ConsumedZombieEntity>create(ConsumedZombieEntity::new, SpawnGroup.MONSTER)
            .dimensions(0.6F, 1.95F)
    );

    public static final EntityType<AranaCobblestoneSombrasEntity> ARANA_COBBLESTONE_SOMBRAS = registerEntity(
        "arana_cobblestone_sombras",
        EntityType.Builder.<AranaCobblestoneSombrasEntity>create(AranaCobblestoneSombrasEntity::new, SpawnGroup.MONSTER)
            .dimensions(1.4F, 0.9F)
    );

    public static final EntityType<EsquirlaEstallanteEntity> ESQUIRLA_ESTALLANTE = registerEntity(
        "esquirla_estallante",
        EntityType.Builder.<EsquirlaEstallanteEntity>create(EsquirlaEstallanteEntity::new, SpawnGroup.MONSTER)
            .dimensions(0.6F, 1.7F)
    );

    public static final EntityType<MiniCreeperElectricoEntity> MINI_CREEPER_ELECTRICO = registerEntity(
        "mini_creeper_electrico",
        EntityType.Builder.<MiniCreeperElectricoEntity>create(MiniCreeperElectricoEntity::new, SpawnGroup.MONSTER)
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
        FabricDefaultAttributeRegistry.register(BOSS_OSCURIDAD, BossOscuridadEntity.createBossAttributes());
        FabricDefaultAttributeRegistry.register(MINI_BOSS_OSCURO, MiniBossOscuroEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(ESQUELETO_FANTASMA, EsqueletoFantasmaEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(CONSUMED_SKELETON, ConsumedSkeletonEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(DARK_SKELETON, DarkSkeletonEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(COBBLESTONE_ZOMBIE, CobblestoneZombieEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(DARK_COBBLESTONE_ZOMBIE, DarkCobblestoneZombieEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(CONSUMED_ZOMBIE, ConsumedZombieEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(ARANA_COBBLESTONE_SOMBRAS, AranaCobblestoneSombrasEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(ESQUIRLA_ESTALLANTE, EsquirlaEstallanteEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(MINI_CREEPER_ELECTRICO, MiniCreeperElectricoEntity.createAttributes());
    }

    public static Map<String, Double> getMaxHealthHearts() {
        return Collections.unmodifiableMap(MAX_HEALTH_HEARTS);
    }
}
