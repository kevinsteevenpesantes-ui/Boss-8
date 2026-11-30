package com.example.bossmod.client.render;

import com.example.bossmod.BossMod;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.SpiderEntityModel;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.entity.mob.SpiderEntity;
import net.minecraft.util.Identifier;

public class CustomSpiderRenderer extends MobEntityRenderer<SpiderEntity, LivingEntityRenderState, SpiderEntityModel> {
    private final Identifier texture;

    public CustomSpiderRenderer(EntityRendererFactory.Context context, String fileName) {
        super(context, new SpiderEntityModel(context.getPart(EntityModelLayers.SPIDER)), 0.8f);
        this.texture = Identifier.of(BossMod.MOD_ID, "textures/entity/" + fileName);
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    @Override
    public void updateRenderState(SpiderEntity entity, LivingEntityRenderState state, float tickDelta) {
        super.updateRenderState(entity, state, tickDelta);
    }

    @Override
    public Identifier getTexture(LivingEntityRenderState state) {
        return this.texture;
    }
}
