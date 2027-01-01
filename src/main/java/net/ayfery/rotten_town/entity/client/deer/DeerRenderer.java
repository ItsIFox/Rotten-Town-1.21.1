package net.ayfery.rotten_town.entity.client.deer;

import net.ayfery.rotten_town.RottenTown;
import net.ayfery.rotten_town.entity.client.starved.StarvedModel;
import net.ayfery.rotten_town.entity.custom.DeerEntity;
import net.ayfery.rotten_town.entity.custom.StarvedEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

public class DeerRenderer extends MobEntityRenderer<DeerEntity, DeerModel<DeerEntity>> {

    public DeerRenderer(EntityRendererFactory.Context context) {
        super(context, new DeerModel<>(context.getPart(DeerModel.DEER)), 0.6F);
    }

    @Override
    public Identifier getTexture(DeerEntity entity) {
        return Identifier.of(RottenTown.MOD_ID,"textures/entity/deer/deer.png");
    }

    @Override
    public void render(DeerEntity livingEntity, float f, float g, MatrixStack matrixStack,
                       VertexConsumerProvider vertexConsumerProvider, int i) {
        if(livingEntity.isBaby()) {
            matrixStack.scale(0.75f,0.75f,0.75f);
        } else {
            matrixStack.scale(1f, 1f, 1f);
        }

        super.render(livingEntity, f, g, matrixStack, vertexConsumerProvider, i);
    }
}
