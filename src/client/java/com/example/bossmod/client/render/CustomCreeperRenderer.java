package com.example.bossmod.client.render;

import net.minecraft.client.render.entity.CreeperEntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.state.CreeperEntityRenderState;
import net.minecraft.util.Identifier;

public class CustomCreeperRenderer extends CreeperEntityRenderer {
    private final Identifier texture;

    public CustomCreeperRenderer(EntityRendererFactory.Context context, String fileName) {
        super(context);
        this.texture = Identifier.of("bossmod", "textures/entity/" + fileName);
    }

    @Override
    public Identifier getTexture(CreeperEntityRenderState state) {
        return this.texture;
    }
}
