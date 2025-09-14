package net.thefluffycart.remembrance.mixin;

import net.minecraft.block.*;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;
import net.thefluffycart.remembrance.block.MemoirBlocks;
import net.thefluffycart.remembrance.util.MemoirTags;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractFireBlock.class)
public class FirePlaceMixin {
    @Inject(method = "getState", at = @At("TAIL"), cancellable = true)
    private static void onGetState(BlockView world, BlockPos pos, CallbackInfoReturnable<BlockState> cir) {
        BlockPos belowPos = pos.down();
        BlockState belowState = world.getBlockState(belowPos);
        if (SoulFireBlock.isSoulBase(belowState)) {
            cir.setReturnValue(Blocks.SOUL_FIRE.getDefaultState());
            return;
        }

        if (belowState.isIn(MemoirTags.Blocks.ECHO_FIRE_BASE_BLOCKS)) {
            cir.setReturnValue(MemoirBlocks.ECHO_FIRE.getDefaultState());
            return;
        }
    }
}
