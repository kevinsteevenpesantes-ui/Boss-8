package com.example.bossmod;

import com.example.bossmod.registry.ModBlocks;
import com.example.bossmod.registry.ModCreativeTab;
import com.example.bossmod.registry.ModEntities;
import com.example.bossmod.registry.ModItems;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BossMod implements ModInitializer {
    public static final String MOD_ID = "bossmod";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModBlocks.register();
        ModEntities.register();
        ModItems.register();
        ModCreativeTab.register();
        LOGGER.info("Boss Mod Oscuridad inicializado en Fabric 1.21.4");
    }
}
