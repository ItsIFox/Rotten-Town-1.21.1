package net.ayfery.rotten_town.entity.client.deer;

import net.ayfery.rotten_town.RottenTown;
import net.ayfery.rotten_town.entity.client.starved.StarvedAnimations;
import net.ayfery.rotten_town.entity.custom.DeerEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;

public class DeerModel<T extends DeerEntity> extends SinglePartEntityModel<T>{
    public static final EntityModelLayer DEER =
            new EntityModelLayer(Identifier.of(RottenTown.MOD_ID, "deer"), "main");

    private final ModelPart Deer;
    private final ModelPart Body;
    private final ModelPart Head;

    public DeerModel(ModelPart root) {
        this.Deer = root.getChild("Deer");
        this.Body = this.Deer.getChild("Body");
        this.Head = this.Body.getChild("Head");
    }
    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();
        ModelPartData Deer = modelPartData.addChild("Deer", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 24.0F, 0.0F));

        ModelPartData Body = Deer.addChild("Body", ModelPartBuilder.create().uv(0, 16).cuboid(-3.0F, -8.0F, -8.0F, 6.0F, 8.0F, 16.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, -13.0F, 0.0F));

        ModelPartData Tail = Body.addChild("Tail", ModelPartBuilder.create().uv(29, 25).cuboid(-1.0F, -1.0F, -1.0F, 2.0F, 5.0F, 2.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, -8.0F, 8.0F));

        ModelPartData Head = Body.addChild("Head", ModelPartBuilder.create().uv(45, 32).cuboid(-2.0F, -8.0F, -1.0F, 4.0F, 10.0F, 5.0F, new Dilation(0.0F))
                .uv(10, 0).cuboid(-2.0F, -12.0F, -6.0F, 4.0F, 4.0F, 10.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, -4.0F, -8.0F));

        ModelPartData Ear0 = Head.addChild("Ear0", ModelPartBuilder.create().uv(12, 7).cuboid(-2.0F, -1.0F, 0.0F, 2.0F, 2.0F, 1.0F, new Dilation(0.0F)), ModelTransform.pivot(-2.0F, -11.0F, 2.0F));

        ModelPartData Ear1 = Head.addChild("Ear1", ModelPartBuilder.create().uv(30, 7).cuboid(0.0F, -1.0F, 0.0F, 2.0F, 2.0F, 1.0F, new Dilation(0.0F)), ModelTransform.pivot(2.0F, -11.0F, 2.0F));

        ModelPartData Antler0 = Head.addChild("Antler0", ModelPartBuilder.create().uv(0, 40).cuboid(-9.0F, -7.0F, 0.0F, 10.0F, 8.0F, 0.0F, new Dilation(0.0F)), ModelTransform.of(-2.0F, -12.0F, 2.0F, 0.0F, 0.3927F, 0.0F));

        ModelPartData Antler1 = Head.addChild("Antler1", ModelPartBuilder.create().uv(20, 40).cuboid(-1.0F, -7.0F, 0.0F, 10.0F, 8.0F, 0.0F, new Dilation(0.0F)), ModelTransform.of(2.0F, -12.0F, 2.0F, 0.0F, -0.3927F, 0.0F));

        ModelPartData Leg0 = Deer.addChild("Leg0", ModelPartBuilder.create().uv(38, 16).cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 13.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(-2.1F, -13.0F, 7.0F));

        ModelPartData Leg1 = Deer.addChild("Leg1", ModelPartBuilder.create().uv(38, 0).cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 13.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(2.1F, -13.0F, 7.0F));

        ModelPartData Leg2 = Deer.addChild("Leg2", ModelPartBuilder.create().uv(0, 16).cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 13.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(-2.1F, -13.0F, -6.0F));

        ModelPartData Leg3 = Deer.addChild("Leg3", ModelPartBuilder.create().uv(0, 0).cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 13.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(2.1F, -13.0F, -6.0F));
        return TexturedModelData.of(modelData, 64, 48);
    }
    @Override
    public void setAngles(DeerEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.getPart().traverse().forEach(ModelPart::resetTransform);
        this.setHeadAngles(netHeadYaw, headPitch);

        this.animateMovement(DeerAnimations.DEER_WALK, limbSwing, limbSwingAmount,2f,2.5f);
        this.updateAnimation(entity.idleAnimationState, DeerAnimations.DEER_IDLE, ageInTicks, 1F);

    }

    private void setHeadAngles(float headYaw, float headPitch) {
        headYaw = MathHelper.clamp(headYaw, -15F, 15F);
        headPitch = MathHelper.clamp(headPitch, -5F, 22.5F);

        this.Head.yaw = headYaw * 0.017453292F;
        this.Head.pitch = headPitch * 0.017453292F;
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, int color) {
        Deer.render(matrices, vertexConsumer, light, overlay, color);
    }

    @Override
    public ModelPart getPart() {
        return Deer;
    }
}