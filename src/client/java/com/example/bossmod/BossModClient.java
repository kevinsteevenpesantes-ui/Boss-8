package com.example.bossmod;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BossModClient implements ClientModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger(BossMod.MOD_ID + "_client");

    @Override
    public void onInitializeClient() {
        // Registra aquí EntityRendererRegistry.register(...) y modelos de entidades del cliente
        LOGGER.info("Cliente de Boss Mod Oscuridad inicializado en Fabric 1.21.4");
    }
}
