package com.example.bossmod.client.render;

import net.minecraft.client.render.entity.CreeperEntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.state.CreeperEntityRenderState;
import net.minecraft.util.Identifier;

public class EsquirlaEstallanteRenderer extends CreeperEntityRenderer {
    private static final Identifier TEXTURE = Identifier.of("bossmod", "textures/entity/esquirla_estallante.png");

    public EsquirlaEstallanteRenderer(EntityRendererFactory.Context context) {
        super(context);
    }

    @Override
    public Identifier getTexture(CreeperEntityRenderState state) {
        return TEXTURE;
    }
}
