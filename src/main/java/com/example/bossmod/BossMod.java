package com.example.bossmod;

import com.example.bossmod.registry.ModEntities;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.MobEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BossMod implements ModInitializer {
    public static final String MOD_ID = "bossmod";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModEntities.register();

        ServerLivingEntityEvents.ALLOW_DAMAGE.register((entity, source, amount) -> {
            if (entity instanceof MobEntity) {
                Entity attacker = source.getAttacker();
                Entity directSource = source.getSource();
                if (attacker instanceof MobEntity || directSource instanceof MobEntity) {
                    return false;
                }
            }
            return true;
        });
    }
}
