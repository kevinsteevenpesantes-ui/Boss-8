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

public class EsquirlaEstallanteModel extends EntityModel<LivingEntityRenderState> {
    private final ModelPart root;

    public EsquirlaEstallanteModel(ModelPart root) {
        super(root);
        this.root = root;
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData rootPartData = modelData.getRoot();

        // Reemplaza o agrega aquí las partes/cajas exportadas de Blockbench
        rootPartData.addChild(
            "body",
            ModelPartBuilder.create().uv(0, 0).cuboid(-4.0F, -12.0F, -4.0F, 8.0F, 12.0F, 8.0F, new Dilation(0.0F)),
            ModelTransform.pivot(0.0F, 24.0F, 0.0F)
        );

        // Textura de 256x256 según Blockbench
        return TexturedModelData.of(modelData, 256, 256);
    }

    @Override
    public void setAngles(LivingEntityRenderState state) {
        super.setAngles(state);
        // Aquí puedes animar partes usando state.limbSwingAngle, state.limbSwingAmplitude, state.age, etc.
    }
}
