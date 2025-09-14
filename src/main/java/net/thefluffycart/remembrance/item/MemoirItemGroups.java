package net.thefluffycart.remembrance.item;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.thefluffycart.remembrance.Remembrance;
import net.thefluffycart.remembrance.block.MemoirBlocks;

public class MemoirItemGroups {
    public static final ItemGroup REMEMBRANCE = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(Remembrance.MOD_ID, "remembrance_items"),
            FabricItemGroup.builder().displayName(Text.translatable("itemgroup.remembrance.items"))
                    .icon(()-> new ItemStack(MemoirItems.KEEPERS_LANTERN)).entries((displayContext, entries) -> {
                        entries.add(MemoirItems.KEEPERS_LANTERN);
                        entries.add(MemoirItems.SPIRIT_SEEKER);
                        entries.add(MemoirItems.HELSENITE_INGOT);
                        entries.add(MemoirItems.HELSENITE_UPGRADE_SMITHING_TEMPLATE);
                        entries.add(MemoirItems.HALLOW_SPAWN_EGG);
                    }).build());

    public static final ItemGroup BLIGHTSTONE_BLOCKS = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(Remembrance.MOD_ID, "remembrance_blightstone_blocks"),
            FabricItemGroup.builder().displayName(Text.translatable("itemgroup.remembrance.blightstone_blocks"))
                    .icon(()-> new ItemStack(MemoirBlocks.BLIGHTSTONE)).entries((displayContext, entries) -> {
                                entries.add(MemoirBlocks.BLIGHTSTONE);
                                entries.add(MemoirBlocks.BLIGHTSTONE_BRICKS);
                                entries.add(MemoirBlocks.BLIGHTSTONE_BRICK_STAIRS);
                                entries.add(MemoirBlocks.BLIGHTSTONE_BRICK_SLAB);
                                entries.add(MemoirBlocks.BLIGHTSTONE_BRICK_WALL);
                                entries.add(MemoirBlocks.CRACKED_BLIGHTSTONE_BRICKS);
                                entries.add(MemoirBlocks.CRACKED_BLIGHTSTONE_BRICK_STAIRS);
                                entries.add(MemoirBlocks.CRACKED_BLIGHTSTONE_BRICK_SLAB);
                                entries.add(MemoirBlocks.CRACKED_BLIGHTSTONE_BRICK_WALL);
                            }
                    ).build());

    public static void registerItemGroups() {
        Remembrance.LOGGER.info("Registering Item Groups for " + Remembrance.MOD_ID);
    }
}
