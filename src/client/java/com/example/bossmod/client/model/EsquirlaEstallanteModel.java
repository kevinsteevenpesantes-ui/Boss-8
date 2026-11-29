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
    public EsquirlaEstallanteModel(ModelPart root) {
        super(root);
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData root = modelData.getRoot();
        Dilation d = new Dilation(0.0F);

        root.addChild(
            "core",
            ModelPartBuilder.create().uv(0, 57).cuboid(-3.636F, -3.636F, -3.636F, 7.272F, 7.273F, 7.272F, d),
            ModelTransform.pivot(0.0F, 5.818F, 0.0F)
        );

        ModelPartData shellFront = root.addChild(
            "shell_front",
            ModelPartBuilder.create().uv(0, 8).cuboid(-4.848F, -5.454F, -8.485F, 9.696F, 10.909F, 2.424F, d),
            ModelTransform.pivot(0.0F, 5.818F, 0.0F)
        );
        shellFront.addChild(
            "brow_r_r1",
            ModelPartBuilder.create().uv(147, 74).cuboid(-1.212F, -6.061F, -1.212F, 2.425F, 6.061F, 2.424F, d),
            ModelTransform.of(4.242F, -5.454F, -6.667F, 0.0F, 0.0F, 0.2618F)
        );
        shellFront.addChild(
            "brow_l_r1",
            ModelPartBuilder.create().uv(130, 74).cuboid(-1.213F, -6.061F, -1.212F, 2.425F, 6.061F, 2.424F, d),
            ModelTransform.of(-4.242F, -5.454F, -6.667F, 0.0F, 0.0F, -0.2618F)
        );

        ModelPartData shellBack = root.addChild(
            "shell_back",
            ModelPartBuilder.create().uv(133, 49).cuboid(-4.848F, -5.454F, 6.061F, 9.696F, 10.909F, 2.424F, d),
            ModelTransform.pivot(0.0F, 5.818F, 0.0F)
        );
        shellBack.addChild(
            "crystal_back1_r1",
            ModelPartBuilder.create()
                .uv(209, 5).cuboid(-1.818F, -13.333F, -0.606F, 3.03F, 13.333F, 3.03F, d)
                .uv(188, 5).cuboid(4.242F, -13.333F, -0.606F, 3.03F, 13.333F, 3.03F, d),
            ModelTransform.of(-3.03F, -2.424F, 7.879F, -0.6632F, 0.0F, 0.0F)
        );

        ModelPartData shellL = root.addChild(
            "shell_l",
            ModelPartBuilder.create().uv(81, 16).cuboid(-8.485F, -5.454F, -4.848F, 2.424F, 10.909F, 9.696F, d),
            ModelTransform.pivot(0.0F, 5.818F, 0.0F)
        );
        shellL.addChild(
            "shard1_l_r1",
            ModelPartBuilder.create().uv(95, 50).cuboid(-1.818F, -9.697F, -1.212F, 2.424F, 10.909F, 3.03F, d),
            ModelTransform.of(-9.091F, 3.637F, 0.0F, 0.0F, 0.0F, -1.8326F)
        );
        shellL.addChild(
            "shard0_l_r1",
            ModelPartBuilder.create().uv(49, 51).cuboid(-1.818F, -10.909F, -1.818F, 3.03F, 10.909F, 3.636F, d),
            ModelTransform.of(-9.697F, 0.0F, 0.0F, 0.0F, 0.0F, -0.8727F)
        );

        ModelPartData shellR = root.addChild(
            "shell_r",
            ModelPartBuilder.create().uv(122, 16).cuboid(6.061F, -5.454F, -4.848F, 2.424F, 10.909F, 9.696F, d),
            ModelTransform.pivot(0.0F, 5.818F, 0.0F)
        );
        shellR.addChild(
            "shard1_r_r1",
            ModelPartBuilder.create().uv(114, 50).cuboid(-0.606F, -9.697F, -1.212F, 2.424F, 10.909F, 3.03F, d),
            ModelTransform.of(9.091F, 3.637F, 0.0F, 0.0F, 0.0F, 1.8326F)
        );
        shellR.addChild(
            "shard0_r_r1",
            ModelPartBuilder.create().uv(72, 51).cuboid(-1.212F, -10.909F, -1.818F, 3.03F, 10.909F, 3.636F, d),
            ModelTransform.of(9.697F, 0.0F, 0.0F, 0.0F, 0.0F, 0.8727F)
        );

        ModelPartData shellTop = root.addChild(
            "shell_top",
            ModelPartBuilder.create()
                .uv(0, 86).cuboid(-4.848F, -9.091F, -4.848F, 9.696F, 2.425F, 9.696F, d)
                .uv(163, 6).cuboid(-1.818F, -21.818F, -1.818F, 3.636F, 13.333F, 3.636F, d),
            ModelTransform.pivot(0.0F, 5.818F, 0.0F)
        );
        shellTop.addChild(
            "crystal_top1_r_r1",
            ModelPartBuilder.create().uv(195, 50).cuboid(-1.515F, -9.697F, -1.212F, 3.031F, 9.697F, 3.03F, d),
            ModelTransform.of(3.939F, -8.485F, 0.0F, 0.0F, 0.0F, 0.384F)
        );
        shellTop.addChild(
            "crystal_top1_l_r1",
            ModelPartBuilder.create().uv(174, 50).cuboid(-1.516F, -9.697F, -1.212F, 3.031F, 9.697F, 3.03F, d),
            ModelTransform.of(-3.939F, -8.485F, 0.0F, 0.0F, 0.0F, -0.384F)
        );

        root.addChild(
            "shell_bottom",
            ModelPartBuilder.create().uv(65, 86).cuboid(-4.848F, 6.667F, -4.848F, 9.696F, 2.424F, 9.696F, d),
            ModelTransform.pivot(0.0F, 5.818F, 0.0F)
        );

        root.addChild(
            "orbit",
            ModelPartBuilder.create()
                .uv(51, 95).cuboid(10.909F, -9.697F, -4.848F, 2.424F, 2.424F, 2.424F, d)
                .uv(68, 95).cuboid(-13.333F, 6.061F, 2.424F, 2.424F, 2.424F, 2.424F, d)
                .uv(85, 95).cuboid(8.485F, 8.485F, -8.485F, 2.424F, 2.424F, 2.424F, d)
                .uv(102, 95).cuboid(-12.121F, -12.121F, 4.848F, 2.424F, 2.424F, 2.425F, d),
            ModelTransform.pivot(0.0F, 5.818F, 0.0F)
        );

        root.addChild(
            "tendrils",
            ModelPartBuilder.create()
                .uv(164, 74).cuboid(1.818F, 0.0F, -4.242F, 2.424F, 4.243F, 2.424F, d)
                .uv(232, 74).cuboid(1.818F, 4.243F, -4.242F, 2.424F, 3.03F, 2.424F, d)
                .uv(119, 93).cuboid(2.424F, 7.273F, -3.636F, 1.212F, 1.818F, 1.212F, d)
                .uv(181, 74).cuboid(-4.242F, 0.0F, -4.242F, 2.424F, 4.243F, 2.424F, d)
                .uv(0, 95).cuboid(-4.242F, 4.243F, -4.242F, 2.424F, 3.03F, 2.424F, d)
                .uv(128, 93).cuboid(-3.636F, 7.273F, -3.636F, 1.212F, 1.818F, 1.212F, d)
                .uv(198, 74).cuboid(1.818F, 0.0F, 1.818F, 2.424F, 4.243F, 2.424F, d)
                .uv(17, 95).cuboid(1.818F, 4.243F, 1.818F, 2.424F, 3.03F, 2.424F, d)
                .uv(137, 93).cuboid(2.424F, 7.273F, 2.424F, 1.212F, 1.818F, 1.212F, d)
                .uv(215, 74).cuboid(-4.242F, 0.0F, 1.818F, 2.424F, 4.243F, 2.424F, d)
                .uv(34, 95).cuboid(-4.242F, 4.243F, 1.818F, 2.424F, 3.03F, 2.424F, d)
                .uv(146, 93).cuboid(-3.636F, 7.273F, 2.424F, 1.212F, 1.818F, 1.212F, d),
            ModelTransform.pivot(0.0F, 14.909F, 0.0F)
        );

        return TexturedModelData.of(modelData, 256, 256);
    }
}
