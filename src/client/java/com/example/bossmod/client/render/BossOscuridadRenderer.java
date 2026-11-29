package com.example.bossmod.client.render;

import com.example.bossmod.BossMod;
import com.example.bossmod.BossModClient;
import com.example.bossmod.client.model.BossOscuridadModel;
import com.example.bossmod.entity.BossOscuridadEntity;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

public class BossOscuridadRenderer extends MobEntityRenderer<BossOscuridadEntity, LivingEntityRenderState, BossOscuridadModel> {
    private static final Identifier TEXTURE =
        Identifier.of(BossMod.MOD_ID, "textures/entity/boss_oscuridad.png");

    public BossOscuridadRenderer(EntityRendererFactory.Context context) {
        super(context, new BossOscuridadModel(context.getPart(BossModClient.BOSS_OSCURIDAD_LAYER)), 1.5f);
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    @Override
    public void updateRenderState(BossOscuridadEntity entity, LivingEntityRenderState state, float tickDelta) {
        super.updateRenderState(entity, state, tickDelta);
    }

    @Override
    protected void scale(LivingEntityRenderState state, MatrixStack matrices) {
        float escala = 0.45f;
        matrices.scale(escala, escala, escala);
        matrices.translate(0.0, -0.35, 0.0);
        super.scale(state, matrices);
    }

    @Override
    public Identifier getTexture(LivingEntityRenderState state) {
        return TEXTURE;
    }
}
