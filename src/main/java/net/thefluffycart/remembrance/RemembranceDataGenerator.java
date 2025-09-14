package net.thefluffycart.remembrance;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.thefluffycart.remembrance.datagen.MemoirBlockTagProvider;
import net.thefluffycart.remembrance.datagen.MemoirModelProvider;

public class RemembranceDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

		pack.addProvider(MemoirModelProvider::new);
		pack.addProvider(MemoirBlockTagProvider::new);

	}
}
