package com.example.bossmod.client.render;

import java.util.function.Function;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.Identifier;

public class CustomModelEntityRenderer<T extends MobEntity, S extends LivingEntityRenderState, M extends EntityModel<S>>
    extends MobEntityRenderer<T, S, M> {

    private final Identifier texture;
    private final float scale;

    public CustomModelEntityRenderer(
        EntityRendererFactory.Context context,
        Function<ModelPart, M> modelFactory,
        EntityModelLayer layer,
        float scale,
        String textureFileName
    ) {
        super(context, modelFactory.apply(context.getPart(layer)), 0.5F * scale);
        this.scale = scale;
        this.texture = Identifier.of("bossmod", "textures/entity/" + textureFileName);
    }

    @Override
    public S createRenderState() {
        return (S) new LivingEntityRenderState();
    }

    @Override
    public Identifier getTexture(S state) {
        return this.texture;
    }

    @Override
    protected void scale(S state, MatrixStack matrices) {
        matrices.scale(this.scale, this.scale, this.scale);
    }
}
