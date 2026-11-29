package com.example.bossmod.client;

import com.example.bossmod.registry.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.entity.CreeperEntityRenderer;
import net.minecraft.client.render.entity.SkeletonEntityRenderer;
import net.minecraft.client.render.entity.SpiderEntityRenderer;
import net.minecraft.client.render.entity.ZombieEntityRenderer;

public class BossModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(ModEntities.BOSS_OSCURIDAD, ZombieEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.MINI_BOSS_OSCURO, ZombieEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.ESQUELETO_FANTASMA, SkeletonEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.CONSUMED_SKELETON, SkeletonEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.DARK_SKELETON, SkeletonEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.COBBLESTONE_ZOMBIE, ZombieEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.DARK_COBBLESTONE_ZOMBIE, ZombieEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.CONSUMED_ZOMBIE, ZombieEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.ARANA_COBBLESTONE_SOMBRAS, SpiderEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.ESQUIRLA_ESTALLANTE, CreeperEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.MINI_CREEPER_ELECTRICO, CreeperEntityRenderer::new);
    }
}
