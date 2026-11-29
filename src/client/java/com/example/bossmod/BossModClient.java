package com.example.bossmod;

import com.example.bossmod.client.model.BossOscuridadModel;
import com.example.bossmod.client.render.AranaCobblestoneSombrasRenderer;
import com.example.bossmod.client.render.BossOscuridadRenderer;
import com.example.bossmod.client.render.CustomCreeperRenderer;
import com.example.bossmod.client.render.CustomSkeletonRenderer;
import com.example.bossmod.client.render.CustomZombieRenderer;
import com.example.bossmod.client.render.EsquirlaEstallanteModelRenderer;
import com.example.bossmod.registry.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.entity.mob.CreeperEntity;
import net.minecraft.entity.mob.SkeletonEntity;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.util.Identifier;

public class BossModClient implements ClientModInitializer {
    public static final EntityModelLayer BOSS_OSCURIDAD_LAYER =
        new EntityModelLayer(Identifier.of(BossMod.MOD_ID, "boss_oscuridad"), "main");

    @Override
    public void onInitializeClient() {
        EntityModelLayerRegistry.registerModelLayer(BOSS_OSCURIDAD_LAYER, BossOscuridadModel::getTexturedModelData);

        EntityRendererRegistry.register(ModEntities.BOSS_OSCURIDAD, BossOscuridadRenderer::new);
        EntityRendererRegistry.register(ModEntities.MINI_BOSS_OSCURO, ctx -> new CustomZombieRenderer(ctx, "mini_boss_oscuro.png"));

        EntityRendererRegistry.register(
            ModEntities.ESQUELETO_FANTASMA,
            (EntityRendererFactory) ctx -> new CustomSkeletonRenderer(ctx, "esqueleto_fantasma.png")
        );
        EntityRendererRegistry.register(
            ModEntities.CONSUMED_SKELETON,
            (EntityRendererFactory) ctx -> new CustomSkeletonRenderer(ctx, "esqueleto_oscuro_.png")
        );
        EntityRendererRegistry.register(
            ModEntities.DARK_SKELETON,
            (EntityRendererFactory) ctx -> new CustomSkeletonRenderer(ctx, "esqueleto_oscuro_.png")
        );

        EntityRendererRegistry.register(
            ModEntities.COBBLESTONE_ZOMBIE,
            (EntityRendererFactory) ctx -> new CustomZombieRenderer(ctx, "zombie_cobblestone_.png")
        );
        EntityRendererRegistry.register(
            ModEntities.DARK_COBBLESTONE_ZOMBIE,
            (EntityRendererFactory) ctx -> new CustomZombieRenderer(ctx, "zombie_cobblestone_oscuro_.png")
        );
        EntityRendererRegistry.register(
            ModEntities.CONSUMED_ZOMBIE,
            (EntityRendererFactory) ctx -> new CustomZombieRenderer(ctx, "zombie_cobblestone_consumido_.png")
        );

        EntityRendererRegistry.register(ModEntities.ARANA_COBBLESTONE_SOMBRAS, AranaCobblestoneSombrasRenderer::new);

        EntityRendererRegistry.register(
            ModEntities.ESQUIRLA_ESTALLANTE,
            (EntityRendererFactory) EsquirlaEstallanteModelRenderer::new
        );
        EntityRendererRegistry.register(
            ModEntities.MINI_CREEPER_ELECTRICO,
            (EntityRendererFactory) ctx -> new CustomCreeperRenderer(ctx, "esquirla_estallante.png")
        );
    }
}
