package net.thefluffycart.remembrance.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.block.Blocks;
import net.minecraft.registry.RegistryWrapper;
import net.thefluffycart.remembrance.block.MemoirBlocks;
import net.thefluffycart.remembrance.util.MemoirTags;

import java.util.concurrent.CompletableFuture;

public class MemoirBlockTagProvider extends FabricTagProvider.BlockTagProvider {
    public MemoirBlockTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {
        getOrCreateTagBuilder(MemoirTags.Blocks.ECHO_FIRE_BASE_BLOCKS)
                .add(Blocks.DEEPSLATE_COAL_ORE, Blocks.DEEPSLATE_COPPER_ORE, Blocks.DEEPSLATE_IRON_ORE,
                        Blocks.DEEPSLATE_GOLD_ORE, Blocks.DEEPSLATE_REDSTONE_ORE, Blocks.DEEPSLATE_LAPIS_ORE,
                        Blocks.DEEPSLATE_DIAMOND_ORE, Blocks.DEEPSLATE_EMERALD_ORE)
                .add(Blocks.BLACKSTONE, Blocks.GILDED_BLACKSTONE, Blocks.CHISELED_POLISHED_BLACKSTONE, Blocks.POLISHED_BLACKSTONE, Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS,
                        Blocks.POLISHED_BLACKSTONE_BRICKS)

                .add(Blocks.DEEPSLATE, Blocks.COBBLED_DEEPSLATE, Blocks.DEEPSLATE_BRICKS, Blocks.CRACKED_DEEPSLATE_BRICKS,
                        Blocks.BASALT, Blocks.SMOOTH_BASALT, Blocks.POLISHED_BASALT, Blocks.MYCELIUM, Blocks.SCULK, Blocks.CRYING_OBSIDIAN,
                        MemoirBlocks.BLIGHTSTONE, MemoirBlocks.BLIGHTSTONE_BRICKS, MemoirBlocks.CRACKED_BLIGHTSTONE_BRICKS);


    }
}
