package net.thefluffycart.remembrance.mixin;

import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.thefluffycart.remembrance.item.MemoirItems;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntityModel.class)
public abstract class PlayerRendererLanternMixin<T extends LivingEntity> extends BipedEntityModel<T> {

    @Shadow @Final public ModelPart rightSleeve;

    @Shadow @Final public ModelPart leftSleeve;

    public PlayerRendererLanternMixin(ModelPart root) {
        super(root);
    }

    @Inject(method = "setAngles", at = @At("TAIL"))
    private void onSetAngles(T entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch, CallbackInfo ci) {
        if (!(entity instanceof PlayerEntity player)) return;

        ItemStack mainHandStack = player.getMainHandStack();
        ItemStack offHandStack = player.getOffHandStack();
        if (mainHandStack.isOf(MemoirItems.KEEPERS_LANTERN)) {
            this.rightArm.pitch = (float) (Math.PI / -2);
            this.rightSleeve.pitch = (float) (Math.PI / -2);
            this.rightArm.yaw = 0.0F;
            this.rightSleeve.yaw = 0.0F;
            this.rightArm.roll = 0.0F;
            this.rightSleeve.roll = 0.0F;
        }

        if (offHandStack.isOf(MemoirItems.KEEPERS_LANTERN))
        {
            this.leftArm.pitch = (float) (Math.PI / -2);
            this.leftSleeve.pitch = (float) (Math.PI / -2);
            this.leftArm.yaw = 0.0F;
            this.leftSleeve.yaw = 0.0F;
            this.leftArm.roll = 0.0F;
            this.leftSleeve.roll = 0.0F;
        }
    }
}
