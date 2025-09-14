package net.thefluffycart.remembrance.util;

import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.structure.Structure;
import net.thefluffycart.remembrance.Remembrance;

public class MemoirTags {
    public static class Blocks {
        private static TagKey<Block> createTag(String name)
        {
            return TagKey.of(RegistryKeys.BLOCK, Identifier.of(Remembrance.MOD_ID, name));
        }
        public static final TagKey<Block> ECHO_FIRE_BASE_BLOCKS =
                createTag("echo_fire_base_blocks");
    }

    public static class Items {
        private static TagKey<Item> createTag(String name)
        {
            return TagKey.of(RegistryKeys.ITEM, Identifier.of(Remembrance.MOD_ID, name));
        }
        public static final TagKey<Item> EARTH_CHARGE_THROWABLE =
                createTag("earth_charge_throwable");

    }
}