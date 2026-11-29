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

public class AranaCobblestoneSombrasModel extends EntityModel<LivingEntityRenderState> {
    public AranaCobblestoneSombrasModel(ModelPart root) {
        super(root);
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData root = modelData.getRoot();
        Dilation d = new Dilation(0.0F);

        ModelPartData cabeza = root.addChild(
            "cabeza",
            ModelPartBuilder.create()
                .uv(0, 0).cuboid(-5.5F, -6.5F, -11.0F, 11.0F, 11.0F, 11.0F, d)
                .uv(64, 34).cuboid(-6.0F, 3.5F, -12.5F, 2.0F, 2.0F, 4.0F, d)
                .uv(76, 34).cuboid(4.0F, 3.5F, -12.5F, 2.0F, 2.0F, 4.0F, d),
            ModelTransform.pivot(0.0F, 12.0F, -4.0F)
        );
        cabeza.addChild(
            "cuerno_der_r1",
            ModelPartBuilder.create().uv(94, 24).cuboid(-1.5F, -2.0F, -1.5F, 3.0F, 4.0F, 3.0F, d),
            ModelTransform.of(2.5F, -8.5F, -6.5F, 0.2443F, 0.0F, -0.1745F)
        );
        cabeza.addChild(
            "cuerno_izq_r1",
            ModelPartBuilder.create().uv(82, 24).cuboid(-1.5F, -2.0F, -1.5F, 3.0F, 4.0F, 3.0F, d),
            ModelTransform.of(-2.5F, -8.5F, -6.5F, 0.2443F, 0.0F, 0.1745F)
        );
        cabeza.addChild(
            "colmillo_der_r1",
            ModelPartBuilder.create().uv(72, 24).cuboid(-1.0F, -2.5F, -1.0F, 2.0F, 5.0F, 2.0F, d),
            ModelTransform.of(2.5F, 5.0F, -11.5F, 0.1396F, 0.0F, 0.1396F)
        );
        cabeza.addChild(
            "colmillo_izq_r1",
            ModelPartBuilder.create().uv(64, 24).cuboid(-1.0F, -2.5F, -1.0F, 2.0F, 5.0F, 2.0F, d),
            ModelTransform.of(-2.5F, 5.0F, -11.5F, 0.1396F, 0.0F, -0.1396F)
        );

        root.addChild(
            "cuello",
            ModelPartBuilder.create().uv(44, 0).cuboid(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, d),
            ModelTransform.pivot(0.0F, 12.0F, 0.0F)
        );

        ModelPartData abdomen = root.addChild(
            "abdomen",
            ModelPartBuilder.create()
                .uv(0, 24).cuboid(-7.0F, -5.0F, 0.0F, 14.0F, 11.0F, 17.0F, d)
                .uv(100, 34).cuboid(-2.0F, 0.0F, 17.0F, 4.0F, 4.0F, 3.0F, d),
            ModelTransform.pivot(0.0F, 12.0F, 4.0F)
        );
        abdomen.addChild(
            "roca_der_r1",
            ModelPartBuilder.create().uv(82, 44).cuboid(-2.0F, -1.5F, -2.0F, 4.0F, 3.0F, 4.0F, d),
            ModelTransform.of(8.0F, 1.5F, 10.0F, 0.0F, 0.3491F, 0.2094F)
        );
        abdomen.addChild(
            "roca_izq_r1",
            ModelPartBuilder.create().uv(64, 44).cuboid(-2.0F, -1.5F, -2.0F, 4.0F, 3.0F, 4.0F, d),
            ModelTransform.of(-8.0F, -0.5F, 7.0F, 0.0F, -0.2618F, -0.1745F)
        );
        abdomen.addChild(
            "espina_3_r1",
            ModelPartBuilder.create().uv(106, 24).cuboid(-1.5F, -2.0F, -1.5F, 3.0F, 4.0F, 3.0F, d),
            ModelTransform.of(0.0F, -7.0F, 13.5F, -0.3142F, 0.0F, 0.0F)
        );
        abdomen.addChild(
            "espina_2_r1",
            ModelPartBuilder.create().uv(94, 24).cuboid(-1.5F, -2.5F, -1.5F, 3.0F, 5.0F, 3.0F, d),
            ModelTransform.of(0.0F, -7.5F, 8.5F, -0.2443F, 0.0F, 0.0F)
        );
        abdomen.addChild(
            "espina_1_r1",
            ModelPartBuilder.create().uv(82, 24).cuboid(-1.5F, -2.0F, -1.5F, 3.0F, 4.0F, 3.0F, d),
            ModelTransform.of(0.0F, -7.0F, 3.5F, -0.1745F, 0.0F, 0.0F)
        );

        ModelPartData pataIzq1 = root.addChild("pata_izq_1", ModelPartBuilder.create(), ModelTransform.of(-4.0F, 12.0F, -1.5F, 0.0F, -0.6981F, 0.0F));
        pataIzq1.addChild("pata_izq_1_caida", ModelPartBuilder.create().uv(76, 0).cuboid(-22.0F, -1.5F, -1.5F, 22.0F, 3.0F, 3.0F, d), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5585F));

        ModelPartData pataIzq2 = root.addChild("pata_izq_2", ModelPartBuilder.create(), ModelTransform.of(-4.0F, 12.0F, 0.0F, 0.0F, -0.2618F, 0.0F));
        pataIzq2.addChild("pata_izq_2_caida", ModelPartBuilder.create().uv(76, 0).cuboid(-22.0F, -1.5F, -1.5F, 22.0F, 3.0F, 3.0F, d), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5585F));

        ModelPartData pataIzq3 = root.addChild("pata_izq_3", ModelPartBuilder.create(), ModelTransform.of(-4.0F, 12.0F, 1.5F, 0.0F, 0.2618F, 0.0F));
        pataIzq3.addChild("pata_izq_3_caida", ModelPartBuilder.create().uv(76, 0).cuboid(-22.0F, -1.5F, -1.5F, 22.0F, 3.0F, 3.0F, d), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5585F));

        ModelPartData pataIzq4 = root.addChild("pata_izq_4", ModelPartBuilder.create(), ModelTransform.of(-4.0F, 12.0F, 3.0F, 0.0F, 0.6981F, 0.0F));
        pataIzq4.addChild("pata_izq_4_caida", ModelPartBuilder.create().uv(76, 0).cuboid(-22.0F, -1.5F, -1.5F, 22.0F, 3.0F, 3.0F, d), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5585F));

        ModelPartData pataDer1 = root.addChild("pata_der_1", ModelPartBuilder.create(), ModelTransform.of(4.0F, 12.0F, -1.5F, 0.0F, 0.6981F, 0.0F));
        pataDer1.addChild("pata_der_1_caida", ModelPartBuilder.create().uv(76, 0).cuboid(0.0F, -1.5F, -1.5F, 22.0F, 3.0F, 3.0F, d), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5585F));

        ModelPartData pataDer2 = root.addChild("pata_der_2", ModelPartBuilder.create(), ModelTransform.of(4.0F, 12.0F, 0.0F, 0.0F, 0.2618F, 0.0F));
        pataDer2.addChild("pata_der_2_caida", ModelPartBuilder.create().uv(76, 0).cuboid(0.0F, -1.5F, -1.5F, 22.0F, 3.0F, 3.0F, d), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5585F));

        ModelPartData pataDer3 = root.addChild("pata_der_3", ModelPartBuilder.create(), ModelTransform.of(4.0F, 12.0F, 1.5F, 0.0F, -0.2618F, 0.0F));
        pataDer3.addChild("pata_der_3_caida", ModelPartBuilder.create().uv(76, 0).cuboid(0.0F, -1.5F, -1.5F, 22.0F, 3.0F, 3.0F, d), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5585F));

        ModelPartData pataDer4 = root.addChild("pata_der_4", ModelPartBuilder.create(), ModelTransform.of(4.0F, 12.0F, 3.0F, 0.0F, -0.6981F, 0.0F));
        pataDer4.addChild("pata_der_4_caida", ModelPartBuilder.create().uv(76, 0).cuboid(0.0F, -1.5F, -1.5F, 22.0F, 3.0F, 3.0F, d), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5585F));

        return TexturedModelData.of(modelData, 128, 64);
    }
}
