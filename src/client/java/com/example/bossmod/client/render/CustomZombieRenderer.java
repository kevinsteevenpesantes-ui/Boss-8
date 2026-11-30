package com.example.bossmod.client.render;

import com.example.bossmod.BossMod;
import net.minecraft.client.render.entity.BipedEntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.ZombieEntityModel;
import net.minecraft.client.render.entity.state.ZombieEntityRenderState;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.util.Identifier;

public class CustomZombieRenderer extends BipedEntityRenderer<HostileEntity, ZombieEntityRenderState, ZombieEntityModel<ZombieEntityRenderState>> {
    private final Identifier texture;

    public CustomZombieRenderer(EntityRendererFactory.Context context, String fileName) {
        super(context, new ZombieEntityModel<>(context.getPart(EntityModelLayers.ZOMBIE)), 0.5f);
        this.texture = Identifier.of(BossMod.MOD_ID, "textures/entity/" + fileName);
    }

    @Override
    public ZombieEntityRenderState createRenderState() {
        return new ZombieEntityRenderState();
    }

    @Override
    public void updateRenderState(HostileEntity entity, ZombieEntityRenderState state, float tickDelta) {
        super.updateRenderState(entity, state, tickDelta);
        state.attacking = entity.isAttacking();
    }

    @Override
    public Identifier getTexture(ZombieEntityRenderState state) {
        return this.texture;
    }
}
