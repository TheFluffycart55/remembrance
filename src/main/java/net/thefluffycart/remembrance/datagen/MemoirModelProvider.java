package net.thefluffycart.remembrance.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.data.client.Model;
import net.minecraft.data.client.Models;
import net.minecraft.util.Identifier;
import net.thefluffycart.remembrance.block.MemoirBlocks;
import net.thefluffycart.remembrance.item.MemoirItems;

import java.util.Optional;

public class MemoirModelProvider extends FabricModelProvider {
    public MemoirModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
        BlockStateModelGenerator.BlockTexturePool blightstoneBricksTexturePool = blockStateModelGenerator.registerCubeAllModelTexturePool(MemoirBlocks.BLIGHTSTONE_BRICKS);
        BlockStateModelGenerator.BlockTexturePool crackedBlightstoneBricksTexturePool = blockStateModelGenerator.registerCubeAllModelTexturePool(MemoirBlocks.CRACKED_BLIGHTSTONE_BRICKS);

        blockStateModelGenerator.registerSimpleCubeAll(MemoirBlocks.BLIGHTSTONE);
        blightstoneBricksTexturePool.stairs(MemoirBlocks.BLIGHTSTONE_BRICK_STAIRS);
        blightstoneBricksTexturePool.slab(MemoirBlocks.BLIGHTSTONE_BRICK_SLAB);
        blightstoneBricksTexturePool.wall(MemoirBlocks.BLIGHTSTONE_BRICK_WALL);
        crackedBlightstoneBricksTexturePool.stairs(MemoirBlocks.CRACKED_BLIGHTSTONE_BRICK_STAIRS);
        crackedBlightstoneBricksTexturePool.slab(MemoirBlocks.CRACKED_BLIGHTSTONE_BRICK_SLAB);
        crackedBlightstoneBricksTexturePool.wall(MemoirBlocks.CRACKED_BLIGHTSTONE_BRICK_WALL);
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(MemoirItems.HALLOW_SPAWN_EGG,
                new Model(Optional.of(Identifier.of("item/template_spawn_egg")), Optional.empty()));
        itemModelGenerator.register(MemoirItems.SPIRIT_SEEKER, Models.GENERATED);
        itemModelGenerator.register(MemoirItems.HELSENITE_INGOT, Models.GENERATED);
        itemModelGenerator.register(MemoirItems.HELSENITE_UPGRADE_SMITHING_TEMPLATE, Models.GENERATED);
        itemModelGenerator.register(MemoirItems.ECHOING_WHISPER, Models.GENERATED);
    }
}
