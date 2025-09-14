package net.thefluffycart.remembrance;

import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.thefluffycart.remembrance.block.MemoirBlocks;
import net.thefluffycart.remembrance.entity.MemoirEntities;
import net.thefluffycart.remembrance.entity.custom.HallowEntity;
import net.thefluffycart.remembrance.item.MemoirItemGroups;
import net.thefluffycart.remembrance.item.MemoirItems;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Remembrance implements ModInitializer {
	public static final String MOD_ID = "remembrance";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		MemoirItems.registerModItems();
		MemoirBlocks.registerModBlocks();
		MemoirItemGroups.registerItemGroups();
		MemoirEntities.registerModEntities();

		FabricDefaultAttributeRegistry.register(MemoirEntities.HALLOW, HallowEntity.createHallowAttributes());

		LOGGER.info("Hello Fabric world!");
	}
}