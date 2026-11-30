package com.example.bossmod.client.render;

import com.example.bossmod.BossMod;
import net.minecraft.client.render.entity.BipedEntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.SkeletonEntityModel;
import net.minecraft.client.render.entity.state.SkeletonEntityRenderState;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.util.Identifier;

public class CustomSkeletonRenderer extends BipedEntityRenderer<HostileEntity, SkeletonEntityRenderState, SkeletonEntityModel<SkeletonEntityRenderState>> {
    private final Identifier texture;

    public CustomSkeletonRenderer(EntityRendererFactory.Context context, String textureName) {
        super(context, new SkeletonEntityModel<>(context.getPart(EntityModelLayers.SKELETON)), 0.5f);
        this.texture = Identifier.of(BossMod.MOD_ID, "textures/entity/" + textureName);
    }

    @Override
    public SkeletonEntityRenderState createRenderState() {
        return new SkeletonEntityRenderState();
    }

    @Override
    public void updateRenderState(HostileEntity entity, SkeletonEntityRenderState state, float tickDelta) {
        super.updateRenderState(entity, state, tickDelta);
        state.attacking = entity.isAttacking();
    }

    @Override
    public Identifier getTexture(SkeletonEntityRenderState state) {
        return this.texture;
    }
}
