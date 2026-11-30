package com.example.bossmod.client.render;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.CreeperEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.state.CreeperEntityRenderState;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.util.Identifier;

public class CustomCreeperRenderer extends MobEntityRenderer<HostileEntity, CreeperEntityRenderState, CreeperEntityModel> {
    private final Identifier texture;

    public CustomCreeperRenderer(EntityRendererFactory.Context context, String fileName) {
        super(context, new CreeperEntityModel(context.getPart(EntityModelLayers.CREEPER)), 0.5f);
        this.texture = Identifier.of("bossmod", "textures/entity/" + fileName);
    }

    @Override
    public CreeperEntityRenderState createRenderState() {
        return new CreeperEntityRenderState();
    }

    @Override
    public Identifier getTexture(CreeperEntityRenderState state) {
        return this.texture;
    }
}
