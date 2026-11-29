package com.example.bossmod.client.render;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.SpiderEntityRenderer;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.util.Identifier;

public class CustomSpiderRenderer extends SpiderEntityRenderer {
    private final Identifier texture;

    public CustomSpiderRenderer(EntityRendererFactory.Context context, String fileName) {
        super(context);
        this.texture = Identifier.of("bossmod", "textures/entity/" + fileName);
    }

    @Override
    public Identifier getTexture(LivingEntityRenderState state) {
        return this.texture;
    }
}
