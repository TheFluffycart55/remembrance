package net.thefluffycart.remembrance.entity.custom;

import net.minecraft.client.render.entity.model.ModelWithArms;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Arm;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import net.thefluffycart.remembrance.Remembrance;

public class HallowEntity extends ZombieEntity implements ModelWithArms {
    public HallowEntity(EntityType<? extends HallowEntity> entityType, World world) {
        super(entityType, world);
        Remembrance.LOGGER.info("[HallowEntity] Created in world: " + world.getRegistryKey().getValue());
        Remembrance.LOGGER.info("[HallowEntity] Attack attribute instance: " + this.getAttributeInstance(EntityAttributes.GENERIC_ATTACK_DAMAGE));
    }

    public static boolean canSpawn(EntityType<HallowEntity> type, ServerWorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) {
        return canSpawnInDark(type, world, spawnReason, pos, random) && (SpawnReason.isAnySpawner(spawnReason) || world.isSkyVisible(pos));
    }

    protected boolean burnsInDaylight() {
        return false;
    }

    protected SoundEvent getAmbientSound() {
        return SoundEvents.ENTITY_HUSK_AMBIENT;
    }

    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_HUSK_HURT;
    }

    protected SoundEvent getDeathSound() {
        return SoundEvents.ENTITY_HUSK_DEATH;
    }

    protected SoundEvent getStepSound() {
        return SoundEvents.ENTITY_HUSK_STEP;
    }

    public boolean tryAttack(Entity target) {
        boolean bl = super.tryAttack(target);
        if (bl && this.getMainHandStack().isEmpty() && target instanceof LivingEntity) {
            float f = this.getWorld().getLocalDifficulty(this.getBlockPos()).getLocalDifficulty();
            ((LivingEntity)target).addStatusEffect(new StatusEffectInstance(StatusEffects.WITHER, 140 * (int)f), this);
        }

        return bl;
    }

    // java.lang.NullPointerException: Cannot invoke "net.minecraft.entity.attribute.EntityAttributeInstance.setBaseValue(double)" because the return value of "net.minecraft.entity.mob.ZombieEntity.getAttributeInstance(net.minecraft.registry.entry.RegistryEntry)" is null
    public static DefaultAttributeContainer.Builder createHallowAttributes() {
        return HostileEntity.createHostileAttributes().add(EntityAttributes.GENERIC_FOLLOW_RANGE,
                (double)35.0F).add(EntityAttributes.GENERIC_MOVEMENT_SPEED,
                (double)0.18F).add(EntityAttributes.GENERIC_ATTACK_DAMAGE,
                (double)0F).add(EntityAttributes.ZOMBIE_SPAWN_REINFORCEMENTS,
                (double)3.0F).add(EntityAttributes.GENERIC_ARMOR);
    }

    protected boolean canConvertInWater() {
        return true;
    }

    protected void convertInWater() {
        this.convertTo(EntityType.ZOMBIE);
        if (!this.isSilent()) {
            this.getWorld().syncWorldEvent((PlayerEntity)null, 1041, this.getBlockPos(), 0);
        }

    }

    protected ItemStack getSkull() {
        return ItemStack.EMPTY;
    }

    @Override
    public void setArmAngle(Arm arm, MatrixStack matrices) {

    }
}
