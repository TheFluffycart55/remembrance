package net.thefluffycart.remembrance.block;

import net.minecraft.block.*;
import net.minecraft.block.enums.NoteBlockInstrument;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import net.thefluffycart.remembrance.Remembrance;
import net.thefluffycart.remembrance.block.custom.EchoFireBlock;

public class MemoirBlocks {
    //FIRE = register("fire", new FireBlock(AbstractBlock.Settings.create().mapColor(MapColor.BRIGHT_RED).replaceable().noCollision().breakInstantly().luminance((state) -> 15).sounds(BlockSoundGroup.WOOL).pistonBehavior(PistonBehavior.DESTROY)));

    public static final Block ECHO_FIRE = registerBlockWithoutBlockItem("echo_fire",
            new EchoFireBlock(AbstractBlock.Settings.create().mapColor(MapColor.PALE_PURPLE).replaceable().noCollision().breakInstantly().
                    luminance((state) -> 12).sounds(BlockSoundGroup.WOOL).pistonBehavior(PistonBehavior.DESTROY)));

    public static final Block BLIGHTSTONE = registerBlock("blightstone", new Block(AbstractBlock.Settings.create().mapColor(MapColor.DULL_PINK).instrument(NoteBlockInstrument.CHIME).requiresTool().strength(2.0F, 4.0F).sounds(BlockSoundGroup.DEEPSLATE)));
    public static final Block BLIGHTSTONE_BRICKS = registerBlock("blightstone_bricks", new Block(AbstractBlock.Settings.create().mapColor(MapColor.DULL_PINK).instrument(NoteBlockInstrument.CHIME).requiresTool().strength(2.0F, 4.0F).sounds(BlockSoundGroup.DEEPSLATE)));
    public static final Block BLIGHTSTONE_BRICK_STAIRS = registerBlock("blightstone_brick_stairs", new StairsBlock(MemoirBlocks.BLIGHTSTONE_BRICKS.getDefaultState(),AbstractBlock.Settings.create().mapColor(MapColor.DULL_PINK).instrument(NoteBlockInstrument.CHIME).requiresTool().strength(2.0F, 4.0F).sounds(BlockSoundGroup.DEEPSLATE)));
    public static final Block BLIGHTSTONE_BRICK_SLAB = registerBlock("blightstone_brick_slab", new SlabBlock(AbstractBlock.Settings.create().mapColor(MapColor.DULL_PINK).instrument(NoteBlockInstrument.CHIME).requiresTool().strength(2.0F, 4.0F).sounds(BlockSoundGroup.DEEPSLATE)));
    public static final Block BLIGHTSTONE_BRICK_WALL = registerBlock("blightstone_brick_wall", new WallBlock(AbstractBlock.Settings.create().mapColor(MapColor.DULL_PINK).instrument(NoteBlockInstrument.CHIME).requiresTool().strength(2.0F, 4.0F).sounds(BlockSoundGroup.DEEPSLATE)));
    public static final Block CRACKED_BLIGHTSTONE_BRICKS = registerBlock("cracked_blightstone_bricks", new Block(AbstractBlock.Settings.create().mapColor(MapColor.DULL_PINK).instrument(NoteBlockInstrument.CHIME).requiresTool().strength(2.0F, 4.0F).sounds(BlockSoundGroup.DEEPSLATE)));
    public static final Block CRACKED_BLIGHTSTONE_BRICK_STAIRS = registerBlock("cracked_blightstone_brick_stairs", new StairsBlock(MemoirBlocks.CRACKED_BLIGHTSTONE_BRICKS.getDefaultState(),AbstractBlock.Settings.create().mapColor(MapColor.DULL_PINK).instrument(NoteBlockInstrument.CHIME).requiresTool().strength(2.0F, 4.0F).sounds(BlockSoundGroup.DEEPSLATE)));
    public static final Block CRACKED_BLIGHTSTONE_BRICK_SLAB = registerBlock("cracked_blightstone_brick_slab", new SlabBlock(AbstractBlock.Settings.create().mapColor(MapColor.DULL_PINK).instrument(NoteBlockInstrument.CHIME).requiresTool().strength(2.0F, 4.0F).sounds(BlockSoundGroup.DEEPSLATE)));
    public static final Block CRACKED_BLIGHTSTONE_BRICK_WALL = registerBlock("cracked_blightstone_brick_wall", new WallBlock(AbstractBlock.Settings.create().mapColor(MapColor.DULL_PINK).instrument(NoteBlockInstrument.CHIME).requiresTool().strength(2.0F, 4.0F).sounds(BlockSoundGroup.DEEPSLATE)));

    private static Block registerBlockWithoutBlockItem(String name, Block block) {
        return Registry.register(Registries.BLOCK, Identifier.of(Remembrance.MOD_ID, name), block);
    }

    public static Block registerBlock(String name, Block block) {
        registerBlockItem(name, block);
        return Registry.register(Registries.BLOCK, Identifier.of(Remembrance.MOD_ID, name), block);
    }

    private static Item registerBlockItem(String name, Block block) {
        return Registry.register(Registries.ITEM, Identifier.of(Remembrance.MOD_ID, name),
                new BlockItem(block, new Item.Settings()));
    }
    public static void registerModBlocks() {
        Remembrance.LOGGER.info("Registering ModBlocks for " + Remembrance.MOD_ID);
    }
}
