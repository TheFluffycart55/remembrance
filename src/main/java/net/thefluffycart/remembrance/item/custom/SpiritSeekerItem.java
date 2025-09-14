package net.thefluffycart.remembrance.item.custom;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.*;
import net.minecraft.entity.passive.ChickenEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.item.Items;
import net.minecraft.potion.Potions;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import net.thefluffycart.remembrance.entity.MemoirEntities;
import net.thefluffycart.remembrance.entity.custom.HallowEntity;
import net.thefluffycart.remembrance.item.MemoirItems;

public class SpiritSeekerItem extends Item {
    public SpiritSeekerItem(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        World world = context.getWorld();
        BlockPos blockPos = context.getBlockPos();
        PlayerEntity player = context.getPlayer();
        ItemStack stack = player.getActiveItem();

        if (world.getBlockState(blockPos) == Blocks.SOUL_SAND.getDefaultState()) {
            world.setBlockState(blockPos, Blocks.SOUL_SOIL.getDefaultState());
            stack.damage(1, player, LivingEntity.getSlotForHand(player.getActiveHand()));
            Item item = stack.getItem();
                world.playSound(player, player.getX(), player.getY(), player.getZ(), SoundEvents.BLOCK_SOUL_SOIL_BREAK, SoundCategory.BLOCKS, 1.0F, 1.0F);
                spawnWisp(world, blockPos);
                if (context.getWorld() instanceof ServerWorld) {
                    int i = 1 + context.getWorld().random.nextInt(1) + context.getWorld().random.nextInt(1);
                    ExperienceOrbEntity.spawn((ServerWorld) context.getWorld(), context.getHitPos(), i);
                }
        }
        return super.useOnBlock(context);
    }

    public static void spawnWisp(World world, BlockPos pos) {
        ChickenEntity chickenEntity = EntityType.CHICKEN.create(world);
        if (chickenEntity != null) {
            chickenEntity.refreshPositionAndAngles(pos.getX() + 0.5, pos.getY() + 1, pos.getZ() + 0.5, 0.0F, 0.0F);
            world.spawnEntity(chickenEntity);
        }
    }
}
