package com.example.bossmod;

import com.example.bossmod.client.model.EsquirlaEstallanteModel;
import com.example.bossmod.client.render.CustomCreeperRenderer;
import com.example.bossmod.client.render.CustomSkeletonRenderer;
import com.example.bossmod.client.render.CustomSpiderRenderer;
import com.example.bossmod.client.render.CustomZombieRenderer;
import com.example.bossmod.client.render.EsquirlaEstallanteModelRenderer;
import com.example.bossmod.registry.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.util.Identifier;

public class BossModClient implements ClientModInitializer {
    public static final EntityModelLayer ESQUIRLA_ESTALLANTE_LAYER =
        new EntityModelLayer(Identifier.of("bossmod", "esquirla_estallante"), "main");

    @Override
    public void onInitializeClient() {
        EntityModelLayerRegistry.registerModelLayer(
            ESQUIRLA_ESTALLANTE_LAYER,
            EsquirlaEstallanteModel::getTexturedModelData
        );

        EntityRendererRegistry.register(
            ModEntities.BOSS_OSCURIDAD,
            ctx -> new CustomZombieRenderer(ctx, "boss_oscuridad_new.png")
        );
        EntityRendererRegistry.register(
            ModEntities.MINI_BOSS_OSCURO,
            ctx -> new CustomZombieRenderer(ctx, "mini_boss_oscuro_.png")
        );
        EntityRendererRegistry.register(
            ModEntities.ESQUELETO_FANTASMA,
            ctx -> new CustomSkeletonRenderer(ctx, "esqueleto_fantasma.png")
        );
        EntityRendererRegistry.register(
            ModEntities.CONSUMED_SKELETON,
            ctx -> new CustomSkeletonRenderer(ctx, "esqueleto_oscuro_.png")
        );
        EntityRendererRegistry.register(
            ModEntities.DARK_SKELETON,
            ctx -> new CustomSkeletonRenderer(ctx, "esqueleto_oscuro_.png")
        );
        EntityRendererRegistry.register(
            ModEntities.COBBLESTONE_ZOMBIE,
            ctx -> new CustomZombieRenderer(ctx, "zombie_cobblestone_.png")
        );
        EntityRendererRegistry.register(
            ModEntities.DARK_COBBLESTONE_ZOMBIE,
            ctx -> new CustomZombieRenderer(ctx, "zombie_cobblestone_oscuro_.png")
        );
        EntityRendererRegistry.register(
            ModEntities.CONSUMED_ZOMBIE,
            ctx -> new CustomZombieRenderer(ctx, "zombie_cobblestone_consumido_.png")
        );
        EntityRendererRegistry.register(
            ModEntities.ARANA_COBBLESTONE_SOMBRAS,
            ctx -> new CustomSpiderRenderer(ctx, "arana_cobblestone_sombras_.png")
        );
        EntityRendererRegistry.register(
            ModEntities.ESQUIRLA_ESTALLANTE,
            EsquirlaEstallanteModelRenderer::new
        );
        EntityRendererRegistry.register(
            ModEntities.MINI_CREEPER_ELECTRICO,
            ctx -> new CustomCreeperRenderer(ctx, "esquirla_estallante.png")
        );
    }
}
