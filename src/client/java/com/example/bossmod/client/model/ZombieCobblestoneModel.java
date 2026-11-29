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

public class ZombieCobblestoneModel extends EntityModel<LivingEntityRenderState> {
    public ZombieCobblestoneModel(ModelPart root) {
        super(root);
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData root = modelData.getRoot();
        Dilation d = new Dilation(0.0F);

        ModelPartData cabeza = root.addChild(
            "cabeza",
            ModelPartBuilder.create()
                .uv(0, 0).cuboid(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, d)
                .uv(32, 14).cuboid(-4.5F, -6.0F, -5.0F, 9.0F, 1.0F, 1.0F, d),
            ModelTransform.pivot(0.0F, 0.0F, 0.0F)
        );
        cabeza.addChild("corona_3_r1", ModelPartBuilder.create().uv(48, 8).cuboid(-1.0F, -1.5F, -1.0F, 2.0F, 3.0F, 2.0F, d), ModelTransform.of(-2.0F, -9.5F, 2.0F, 0.1745F, 0.0F, 0.2094F));
        cabeza.addChild("corona_2_r1", ModelPartBuilder.create().uv(40, 8).cuboid(-1.0F, -2.0F, -1.0F, 2.0F, 4.0F, 2.0F, d), ModelTransform.of(-1.0F, -10.0F, -2.0F, -0.1745F, 0.0F, 0.1396F));
        cabeza.addChild("corona_1_r1", ModelPartBuilder.create().uv(32, 8).cuboid(-1.0F, -2.0F, -1.0F, 2.0F, 4.0F, 2.0F, d), ModelTransform.of(2.0F, -10.0F, 0.0F, 0.0F, 0.0F, -0.2094F));

        ModelPartData torso = root.addChild(
            "torso",
            ModelPartBuilder.create().uv(16, 16).cuboid(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, d),
            ModelTransform.pivot(0.0F, 0.0F, 0.0F)
        );
        torso.addChild("roca_hombro_izq_r1", ModelPartBuilder.create().uv(44, 0).cuboid(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, d), ModelTransform.of(-7.0F, -1.5F, 0.0F, 0.0F, 0.3491F, -0.3142F));
        torso.addChild("roca_hombro_der_r1", ModelPartBuilder.create().uv(32, 0).cuboid(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, d), ModelTransform.of(7.0F, -1.5F, 0.0F, 0.0F, -0.4363F, 0.2618F));
        torso.addChild("roca_espalda_r1", ModelPartBuilder.create().uv(0, 32).cuboid(-2.0F, -2.5F, -1.0F, 4.0F, 5.0F, 2.0F, d), ModelTransform.of(0.0F, 6.5F, 3.0F, 0.0F, 0.0F, 0.1396F));

        root.addChild("brazo_der", ModelPartBuilder.create().uv(40, 16).cuboid(-2.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, d), ModelTransform.of(6.0F, 2.0F, 0.0F, -1.5708F, 0.0F, 0.0F));
        root.addChild("brazo_izq", ModelPartBuilder.create().uv(32, 48).cuboid(-2.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, d), ModelTransform.of(-6.0F, 2.0F, 0.0F, -1.5708F, 0.0F, 0.0F));
        root.addChild("pierna_der", ModelPartBuilder.create().uv(0, 16).cuboid(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, d), ModelTransform.pivot(2.0F, 12.0F, 0.0F));
        root.addChild("pierna_izq", ModelPartBuilder.create().uv(16, 48).cuboid(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, d), ModelTransform.pivot(-2.0F, 12.0F, 0.0F));

        return TexturedModelData.of(modelData, 64, 64);
    }
}
