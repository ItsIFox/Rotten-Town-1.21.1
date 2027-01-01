package net.ayfery.rotten_town.entity.client.starved;

import net.ayfery.rotten_town.RottenTown;
import net.ayfery.rotten_town.entity.custom.StarvedEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;

public class StarvedModel<T extends StarvedEntity> extends SinglePartEntityModel<T> {
    public static final EntityModelLayer STARVED =
            new EntityModelLayer(Identifier.of(RottenTown.MOD_ID, "starved"), "main");

    private final ModelPart Starved;
    private final ModelPart Head;
    private final ModelPart Body;
    private final ModelPart Right_Arm;
    private final ModelPart Left_Arm;
    private final ModelPart Right_Leg;
    private final ModelPart Left_Leg;
    public StarvedModel(ModelPart root) {
        this.Starved = root.getChild("Starved");
        this.Head = this.Starved.getChild("Head");
        this.Body = this.Starved.getChild("Body");
        this.Right_Arm = this.Starved.getChild("Right_Arm");
        this.Left_Arm = this.Starved.getChild("Left_Arm");
        this.Right_Leg = this.Starved.getChild("Right_Leg");
        this.Left_Leg = this.Starved.getChild("Left_Leg");
    }
    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();
        ModelPartData Starved = modelPartData.addChild("Starved", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 12.0F, 0.0F));

        ModelPartData Head = Starved.addChild("Head", ModelPartBuilder.create().uv(0, 0).cuboid(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new Dilation(0.0F))
                .uv(32, 0).cuboid(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new Dilation(0.5F)), ModelTransform.pivot(0.0F, -12.0F, 0.0F));

        ModelPartData Body = Starved.addChild("Body", ModelPartBuilder.create().uv(16, 16).cuboid(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new Dilation(0.0F))
                .uv(16, 32).cuboid(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new Dilation(0.25F)), ModelTransform.pivot(0.0F, -12.0F, 0.0F));

        ModelPartData Right_Arm = Starved.addChild("Right_Arm", ModelPartBuilder.create().uv(40, 16).cuboid(-2.0F, -2.0F, -2.0F, 3.0F, 14.0F, 4.0F, new Dilation(0.0F))
                .uv(40, 34).cuboid(-2.0F, -2.0F, -2.0F, 3.0F, 14.0F, 4.0F, new Dilation(0.25F)), ModelTransform.pivot(-5.0F, -10.0F, 0.0F));

        ModelPartData Left_Arm = Starved.addChild("Left_Arm", ModelPartBuilder.create().uv(40, 16).mirrored().cuboid(-1.0F, -2.0F, -2.0F, 3.0F, 14.0F, 4.0F, new Dilation(0.0F)).mirrored(false)
                .uv(40, 34).mirrored().cuboid(-1.0F, -2.0F, -2.0F, 3.0F, 14.0F, 4.0F, new Dilation(0.25F)).mirrored(false), ModelTransform.pivot(5.0F, -10.0F, 0.0F));

        ModelPartData Right_Leg = Starved.addChild("Right_Leg", ModelPartBuilder.create().uv(0, 16).cuboid(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new Dilation(0.0F))
                .uv(0, 32).cuboid(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new Dilation(0.25F)), ModelTransform.pivot(-1.9F, 0.0F, 0.0F));

        ModelPartData Left_Leg = Starved.addChild("Left_Leg", ModelPartBuilder.create().uv(0, 16).mirrored().cuboid(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new Dilation(0.0F)).mirrored(false)
                .uv(0, 32).mirrored().cuboid(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new Dilation(0.25F)).mirrored(false), ModelTransform.pivot(1.9F, 0.0F, 0.0F));
        return TexturedModelData.of(modelData, 64, 64);
    }
    @Override
    public void setAngles(StarvedEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.getPart().traverse().forEach(ModelPart::resetTransform);
        this.setHeadAngles(netHeadYaw, headPitch);

        this.animateMovement(StarvedAnimations.STARVED_WALK, limbSwing, limbSwingAmount,2f,2.5f);
        this.updateAnimation(entity.idleAnimationState, StarvedAnimations.STARVED_IDLE, ageInTicks, 1F);
        this.updateAnimation(entity.attackAnimationState, StarvedAnimations.STARVED_ATTACK, ageInTicks, 1F);
    }

    private void setHeadAngles(float headYaw, float headPitch) {
        headYaw = MathHelper.clamp(headYaw, -30F, 30F);
        headPitch = MathHelper.clamp(headPitch, -25F, 45F);

        this.Head.yaw = headYaw * 0.017453292F;
        this.Head.pitch = headPitch * 0.017453292F;
    }



    @Override
    public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, int color   ) {
        Starved.render(matrices, vertexConsumer, light, overlay, color);
    }

    @Override
    public ModelPart getPart() {
        return Starved;
    }

}