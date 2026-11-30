package com.example.bossmod.client.render;

import com.example.bossmod.BossModClient;
import com.example.bossmod.client.model.EsquirlaEstallanteModel;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.util.Identifier;

public class EsquirlaEstallanteModelRenderer
    extends MobEntityRenderer<HostileEntity, LivingEntityRenderState, EsquirlaEstallanteModel> {

    private static final Identifier TEXTURE =
        Identifier.of("bossmod", "textures/entity/esquirla_estallante.png");

    public EsquirlaEstallanteModelRenderer(EntityRendererFactory.Context context) {
        super(
            context,
            new EsquirlaEstallanteModel(context.getPart(BossModClient.ESQUIRLA_ESTALLANTE_LAYER)),
            0.5F
        );
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    @Override
    public Identifier getTexture(LivingEntityRenderState state) {
        return TEXTURE;
    }
}
