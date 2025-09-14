package net.thefluffycart.remembrance.item;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.Blocks;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;
import net.thefluffycart.remembrance.Remembrance;
import net.thefluffycart.remembrance.entity.MemoirEntities;
import net.thefluffycart.remembrance.item.custom.SpiritSeekerItem;

public class MemoirItems {
    public static final Item KEEPERS_LANTERN = registerItem("keepers_lantern", new Item(new Item.Settings().maxCount(1)));
    public static final Item SPIRIT_SEEKER = registerItem("spirit_seeker", new SpiritSeekerItem(new Item.Settings().maxCount(1).maxDamage(250)));
    public static final Item HELSENITE_INGOT = registerItem("helsenite_ingot", new Item(new Item.Settings().fireproof()));
    public static final Item HELSENITE_UPGRADE_SMITHING_TEMPLATE = registerItem("helsenite_upgrade_smithing_template", new Item(new Item.Settings().fireproof()));
    public static final Item ECHOING_WHISPER = registerItem("echoing_whisper", new Item(new Item.Settings()));
    public static final Item HALLOW_SPAWN_EGG = registerItem("hallow_spawn_egg",
            new SpawnEggItem(MemoirEntities.HALLOW, 0x3c2c45, 0x89809c, new Item.Settings()));

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(Remembrance.MOD_ID, name), item);
    }

    public static void registerModItems() {
        Remembrance.LOGGER.info("Registering Mod Items for " + Remembrance.MOD_ID);
    }
}
