package net.ayfery.rotten_town.entity.client.starved;

import net.ayfery.rotten_town.RottenTown;
import net.ayfery.rotten_town.entity.custom.StarvedEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

public class StarvedRenderer extends MobEntityRenderer<StarvedEntity, StarvedModel<StarvedEntity>> {

    public StarvedRenderer(EntityRendererFactory.Context context) {
        super(context, new StarvedModel<>(context.getPart(StarvedModel.STARVED)), 0.5F);
    }

    @Override
    public Identifier getTexture(StarvedEntity entity) {
        return Identifier.of(RottenTown.MOD_ID,"textures/entity/rotten/starved.png");
    }

    @Override
    public void render(StarvedEntity livingEntity, float f, float g, MatrixStack matrixStack,
                       VertexConsumerProvider vertexConsumerProvider, int i) {
        super.render(livingEntity, f, g, matrixStack, vertexConsumerProvider, i);
    }
}
