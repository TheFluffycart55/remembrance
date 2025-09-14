package net.thefluffycart.remembrance.entity.client;

import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.ModelWithArms;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import net.thefluffycart.remembrance.entity.custom.HallowEntity;
import net.thefluffycart.remembrance.item.MemoirItems;
import org.joml.Vector3f;

public class HallowModel extends SinglePartEntityModel<HallowEntity>  implements ModelWithArms
{
    private final ModelPart hallow;
    public final ModelPart leftArm;
    public final ModelPart rightArm;
    public final ModelPart leftSleeve;
    public final ModelPart rightSleeve;
    public final ModelPart leftLeg;
    public final ModelPart rightLeg;
    public final ModelPart body;

    public HallowModel(ModelPart root) {
        this.hallow = root.getChild("hallow");

        this.leftArm = hallow.getChild("leftArm");
        this.rightArm = hallow.getChild("rightArm");
        this.leftSleeve = leftArm.getChild("leftSleeve");
        this.rightSleeve = rightArm.getChild("rightSleeve");
        this.leftLeg = hallow.getChild("leftLeg");
        this.rightLeg = hallow.getChild("rightLeg");
        this.body = hallow.getChild("body");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();
        ModelPartData hallow = modelPartData.addChild("hallow", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 24.0F, 0.0F));

        ModelPartData wick = hallow.addChild("wick", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 0.0F, 0.0F));

        wick.addChild("body_r1", ModelPartBuilder.create().uv(40, 20).cuboid(0.0F, -2.0F, -1.0F, 0.0F, 4.0F, 2.0F),
                ModelTransform.of(0.0F, -26.0F, 0.0F, 0.0F, -0.7854F, 0.0F));
        wick.addChild("body_r2", ModelPartBuilder.create().uv(40, 14).cuboid(0.0F, -2.0F, -1.0F, 0.0F, 4.0F, 2.0F),
                ModelTransform.of(0.0F, -26.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

        ModelPartData body = hallow.addChild("body", ModelPartBuilder.create()
                        .uv(0, 0).cuboid(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F)
                        .uv(33, 48).cuboid(-3.0F, 0.0F, 1.0F, 6.0F, 7.0F, 0.0F),
                ModelTransform.pivot(0.0F, -24.0F, 0.0F));
        body.addChild("body2", ModelPartBuilder.create().uv(0, 16).cuboid(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new Dilation(0.25F)),
                ModelTransform.pivot(0.0F, 0.0F, 0.0F));

        ModelPartData leftArm = hallow.addChild("leftArm", ModelPartBuilder.create()
                        .uv(40, 0).cuboid(-1.0F, -2.0F, -1.0F, 2.0F, 12.0F, 2.0F),
                ModelTransform.pivot(5.0F, -22.0F, 0.0F));
        leftArm.addChild("leftSleeve", ModelPartBuilder.create()
                        .uv(16, 32).cuboid(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new Dilation(0.25F)),
                ModelTransform.pivot(0.0F, 0.0F, 0.0F));

        ModelPartData rightArm = hallow.addChild("rightArm", ModelPartBuilder.create()
                        .uv(24, 0).cuboid(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F),
                ModelTransform.pivot(-5.0F, -22.0F, 0.0F));
        rightArm.addChild("rightSleeve", ModelPartBuilder.create()
                        .uv(0, 32).cuboid(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new Dilation(0.25F)),
                ModelTransform.pivot(0.0F, 0.0F, 0.0F));

        ModelPartData leftLeg = hallow.addChild("leftLeg", ModelPartBuilder.create()
                        .uv(32, 32).cuboid(-1.0F, 0.0F, -1.1F, 2.0F, 12.0F, 2.0F),
                ModelTransform.pivot(2.0F, -12.0F, 0.1F));
        leftLeg.addChild("left_pant_leg", ModelPartBuilder.create()
                        .uv(16, 48).mirrored().cuboid(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new Dilation(0.25F)).mirrored(false),
                ModelTransform.pivot(-0.1F, 0.0F, 0.0F));

        ModelPartData rightLeg = hallow.addChild("rightLeg", ModelPartBuilder.create()
                        .uv(24, 16).cuboid(-2.1F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F),
                ModelTransform.pivot(-1.9F, -12.0F, 0.0F));
        rightLeg.addChild("rightPantLeg", ModelPartBuilder.create()
                        .uv(0, 48).cuboid(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new Dilation(0.25F)),
                ModelTransform.pivot(0.0F, 0.0F, 0.1F));

        return TexturedModelData.of(modelData, 64, 64);
    }

    @Override
    public void setAngles(HallowEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.getPart().traverse().forEach(ModelPart::resetTransform);

        this.rightArm.pitch = (float) Math.cos(limbSwing * 0.6662 + Math.PI) * 1.4F * limbSwingAmount;
        this.leftArm.pitch = (float) Math.cos(limbSwing * 0.6662) * 1.4F * limbSwingAmount;
        this.rightLeg.pitch = (float) Math.cos(limbSwing * 0.6662) * 1.4F * limbSwingAmount;
        this.leftLeg.pitch = (float) Math.cos(limbSwing * 0.6662 + Math.PI) * 1.4F * limbSwingAmount;
        ItemStack mainHandStack = entity.getMainHandStack();
        ItemStack offHandStack = entity.getOffHandStack();
        if (mainHandStack.isOf(MemoirItems.KEEPERS_LANTERN)) {
            this.rightArm.pitch = (float) (Math.PI / -2);
            this.rightArm.yaw = 0.0F;
            this.rightArm.roll = 0.0F;
        }

        if (offHandStack.isOf(MemoirItems.KEEPERS_LANTERN))
        {
            this.leftArm.pitch = (float) (Math.PI / -2);
            this.leftArm.yaw = 0.0F;
            this.leftArm.roll = 0.0F;
        }
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, int color) {
        hallow.render(matrices, vertexConsumer, light, overlay, color);
    }

    @Override
    public ModelPart getPart() {
        return hallow;
    }

    public ModelPart getLeftArm() {
        return leftArm;
    }

    public ModelPart getRightArm() {
        return rightArm;
    }

    public ModelPart getLeftSleeve() {
        return leftSleeve;
    }

    public ModelPart getRightSleeve() {
        return rightSleeve;
    }

    private ModelPart getAttackingArm(Arm arm) {
        return arm == Arm.LEFT ? this.leftArm : this.rightArm;
    }

    public void setArmAngle(Arm arm, MatrixStack matrices) {
        matrices.translate(0.0D, 1.5D, 0.0D);
        this.getAttackingArm(arm).rotate(matrices);
    }
}
