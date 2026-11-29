package com.example.bossmod.client.render;

import com.example.bossmod.client.model.BossOscuridadModel;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.Identifier;

public class BossOscuridadRenderer extends MobEntityRenderer<MobEntity, LivingEntityRenderState, BossOscuridadModel> {
    public static final EntityModelLayer LAYER =
        new EntityModelLayer(Identifier.of("bossmod", "boss_oscuridad"), "main");

    private static final Identifier TEXTURE =
        Identifier.of("bossmod", "textures/entity/boss_oscuridad.png");

    public BossOscuridadRenderer(EntityRendererFactory.Context context) {
        super(context, new BossOscuridadModel(context.getPart(LAYER)), 1.5f);
    }

    @Override
    public Identifier getTexture(LivingEntityRenderState state) {
        return TEXTURE;
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }
}
