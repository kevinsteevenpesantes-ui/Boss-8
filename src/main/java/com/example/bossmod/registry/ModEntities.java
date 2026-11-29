package com.example.bossmod.registry;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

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

    public static void register() {
        // Conecta aquí tus EntityType con Registry.register(Registries.ENTITY_TYPE, ...) y FabricDefaultAttributeRegistry
    }

    public static Map<String, Double> getMaxHealthHearts() {
        return Collections.unmodifiableMap(MAX_HEALTH_HEARTS);
    }
}
