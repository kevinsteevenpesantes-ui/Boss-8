package com.example.bossmod.client.render;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.Identifier;
import java.util.function.Function;

public class CustomModelEntityRenderer<T extends MobEntity, M extends EntityModel<LivingEntityRenderState>>
    extends MobEntityRenderer<T, LivingEntityRenderState, M> {

    private final Identifier texture;

    public CustomModelEntityRenderer(
        EntityRendererFactory.Context context,
        Function<net.minecraft.client.model.ModelPart, M> modelFactory,
        net.minecraft.client.render.entity.model.EntityModelLayer layer,
        float shadowRadius,
        String textureFile
    ) {
        super(context, modelFactory.apply(context.getPart(layer)), shadowRadius);
        this.texture = Identifier.of("bossmod", "textures/entity/" + textureFile);
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    @Override
    public Identifier getTexture(LivingEntityRenderState state) {
        return this.texture;
    }
}
