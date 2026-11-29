package com.example.bossmod.client.model;

import net.minecraft.client.model.Dilation;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;

public class EsqueletoOscuroModel extends EntityModel<LivingEntityRenderState> {
    public EsqueletoOscuroModel(ModelPart root) {
        super(root);
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData root = modelData.getRoot();
        Dilation d = new Dilation(0.0F);

        root.addChild(
            "head",
            ModelPartBuilder.create().uv(0, 0).cuboid(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, d),
            ModelTransform.pivot(0.0F, 0.0F, 0.0F)
        );
        root.addChild(
            "body",
            ModelPartBuilder.create().uv(16, 16).cuboid(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, d),
            ModelTransform.pivot(0.0F, 0.0F, 0.0F)
        );
        root.addChild(
            "right_arm",
            ModelPartBuilder.create().uv(40, 16).cuboid(-1.0F, -2.0F, -1.0F, 2.0F, 12.0F, 2.0F, d),
            ModelTransform.pivot(5.0F, 2.0F, 0.0F)
        );
        root.addChild(
            "left_arm",
            ModelPartBuilder.create().uv(40, 16).mirrored().cuboid(-1.0F, -2.0F, -1.0F, 2.0F, 12.0F, 2.0F, d).mirrored(false),
            ModelTransform.pivot(-5.0F, 2.0F, 0.0F)
        );
        root.addChild(
            "right_leg",
            ModelPartBuilder.create().uv(0, 16).cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 12.0F, 2.0F, d),
            ModelTransform.pivot(2.0F, 12.0F, 0.0F)
        );
        root.addChild(
            "left_leg",
            ModelPartBuilder.create().uv(0, 16).mirrored().cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 12.0F, 2.0F, d).mirrored(false),
            ModelTransform.pivot(-2.0F, 12.0F, 0.0F)
        );

        return TexturedModelData.of(modelData, 64, 32);
    }
}
