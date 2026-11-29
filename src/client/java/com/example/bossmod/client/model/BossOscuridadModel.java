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

public class BossOscuridadModel extends EntityModel<LivingEntityRenderState> {
    private final ModelPart legL;
    private final ModelPart legR;
    private final ModelPart torso;
    private final ModelPart armL;
    private final ModelPart sword;
    private final ModelPart armR;
    private final ModelPart head;
    private final ModelPart halo;
    private final ModelPart cape;

    public BossOscuridadModel(ModelPart root) {
        super(root);
        this.legL = root.getChild("leg_l");
        this.legR = root.getChild("leg_r");
        this.torso = root.getChild("torso");
        this.armL = root.getChild("arm_l");
        this.sword = this.armL.getChild("sword");
        this.armR = root.getChild("arm_r");
        this.head = root.getChild("head");
        this.halo = root.getChild("halo");
        this.cape = root.getChild("cape");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData root = modelData.getRoot();
        Dilation d = new Dilation(0.0F);

        root.addChild(
            "leg_l",
            ModelPartBuilder.create()
                .uv(696, 291).cuboid(-16.0F, 108.0F, -30.0F, 28.0F, 12.0F, 46.0F, d)
                .uv(592, 521).cuboid(5.0F, 113.0F, -48.0F, 6.0F, 7.0F, 18.0F, d)
                .uv(690, 521).cuboid(-3.0F, 113.0F, -48.0F, 6.0F, 7.0F, 18.0F, d)
                .uv(788, 521).cuboid(-11.0F, 113.0F, -48.0F, 6.0F, 7.0F, 18.0F, d)
                .uv(904, 188).cuboid(-14.0F, 60.0F, -12.0F, 24.0F, 48.0F, 24.0F, d)
                .uv(309, 429).cuboid(-17.0F, 66.0F, -16.0F, 30.0F, 36.0F, 4.0F, d)
                .uv(347, 350).cuboid(-18.0F, 42.0F, -16.0F, 32.0F, 20.0F, 32.0F, d)
                .uv(921, 449).cuboid(-6.0F, 50.0F, -40.0F, 8.0F, 8.0F, 24.0F, d)
                .uv(0, 196).cuboid(-16.0F, -4.0F, -16.0F, 28.0F, 48.0F, 32.0F, d)
                .uv(503, 273).cuboid(-20.0F, 2.0F, -14.0F, 6.0F, 34.0F, 28.0F, d),
            ModelTransform.pivot(-26.0F, -96.0F, 0.0F)
        );

        root.addChild(
            "leg_r",
            ModelPartBuilder.create()
                .uv(845, 291).cuboid(-12.0F, 108.0F, -30.0F, 28.0F, 12.0F, 46.0F, d)
                .uv(641, 521).cuboid(-11.0F, 113.0F, -48.0F, 6.0F, 7.0F, 18.0F, d)
                .uv(739, 521).cuboid(-3.0F, 113.0F, -48.0F, 6.0F, 7.0F, 18.0F, d)
                .uv(837, 521).cuboid(5.0F, 113.0F, -48.0F, 6.0F, 7.0F, 18.0F, d)
                .uv(0, 269).cuboid(-10.0F, 60.0F, -12.0F, 24.0F, 48.0F, 24.0F, d)
                .uv(378, 429).cuboid(-13.0F, 66.0F, -16.0F, 30.0F, 36.0F, 4.0F, d)
                .uv(476, 350).cuboid(-14.0F, 42.0F, -16.0F, 32.0F, 20.0F, 32.0F, d)
                .uv(0, 494).cuboid(-2.0F, 50.0F, -40.0F, 8.0F, 8.0F, 24.0F, d)
                .uv(121, 196).cuboid(-12.0F, -4.0F, -16.0F, 28.0F, 48.0F, 32.0F, d)
                .uv(572, 273).cuboid(14.0F, 2.0F, -14.0F, 6.0F, 34.0F, 28.0F, d),
            ModelTransform.pivot(26.0F, -96.0F, 0.0F)
        );

        ModelPartData torso = root.addChild(
            "torso",
            ModelPartBuilder.create()
                .uv(97, 285).cuboid(-42.0F, 2.0F, -20.0F, 84.0F, 26.0F, 40.0F, d)
                .uv(0, 366).cuboid(-46.0F, -2.0F, -24.0F, 92.0F, 8.0F, 48.0F, d)
                .uv(43, 536).cuboid(-9.0F, -6.0F, -28.0F, 18.0F, 18.0F, 4.0F, d)
                .uv(1001, 558).cuboid(-4.0F, -1.0F, -30.0F, 8.0F, 8.0F, 2.0F, d)
                .uv(824, 558).cuboid(-36.0F, 1.0F, -27.0F, 6.0F, 9.0F, 2.0F, d)
                .uv(841, 558).cuboid(30.0F, 1.0F, -27.0F, 6.0F, 9.0F, 2.0F, d)
                .uv(526, 540).cuboid(-34.0F, 9.0F, -30.0F, 2.0F, 9.0F, 8.0F, d)
                .uv(547, 540).cuboid(32.0F, 9.0F, -30.0F, 2.0F, 9.0F, 8.0F, d)
                .uv(858, 558).cuboid(-36.0F, 17.0F, -27.0F, 6.0F, 9.0F, 2.0F, d)
                .uv(875, 558).cuboid(30.0F, 17.0F, -27.0F, 6.0F, 9.0F, 2.0F, d)
                .uv(568, 540).cuboid(-34.0F, 25.0F, -30.0F, 2.0F, 9.0F, 8.0F, d)
                .uv(589, 540).cuboid(32.0F, 25.0F, -30.0F, 2.0F, 9.0F, 8.0F, d)
                .uv(892, 558).cuboid(-36.0F, 33.0F, -27.0F, 6.0F, 9.0F, 2.0F, d)
                .uv(909, 558).cuboid(30.0F, 33.0F, -27.0F, 6.0F, 9.0F, 2.0F, d)
                .uv(610, 540).cuboid(-34.0F, 41.0F, -30.0F, 2.0F, 9.0F, 8.0F, d)
                .uv(631, 540).cuboid(32.0F, 41.0F, -30.0F, 2.0F, 9.0F, 8.0F, d)
                .uv(346, 275).cuboid(-24.0F, -32.0F, -15.0F, 48.0F, 34.0F, 30.0F, d)
                .uv(132, 48).cuboid(-46.0F, -86.0F, -24.0F, 92.0F, 56.0F, 48.0F, d)
                .uv(83, 411).cuboid(-30.0F, -94.0F, -18.0F, 60.0F, 12.0F, 36.0F, d)
                .uv(75, 564).cuboid(-36.0F, -38.0F, -31.0F, 72.0F, 4.0F, 8.0F, d)
                .uv(236, 564).cuboid(-36.0F, -50.0F, -31.0F, 72.0F, 4.0F, 8.0F, d)
                .uv(397, 564).cuboid(-36.0F, -62.0F, -31.0F, 72.0F, 4.0F, 8.0F, d)
                .uv(558, 564).cuboid(-36.0F, -74.0F, -31.0F, 72.0F, 4.0F, 8.0F, d)
                .uv(183, 428).cuboid(-3.0F, -74.0F, -33.0F, 6.0F, 40.0F, 3.0F, d)
                .uv(752, 430).cuboid(-13.0F, -68.0F, -27.0F, 26.0F, 28.0F, 5.0F, d),
            ModelTransform.pivot(0.0F, -124.0F, 0.0F)
        );
        torso.addChild("backblade_r_r1", ModelPartBuilder.create().uv(867, 176).cuboid(-3.0F, -62.0F, -4.0F, 6.0F, 66.0F, 12.0F, d), ModelTransform.of(13.0F, -52.0F, 28.0F, -0.3142F, 0.0F, 0.2443F));
        torso.addChild("backblade_l_r1", ModelPartBuilder.create().uv(830, 176).cuboid(-3.0F, -62.0F, -4.0F, 6.0F, 66.0F, 12.0F, d), ModelTransform.of(-13.0F, -52.0F, 28.0F, -0.3142F, 0.0F, -0.2443F));
        torso.addChild("spine4_r1", ModelPartBuilder.create().uv(719, 433).cuboid(-4.0F, -26.0F, -4.0F, 8.0F, 26.0F, 8.0F, d), ModelTransform.of(0.0F, -78.0F, 26.0F, -0.4887F, 0.0F, 0.0F));
        torso.addChild("spine3_r1", ModelPartBuilder.create().uv(65, 478).cuboid(-4.0F, -23.0F, -4.0F, 8.0F, 23.0F, 8.0F, d), ModelTransform.of(0.0F, -68.0F, 26.0F, -0.4887F, 0.0F, 0.0F));
        torso.addChild("spine2_r1", ModelPartBuilder.create().uv(905, 478).cuboid(-4.0F, -20.0F, -4.0F, 8.0F, 20.0F, 8.0F, d), ModelTransform.of(0.0F, -58.0F, 26.0F, -0.4887F, 0.0F, 0.0F));
        torso.addChild("spine1_r1", ModelPartBuilder.create().uv(886, 511).cuboid(-4.0F, -17.0F, -4.0F, 8.0F, 17.0F, 8.0F, d), ModelTransform.of(0.0F, -48.0F, 26.0F, -0.4887F, 0.0F, 0.0F));
        torso.addChild("spine0_r1", ModelPartBuilder.create().uv(88, 540).cuboid(-4.0F, -14.0F, -4.0F, 8.0F, 14.0F, 8.0F, d), ModelTransform.of(0.0F, -38.0F, 26.0F, -0.4887F, 0.0F, 0.0F));
        torso.addChild("loin_r_r1", ModelPartBuilder.create().uv(144, 428).cuboid(-8.0F, 0.0F, -2.0F, 16.0F, 40.0F, 3.0F, d), ModelTransform.of(22.0F, 26.0F, -22.0F, -0.1396F, 0.0F, 0.0698F));
        torso.addChild("loin_l_r1", ModelPartBuilder.create().uv(105, 428).cuboid(-8.0F, 0.0F, -2.0F, 16.0F, 40.0F, 3.0F, d), ModelTransform.of(-22.0F, 26.0F, -22.0F, -0.1396F, 0.0F, -0.0698F));
        torso.addChild("loin_c_r1", ModelPartBuilder.create().uv(641, 248).cuboid(-12.0F, 0.0F, -2.0F, 24.0F, 58.0F, 3.0F, d), ModelTransform.of(0.0F, 24.0F, -23.0F, -0.1047F, 0.0F, 0.0F));

        ModelPartData armL = root.addChild(
            "arm_l",
            ModelPartBuilder.create()
                .uv(242, 212).cuboid(-18.0F, -14.0F, -24.0F, 42.0F, 32.0F, 48.0F, d)
                .uv(121, 474).cuboid(-16.0F, -12.0F, -28.0F, 38.0F, 26.0F, 4.0F, d)
                .uv(604, 192).cuboid(-14.0F, 16.0F, -14.0F, 28.0F, 52.0F, 28.0F, d)
                .uv(321, 540).cuboid(-38.0F, 42.0F, -4.0F, 26.0F, 10.0F, 8.0F, d)
                .uv(512, 36).cuboid(-18.0F, 64.0F, -18.0F, 34.0F, 60.0F, 36.0F, d)
                .uv(276, 415).cuboid(-20.0F, 78.0F, -20.0F, 38.0F, 8.0F, 40.0F, d)
                .uv(590, 415).cuboid(-20.0F, 108.0F, -20.0F, 38.0F, 8.0F, 40.0F, d)
                .uv(605, 348).cuboid(-15.0F, 122.0F, -15.0F, 28.0F, 22.0F, 30.0F, d)
                .uv(57, 510).cuboid(-4.0F, 142.0F, -15.0F, 8.0F, 20.0F, 7.0F, d)
                .uv(119, 510).cuboid(-4.0F, 142.0F, -8.0F, 8.0F, 20.0F, 7.0F, d)
                .uv(181, 510).cuboid(-4.0F, 142.0F, -1.0F, 8.0F, 20.0F, 7.0F, d)
                .uv(243, 510).cuboid(-4.0F, 142.0F, 6.0F, 8.0F, 20.0F, 7.0F, d),
            ModelTransform.pivot(-68.0F, -200.0F, 0.0F)
        );
        armL.addChild("claw3_l_r1", ModelPartBuilder.create().uv(680, 473).cuboid(-2.0F, 0.0F, -1.5F, 4.0F, 26.0F, 3.0F, d), ModelTransform.of(0.0F, 160.0F, 9.5F, -0.2443F, 0.0F, 0.0F));
        armL.addChild("claw2_l_r1", ModelPartBuilder.create().uv(650, 473).cuboid(-2.0F, 0.0F, -1.5F, 4.0F, 26.0F, 3.0F, d), ModelTransform.of(0.0F, 160.0F, 2.5F, -0.2443F, 0.0F, 0.0F));
        armL.addChild("claw1_l_r1", ModelPartBuilder.create().uv(620, 473).cuboid(-2.0F, 0.0F, -1.5F, 4.0F, 26.0F, 3.0F, d), ModelTransform.of(0.0F, 160.0F, -4.5F, -0.2443F, 0.0F, 0.0F));
        armL.addChild("claw0_l_r1", ModelPartBuilder.create().uv(590, 473).cuboid(-2.0F, 0.0F, -1.5F, 4.0F, 26.0F, 3.0F, d), ModelTransform.of(0.0F, 160.0F, -11.5F, -0.2443F, 0.0F, 0.0F));
        armL.addChild("pspike2_l_r1", ModelPartBuilder.create().uv(447, 433).cuboid(-4.0F, -32.0F, -4.0F, 8.0F, 32.0F, 8.0F, d), ModelTransform.of(-10.0F, -12.0F, 10.0F, 0.0F, 0.0F, -0.5236F));
        armL.addChild("pspike1_l_r1", ModelPartBuilder.create().uv(281, 326).cuboid(-4.0F, -46.0F, -4.0F, 8.0F, 46.0F, 8.0F, d), ModelTransform.of(2.0F, -12.0F, 0.0F, 0.0F, 0.0F, -0.3142F));
        armL.addChild("pspike0_l_r1", ModelPartBuilder.create().uv(202, 433).cuboid(-4.0F, -34.0F, -4.0F, 8.0F, 34.0F, 8.0F, d), ModelTransform.of(14.0F, -12.0F, -10.0F, 0.0F, 0.0F, -0.1396F));

        ModelPartData sword = armL.addChild("sword", ModelPartBuilder.create(), ModelTransform.pivot(-1.0F, 133.0F, 0.0F));
        sword.addChild(
            "s_toothB5_r1",
            ModelPartBuilder.create()
                .uv(50, 562).cuboid(28.8F, -190.8F, -5.4F, 10.8F, 12.6F, 10.8F, d)
                .uv(25, 562).cuboid(-39.6F, -181.8F, -5.4F, 10.8F, 12.6F, 10.8F, d)
                .uv(0, 562).cuboid(28.8F, -172.8F, -5.4F, 10.8F, 12.6F, 10.8F, d)
                .uv(999, 538).cuboid(-39.6F, -163.8F, -5.4F, 10.8F, 12.6F, 10.8F, d)
                .uv(974, 538).cuboid(28.8F, -154.8F, -5.4F, 10.8F, 12.6F, 10.8F, d)
                .uv(949, 538).cuboid(-39.6F, -145.8F, -5.4F, 10.8F, 12.6F, 10.8F, d)
                .uv(924, 538).cuboid(28.8F, -136.8F, -5.4F, 10.8F, 12.6F, 10.8F, d)
                .uv(899, 538).cuboid(-39.6F, -127.8F, -5.4F, 10.8F, 12.6F, 10.8F, d)
                .uv(874, 538).cuboid(28.8F, -118.8F, -5.4F, 10.8F, 12.6F, 10.8F, d)
                .uv(849, 538).cuboid(-39.6F, -109.8F, -5.4F, 10.8F, 12.6F, 10.8F, d)
                .uv(824, 538).cuboid(28.8F, -100.8F, -5.4F, 10.8F, 12.6F, 10.8F, d)
                .uv(799, 538).cuboid(-39.6F, -91.8F, -5.4F, 10.8F, 12.6F, 10.8F, d)
                .uv(413, 10).cuboid(-5.4F, -241.2F, -9.36F, 10.8F, 169.2F, 18.72F, d)
                .uv(294, 541).cuboid(-3.6F, -273.6F, -8.1F, 7.2F, 18.0F, 16.2F, d)
                .uv(0, 541).cuboid(-10.8F, -255.6F, -8.1F, 21.6F, 25.2F, 16.2F, d)
                .uv(846, 479).cuboid(-18.0F, -230.4F, -8.1F, 36.0F, 36.0F, 16.2F, d)
                .uv(513, 434).cuboid(-25.2F, -194.4F, -8.1F, 50.4F, 54.0F, 16.2F, d)
                .uv(0, 384).cuboid(-28.8F, -140.4F, -8.1F, 57.6F, 72.0F, 16.2F, d)
                .uv(225, 544).cuboid(-19.8F, -68.4F, -10.8F, 39.6F, 14.4F, 21.6F, d)
                .uv(521, 492).cuboid(-10.8F, -50.4F, -19.8F, 21.6F, 14.4F, 39.6F, d)
                .uv(953, 389).cuboid(64.8F, -90.0F, -12.6F, 18.0F, 57.6F, 25.2F, d)
                .uv(904, 389).cuboid(-82.8F, -90.0F, -12.6F, 18.0F, 57.6F, 25.2F, d)
                .uv(324, 488).cuboid(-72.0F, -54.0F, -16.2F, 144.0F, 21.6F, 32.4F, d)
                .uv(750, 544).cuboid(-7.5F, -23.4F, -7.5F, 15.0F, 5.4F, 15.0F, d)
                .uv(701, 544).cuboid(-7.5F, -5.4F, -7.5F, 15.0F, 5.4F, 15.0F, d)
                .uv(652, 544).cuboid(-7.5F, 12.6F, -7.5F, 15.0F, 5.4F, 15.0F, d)
                .uv(268, 435).cuboid(-6.25F, -32.4F, -6.25F, 12.5F, 57.6F, 12.5F, d)
                .uv(0, 523).cuboid(-5.0F, 28.8F, -12.5F, 10.0F, 14.4F, 25.0F, d)
                .uv(938, 486).cuboid(-10.0F, 25.2F, -10.0F, 20.0F, 21.6F, 20.0F, d),
            ModelTransform.of(0.0F, 0.0F, 0.0F, 2.1817F, 0.0F, 0.0F)
        );

        ModelPartData armR = root.addChild(
            "arm_r",
            ModelPartBuilder.create()
                .uv(423, 212).cuboid(-24.0F, -14.0F, -24.0F, 42.0F, 32.0F, 48.0F, d)
                .uv(206, 474).cuboid(-22.0F, -12.0F, -28.0F, 38.0F, 26.0F, 4.0F, d)
                .uv(717, 192).cuboid(-14.0F, 16.0F, -14.0F, 28.0F, 52.0F, 28.0F, d)
                .uv(390, 540).cuboid(12.0F, 42.0F, -4.0F, 26.0F, 10.0F, 8.0F, d)
                .uv(653, 36).cuboid(-16.0F, 64.0F, -18.0F, 34.0F, 60.0F, 36.0F, d)
                .uv(433, 415).cuboid(-18.0F, 78.0F, -20.0F, 38.0F, 8.0F, 40.0F, d)
                .uv(747, 415).cuboid(-18.0F, 108.0F, -20.0F, 38.0F, 8.0F, 40.0F, d)
                .uv(722, 348).cuboid(-13.0F, 122.0F, -15.0F, 28.0F, 22.0F, 30.0F, d)
                .uv(88, 510).cuboid(-4.0F, 142.0F, -15.0F, 8.0F, 20.0F, 7.0F, d)
                .uv(150, 510).cuboid(-4.0F, 142.0F, -8.0F, 8.0F, 20.0F, 7.0F, d)
                .uv(212, 510).cuboid(-4.0F, 142.0F, -1.0F, 8.0F, 20.0F, 7.0F, d)
                .uv(274, 510).cuboid(-4.0F, 142.0F, 6.0F, 8.0F, 20.0F, 7.0F, d),
            ModelTransform.pivot(68.0F, -200.0F, 0.0F)
        );
        armR.addChild("claw3_r_r1", ModelPartBuilder.create().uv(695, 473).cuboid(-2.0F, 0.0F, -1.5F, 4.0F, 26.0F, 3.0F, d), ModelTransform.of(0.0F, 160.0F, 9.5F, -0.2443F, 0.0F, 0.0F));
        armR.addChild("claw2_r_r1", ModelPartBuilder.create().uv(665, 473).cuboid(-2.0F, 0.0F, -1.5F, 4.0F, 26.0F, 3.0F, d), ModelTransform.of(0.0F, 160.0F, 2.5F, -0.2443F, 0.0F, 0.0F));
        armR.addChild("claw1_r_r1", ModelPartBuilder.create().uv(635, 473).cuboid(-2.0F, 0.0F, -1.5F, 4.0F, 26.0F, 3.0F, d), ModelTransform.of(0.0F, 160.0F, -4.5F, -0.2443F, 0.0F, 0.0F));
        armR.addChild("claw0_r_r1", ModelPartBuilder.create().uv(605, 473).cuboid(-2.0F, 0.0F, -1.5F, 4.0F, 26.0F, 3.0F, d), ModelTransform.of(0.0F, 160.0F, -11.5F, -0.2443F, 0.0F, 0.0F));
        armR.addChild("pspike2_r_r1", ModelPartBuilder.create().uv(480, 433).cuboid(-4.0F, -32.0F, -4.0F, 8.0F, 32.0F, 8.0F, d), ModelTransform.of(10.0F, -12.0F, 10.0F, 0.0F, 0.0F, 0.5236F));
        armR.addChild("pspike1_r_r1", ModelPartBuilder.create().uv(314, 326).cuboid(-4.0F, -46.0F, -4.0F, 8.0F, 46.0F, 8.0F, d), ModelTransform.of(-2.0F, -12.0F, 0.0F, 0.0F, 0.0F, 0.3142F));
        armR.addChild("pspike0_r_r1", ModelPartBuilder.create().uv(235, 433).cuboid(-4.0F, -34.0F, -4.0F, 8.0F, 34.0F, 8.0F, d), ModelTransform.of(-14.0F, -12.0F, -10.0F, 0.0F, 0.0F, 0.1396F));

        ModelPartData head = root.addChild(
            "head",
            ModelPartBuilder.create()
                .uv(0, 449).cuboid(-14.0F, -2.0F, -12.0F, 28.0F, 20.0F, 24.0F, d)
                .uv(794, 40).cuboid(-22.0F, -46.0F, -20.0F, 44.0F, 44.0F, 40.0F, d)
                .uv(719, 560).cuboid(-24.0F, -36.0F, -24.0F, 48.0F, 8.0F, 4.0F, d)
                .uv(839, 356).cuboid(-18.0F, 2.0F, -24.0F, 36.0F, 12.0F, 38.0F, d)
                .uv(588, 456).cuboid(-17.0F, -3.0F, -19.0F, 34.0F, 6.0F, 31.0F, d)
                .uv(926, 559).cuboid(12.0F, -2.0F, -20.0F, 4.0F, 8.0F, 3.0F, d)
                .uv(941, 559).cuboid(5.0F, -2.0F, -20.0F, 4.0F, 8.0F, 3.0F, d)
                .uv(956, 559).cuboid(-2.0F, -2.0F, -20.0F, 4.0F, 8.0F, 3.0F, d)
                .uv(971, 559).cuboid(-9.0F, -2.0F, -20.0F, 4.0F, 8.0F, 3.0F, d)
                .uv(986, 559).cuboid(-16.0F, -2.0F, -20.0F, 4.0F, 8.0F, 3.0F, d)
                .uv(459, 536).cuboid(-16.0F, -10.0F, -26.0F, 4.0F, 14.0F, 4.0F, d)
                .uv(476, 536).cuboid(12.0F, -10.0F, -26.0F, 4.0F, 14.0F, 4.0F, d)
                .uv(493, 540).cuboid(-4.0F, 14.0F, -22.0F, 8.0F, 10.0F, 8.0F, d),
            ModelTransform.pivot(0.0F, -220.0F, 0.0F)
        );
        head.addChild("crown1_r_r1", ModelPartBuilder.create().uv(944, 509).cuboid(-3.0F, -18.0F, -3.0F, 6.0F, 18.0F, 6.0F, d), ModelTransform.of(11.0F, -44.0F, 1.0F, -0.1745F, 0.0F, 0.2443F));
        head.addChild("crown1_l_r1", ModelPartBuilder.create().uv(919, 509).cuboid(-3.0F, -18.0F, -3.0F, 6.0F, 18.0F, 6.0F, d), ModelTransform.of(-11.0F, -44.0F, 1.0F, -0.1745F, 0.0F, -0.2443F));
        head.addChild("crown0_r1", ModelPartBuilder.create().uv(291, 478).cuboid(-4.0F, -22.0F, -4.0F, 8.0F, 22.0F, 8.0F, d), ModelTransform.of(0.0F, -44.0F, 2.0F, -0.1745F, 0.0F, 0.0F));
        head.addChild("horn_r3_r1", ModelPartBuilder.create().uv(196, 539).cuboid(-3.5F, -11.0F, -3.5F, 7.0F, 13.0F, 7.0F, d), ModelTransform.of(56.964F, -64.543F, -2.0F, 0.0F, 0.0F, 0.2094F));
        head.addChild("horn_r2_r1", ModelPartBuilder.create().uv(342, 512).cuboid(-4.5F, -16.0F, -4.5F, 9.0F, 18.0F, 9.0F, d), ModelTransform.of(45.65F, -53.229F, -2.0F, 0.0F, 0.0F, 0.7854F));
        head.addChild("horn_r1_r1", ModelPartBuilder.create().uv(755, 481).cuboid(-5.5F, -16.0F, -5.5F, 11.0F, 18.0F, 11.0F, d), ModelTransform.of(29.893F, -50.45F, -2.0F, 0.0F, 0.0F, 1.3963F));
        head.addChild("horn_r0_r1", ModelPartBuilder.create().uv(868, 438).cuboid(-6.5F, -18.0F, -6.5F, 13.0F, 20.0F, 13.0F, d), ModelTransform.of(14.0F, -42.0F, -2.0F, 0.0F, 0.0F, 1.0821F));
        head.addChild("horn_l3_r1", ModelPartBuilder.create().uv(167, 539).cuboid(-3.5F, -11.0F, -3.5F, 7.0F, 13.0F, 7.0F, d), ModelTransform.of(-56.964F, -64.543F, -2.0F, 0.0F, 0.0F, -0.2094F));
        head.addChild("horn_l2_r1", ModelPartBuilder.create().uv(305, 512).cuboid(-4.5F, -16.0F, -4.5F, 9.0F, 18.0F, 9.0F, d), ModelTransform.of(-45.65F, -53.229F, -2.0F, 0.0F, 0.0F, -0.7854F));
        head.addChild("horn_l1_r1", ModelPartBuilder.create().uv(710, 481).cuboid(-5.5F, -16.0F, -5.5F, 11.0F, 18.0F, 11.0F, d), ModelTransform.of(-29.893F, -50.45F, -2.0F, 0.0F, 0.0F, -1.3963F));
        head.addChild("horn_l0_r1", ModelPartBuilder.create().uv(815, 438).cuboid(-6.5F, -18.0F, -6.5F, 13.0F, 20.0F, 13.0F, d), ModelTransform.of(-14.0F, -42.0F, -2.0F, 0.0F, 0.0F, -1.0821F));

        ModelPartData halo = root.addChild(
            "halo",
            ModelPartBuilder.create().uv(98, 475).cuboid(-3.0F, -64.0F, -2.0F, 6.0F, 26.0F, 5.0F, d),
            ModelTransform.pivot(0.0F, -232.0F, 30.0F)
        );
        halo.addChild("halo6_r1", ModelPartBuilder.create().uv(144, 537).cuboid(-3.0F, -16.0F, -2.0F, 6.0F, 16.0F, 5.0F, d), ModelTransform.of(35.708F, 12.997F, 0.0F, 0.0F, 0.0F, 1.9199F));
        halo.addChild("halo5_r1", ModelPartBuilder.create().uv(823, 475).cuboid(-3.0F, -24.0F, -2.0F, 6.0F, 24.0F, 5.0F, d), ModelTransform.of(36.705F, -9.835F, 0.0F, 0.0F, 0.0F, 1.309F));
        halo.addChild("halo4_r1", ModelPartBuilder.create().uv(992, 508).cuboid(-3.0F, -18.0F, -2.0F, 6.0F, 18.0F, 5.0F, d), ModelTransform.of(24.426F, -29.11F, 0.0F, 0.0F, 0.0F, 0.6981F));
        halo.addChild("halo2_r1", ModelPartBuilder.create().uv(969, 508).cuboid(-3.0F, -18.0F, -2.0F, 6.0F, 18.0F, 5.0F, d), ModelTransform.of(-24.426F, -29.11F, 0.0F, 0.0F, 0.0F, -0.6981F));
        halo.addChild("halo1_r1", ModelPartBuilder.create().uv(800, 475).cuboid(-3.0F, -24.0F, -2.0F, 6.0F, 24.0F, 5.0F, d), ModelTransform.of(-36.705F, -9.835F, 0.0F, 0.0F, 0.0F, -1.309F));
        halo.addChild("halo0_r1", ModelPartBuilder.create().uv(121, 537).cuboid(-3.0F, -16.0F, -2.0F, 6.0F, 16.0F, 5.0F, d), ModelTransform.of(-35.708F, 12.997F, 0.0F, 0.0F, 0.0F, -1.9199F));

        ModelPartData cape = root.addChild(
            "cape",
            ModelPartBuilder.create().uv(379, 517).cuboid(-46.0F, -4.0F, -12.0F, 92.0F, 12.0F, 14.0F, d),
            ModelTransform.pivot(0.0F, -208.0F, 36.0F)
        );
        cape.addChild(
            "cape5_r1",
            ModelPartBuilder.create()
                .uv(479, 3).cuboid(-6.5F, 0.0F, -1.5F, 13.0F, 96.0F, 3.0F, d)
                .uv(0, 3).cuboid(38.5F, 0.0F, -1.5F, 13.0F, 160.0F, 3.0F, d),
            ModelTransform.of(-37.5F, 0.0F, 1.5F, -0.2443F, 0.0F, 0.0F)
        );
        cape.addChild(
            "cape4_r1",
            ModelPartBuilder.create()
                .uv(99, 3).cuboid(-6.5F, 0.0F, -1.5F, 13.0F, 120.0F, 3.0F, d)
                .uv(66, 3).cuboid(38.5F, 0.0F, -1.5F, 13.0F, 130.0F, 3.0F, d),
            ModelTransform.of(-22.5F, 0.0F, 1.5F, -0.192F, 0.0F, 0.0F)
        );
        cape.addChild(
            "cape3_r1",
            ModelPartBuilder.create()
                .uv(33, 3).cuboid(-6.5F, 0.0F, -1.5F, 13.0F, 150.0F, 3.0F, d)
                .uv(446, 3).cuboid(38.5F, 0.0F, -1.5F, 13.0F, 100.0F, 3.0F, d),
            ModelTransform.of(-7.5F, 0.0F, 1.5F, -0.1396F, 0.0F, 0.0F)
        );

        return TexturedModelData.of(modelData, 1024, 1024);
    }

    @Override
    public void setAngles(LivingEntityRenderState state) {
        super.setAngles(state);
    }
}
