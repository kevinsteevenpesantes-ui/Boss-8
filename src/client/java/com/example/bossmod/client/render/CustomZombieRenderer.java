package com.example.bossmod.client.render;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.ZombieEntityRenderer;
import net.minecraft.client.render.entity.state.ZombieEntityRenderState;
import net.minecraft.util.Identifier;

public class CustomZombieRenderer extends ZombieEntityRenderer {
    private final Identifier texture;

    public CustomZombieRenderer(EntityRendererFactory.Context context, String fileName) {
        super(context);
        this.texture = Identifier.of("bossmod", "textures/entity/" + fileName);
    }

    @Override
    public Identifier getTexture(ZombieEntityRenderState state) {
        return this.texture;
    }
}
