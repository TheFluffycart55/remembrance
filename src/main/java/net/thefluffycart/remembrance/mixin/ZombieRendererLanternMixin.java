package net.thefluffycart.remembrance.mixin;

import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.model.AbstractZombieModel;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.item.ItemStack;
import net.thefluffycart.remembrance.item.MemoirItems;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractZombieModel.class)
public abstract class ZombieRendererLanternMixin<T extends HostileEntity> {

    @Inject(method = "setAngles", at = @At("TAIL"))
    private void onSetAngles(T entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch, CallbackInfo ci) {
        ItemStack mainHandStack = entity.getMainHandStack();
        ItemStack offHandStack = entity.getOffHandStack();

        ZombieArmAccessorMixin accessor = (ZombieArmAccessorMixin) this;

        if (mainHandStack.isOf(MemoirItems.KEEPERS_LANTERN)) {
            accessor.getRightArm().pitch = (float) (Math.PI / -2);
            accessor.getRightArm().yaw = 0.0F;
            accessor.getRightArm().roll = 0.0F;
        }

        if (offHandStack.isOf(MemoirItems.KEEPERS_LANTERN)) {
            accessor.getLeftArm().pitch = (float) (Math.PI / -2);
            accessor.getLeftArm().yaw = 0.0F;
            accessor.getLeftArm().roll = 0.0F;
        }
    }
}