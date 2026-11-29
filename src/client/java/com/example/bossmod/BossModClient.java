package com.example.bossmod;

import com.example.bossmod.client.model.AranaCobblestoneSombrasModel;
import com.example.bossmod.client.model.BossOscuridadModel;
import com.example.bossmod.client.model.EsqueletoOscuroModel;
import com.example.bossmod.client.model.EsquirlaEstallanteModel;
import com.example.bossmod.client.model.MiniBossOscuroModel;
import com.example.bossmod.client.model.ZombieCobblestoneModel;
import com.example.bossmod.client.render.CustomCreeperRenderer;
import com.example.bossmod.client.render.CustomModelEntityRenderer;
import com.example.bossmod.client.render.CustomSkeletonRenderer;
import com.example.bossmod.client.render.CustomZombieRenderer;
import com.example.bossmod.registry.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.util.Identifier;

public class BossModClient implements ClientModInitializer {
    public static final EntityModelLayer BOSS_OSCURIDAD_LAYER =
        new EntityModelLayer(Identifier.of("bossmod", "boss_oscuridad"), "main");
    public static final EntityModelLayer MINI_BOSS_OSCURO_LAYER =
        new EntityModelLayer(Identifier.of("bossmod", "mini_boss_oscuro"), "main");
    public static final EntityModelLayer ESQUELETO_OSCURO_LAYER =
        new EntityModelLayer(Identifier.of("bossmod", "esqueleto_oscuro"), "main");
    public static final EntityModelLayer ARANA_COBBLESTONE_SOMBRAS_LAYER =
        new EntityModelLayer(Identifier.of("bossmod", "arana_cobblestone_sombras"), "main");
    public static final EntityModelLayer ZOMBIE_COBBLESTONE_LAYER =
        new EntityModelLayer(Identifier.of("bossmod", "zombie_cobblestone"), "main");
    public static final EntityModelLayer ESQUIRLA_ESTALLANTE_LAYER =
        new EntityModelLayer(Identifier.of("bossmod", "esquirla_estallante"), "main");

    @Override
    public void onInitializeClient() {
        EntityModelLayerRegistry.registerModelLayer(BOSS_OSCURIDAD_LAYER, BossOscuridadModel::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(MINI_BOSS_OSCURO_LAYER, MiniBossOscuroModel::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ESQUELETO_OSCURO_LAYER, EsqueletoOscuroModel::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ARANA_COBBLESTONE_SOMBRAS_LAYER, AranaCobblestoneSombrasModel::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ZOMBIE_COBBLESTONE_LAYER, ZombieCobblestoneModel::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ESQUIRLA_ESTALLANTE_LAYER, EsquirlaEstallanteModel::getTexturedModelData);

        EntityRendererRegistry.register(
            ModEntities.BOSS_OSCURIDAD,
            ctx -> new CustomModelEntityRenderer<>(ctx, BossOscuridadModel::new, BOSS_OSCURIDAD_LAYER, 1.5F, "boss_oscuridad_new.png")
        );
        EntityRendererRegistry.register(
            ModEntities.MINI_BOSS_OSCURO,
            ctx -> new CustomModelEntityRenderer<>(ctx, MiniBossOscuroModel::new, MINI_BOSS_OSCURO_LAYER, 1.0F, "mini_boss_oscuro_.png")
        );
        EntityRendererRegistry.register(
            ModEntities.DARK_SKELETON,
            ctx -> new CustomModelEntityRenderer<>(ctx, EsqueletoOscuroModel::new, ESQUELETO_OSCURO_LAYER, 0.5F, "esqueleto_oscuro_.png")
        );
        EntityRendererRegistry.register(
            ModEntities.CONSUMED_SKELETON,
            ctx -> new CustomModelEntityRenderer<>(ctx, EsqueletoOscuroModel::new, ESQUELETO_OSCURO_LAYER, 0.5F, "esqueleto_oscuro_.png")
        );
        EntityRendererRegistry.register(
            ModEntities.ESQUELETO_FANTASMA,
            ctx -> new CustomSkeletonRenderer(ctx, "esqueleto_fantasma.png")
        );
        EntityRendererRegistry.register(
            ModEntities.COBBLESTONE_ZOMBIE,
            ctx -> new CustomModelEntityRenderer<>(ctx, ZombieCobblestoneModel::new, ZOMBIE_COBBLESTONE_LAYER, 0.5F, "zombie_cobblestone_.png")
        );
        EntityRendererRegistry.register(
            ModEntities.DARK_COBBLESTONE_ZOMBIE,
            ctx -> new CustomModelEntityRenderer<>(ctx, ZombieCobblestoneModel::new, ZOMBIE_COBBLESTONE_LAYER, 0.5F, "zombie_cobblestone_oscuro_.png")
        );
        EntityRendererRegistry.register(
            ModEntities.CONSUMED_ZOMBIE,
            ctx -> new CustomZombieRenderer(ctx, "zombie_cobblestone_consumido_.png")
        );
        EntityRendererRegistry.register(
            ModEntities.ARANA_COBBLESTONE_SOMBRAS,
            ctx -> new CustomModelEntityRenderer<>(ctx, AranaCobblestoneSombrasModel::new, ARANA_COBBLESTONE_SOMBRAS_LAYER, 0.8F, "arana_cobblestone_sombras_.png")
        );
        EntityRendererRegistry.register(
            ModEntities.ESQUIRLA_ESTALLANTE,
            ctx -> new CustomModelEntityRenderer<>(ctx, EsquirlaEstallanteModel::new, ESQUIRLA_ESTALLANTE_LAYER, 0.5F, "esquirla_estallante.png")
        );
        EntityRendererRegistry.register(
            ModEntities.MINI_CREEPER_ELECTRICO,
            ctx -> new CustomCreeperRenderer(ctx, "esquirla_estallante.png")
        );
    }
}
