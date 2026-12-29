package io.animescares.hollowknight;

import io.animescares.hollowknight.datagen.ModBlockLootTableProvider;
import io.animescares.hollowknight.datagen.ModBlocksTagsProvider;
import io.animescares.hollowknight.datagen.ModModelProvider;
import io.animescares.hollowknight.datagen.ModRecipieProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class HollowKnightDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        var pack = fabricDataGenerator.createPack();

		pack.addProvider(ModModelProvider::new);
		pack.addProvider(ModBlocksTagsProvider::new);
		pack.addProvider(ModBlockLootTableProvider::new);
		pack.addProvider(ModRecipieProvider::new);

	}
}
