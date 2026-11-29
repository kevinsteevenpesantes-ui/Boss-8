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
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.CreeperEntity;
import net.minecraft.entity.mob.HostileEntity;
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

    public static final EntityType<BossOscuridadEntity> BOSS_OSCURIDAD = registerEntity(
        "boss_oscuridad",
        EntityType.Builder.create(BossOscuridadEntity::new, SpawnGroup.MONSTER)
            .dimensions(0.9F, 2.4F)
    );

    public static final EntityType<MiniBossOscuroEntity> MINI_BOSS_OSCURO = registerEntity(
        "mini_boss_oscuro",
        EntityType.Builder.create(MiniBossOscuroEntity::new, SpawnGroup.MONSTER)
            .dimensions(0.75F, 2.1F)
    );

    public static final EntityType<EsqueletoFantasmaEntity> ESQUELETO_FANTASMA = registerEntity(
        "esqueleto_fantasma",
        EntityType.Builder.create(EsqueletoFantasmaEntity::new, SpawnGroup.MONSTER)
            .dimensions(0.6F, 1.99F)
    );

    public static final EntityType<ConsumedSkeletonEntity> CONSUMED_SKELETON = registerEntity(
        "consumed_skeleton",
        EntityType.Builder.create(ConsumedSkeletonEntity::new, SpawnGroup.MONSTER)
            .dimensions(0.6F, 1.99F)
    );

    public static final EntityType<DarkSkeletonEntity> DARK_SKELETON = registerEntity(
        "dark_skeleton",
        EntityType.Builder.create(DarkSkeletonEntity::new, SpawnGroup.MONSTER)
            .dimensions(0.6F, 1.99F)
    );

    public static final EntityType<CobblestoneZombieEntity> COBBLESTONE_ZOMBIE = registerEntity(
        "cobblestone_zombie",
        EntityType.Builder.create(CobblestoneZombieEntity::new, SpawnGroup.MONSTER)
            .dimensions(0.6F, 1.95F)
    );

    public static final EntityType<DarkCobblestoneZombieEntity> DARK_COBBLESTONE_ZOMBIE = registerEntity(
        "dark_cobblestone_zombie",
        EntityType.Builder.create(DarkCobblestoneZombieEntity::new, SpawnGroup.MONSTER)
            .dimensions(0.6F, 1.95F)
    );

    public static final EntityType<ConsumedZombieEntity> CONSUMED_ZOMBIE = registerEntity(
        "consumed_zombie",
        EntityType.Builder.create(ConsumedZombieEntity::new, SpawnGroup.MONSTER)
            .dimensions(0.6F, 1.95F)
    );

    public static final EntityType<AranaCobblestoneSombrasEntity> ARANA_COBBLESTONE_SOMBRAS = registerEntity(
        "arana_cobblestone_sombras",
        EntityType.Builder.create(AranaCobblestoneSombrasEntity::new, SpawnGroup.MONSTER)
            .dimensions(1.4F, 0.9F)
    );

    public static final EntityType<EsquirlaEstallanteEntity> ESQUIRLA_ESTALLANTE = registerEntity(
        "esquirla_estallante",
        EntityType.Builder.create(EsquirlaEstallanteEntity::new, SpawnGroup.MONSTER)
            .dimensions(0.6F, 1.7F)
    );

    public static final EntityType<MiniCreeperElectricoEntity> MINI_CREEPER_ELECTRICO = registerEntity(
        "mini_creeper_electrico",
        EntityType.Builder.create(MiniCreeperElectricoEntity::new, SpawnGroup.MONSTER)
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

    private static DefaultAttributeContainer.Builder baseHostileAttributes(String key, double speed, double attackDamage) {
        // Si tus valores en MAX_HEALTH_HEARTS ya son puntos de vida, usa directamente MAX_HEALTH_HEARTS.getOrDefault(key, 20.0)
        // Si son corazones y quieres convertirlos a puntos de vida (1 corazón = 2.0 HP), multiplica por 2.0
        double maxHealth = MAX_HEALTH_HEARTS.getOrDefault(key, 20.0);
        return HostileEntity.createHostileAttributes()
            .add(EntityAttributes.MAX_HEALTH, maxHealth)
            .add(EntityAttributes.MOVEMENT_SPEED, speed)
            .add(EntityAttributes.ATTACK_DAMAGE, attackDamage);
    }

    public static void register() {
        FabricDefaultAttributeRegistry.register(
            BOSS_OSCURIDAD, baseHostileAttributes("boss_oscuridad_phase1", 0.28, 12.0)
        );
        FabricDefaultAttributeRegistry.register(
            MINI_BOSS_OSCURO, baseHostileAttributes("mini_boss_oscuro", 0.28, 8.0)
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
