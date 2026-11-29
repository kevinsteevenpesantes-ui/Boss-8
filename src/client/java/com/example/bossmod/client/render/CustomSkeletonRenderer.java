package com.example.bossmod.client.render;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.SkeletonEntityRenderer;
import net.minecraft.client.render.entity.state.SkeletonEntityRenderState;
import net.minecraft.util.Identifier;

public class CustomSkeletonRenderer extends SkeletonEntityRenderer {
    private final Identifier texture;

    public CustomSkeletonRenderer(EntityRendererFactory.Context context, String fileName) {
        super(context);
        this.texture = Identifier.of("bossmod", "textures/entity/" + fileName);
    }

    @Override
    public Identifier getTexture(SkeletonEntityRenderState state) {
        return this.texture;
    }
}
