package com.example.bossmod.client.render;

import com.example.bossmod.BossModClient;
import com.example.bossmod.client.model.BossOscuridadModel;
import com.example.bossmod.entity.BossOscuridadEntity;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.util.Identifier;

public class BossOscuridadRenderer extends MobEntityRenderer<BossOscuridadEntity, LivingEntityRenderState, BossOscuridadModel> {
    private static final Identifier TEXTURE =
        Identifier.of("bossmod", "textures/entity/boss_oscuridad.png");

    public BossOscuridadRenderer(EntityRendererFactory.Context context) {
        super(context, new BossOscuridadModel(context.getPart(BossModClient.BOSS_OSCURIDAD_LAYER)), 1.5f);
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
