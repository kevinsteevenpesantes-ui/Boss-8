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

public class CustomModelEntityRenderer<T extends MobEntity, M extends EntityModel<LivingEntityRenderState>>
    extends MobEntityRenderer<T, LivingEntityRenderState, M> {

    private final Identifier texture;
    private final float modelScale;

    public CustomModelEntityRenderer(
        EntityRendererFactory.Context context,
        Function<ModelPart, M> modelFactory,
        EntityModelLayer layer,
        float shadowRadius,
        String textureFile
    ) {
        this(context, modelFactory, layer, shadowRadius, textureFile, 1.0F);
    }

    public CustomModelEntityRenderer(
        EntityRendererFactory.Context context,
        Function<ModelPart, M> modelFactory,
        EntityModelLayer layer,
        float shadowRadius,
        String textureFile,
        float modelScale
    ) {
        super(context, modelFactory.apply(context.getPart(layer)), shadowRadius);
        this.texture = Identifier.of("bossmod", "textures/entity/" + textureFile);
        this.modelScale = modelScale;
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    @Override
    public Identifier getTexture(LivingEntityRenderState state) {
        return this.texture;
    }

    @Override
    protected void scale(LivingEntityRenderState state, MatrixStack matrices) {
        matrices.scale(this.modelScale, this.modelScale, this.modelScale);
    }
}
