package io.animescares.hollowknight.datagen;

import io.animescares.hollowknight.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;

import java.util.concurrent.CompletableFuture;

public class ModBlocksTagsProvider extends FabricTagsProvider.BlockTagsProvider {

    public ModBlocksTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        builder(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.FLUORITE_BLOCK_KEY)
                .add(ModBlocks.RAW_FLUORITE_BLOCK_KEY)
                .add(ModBlocks.FLUORITE_ORE_KEY)
                .add(ModBlocks.FLUORITE_DEEPSLATE_ORE_KEY)
                .add(ModBlocks.FLUORITE_END_ORE_KEY)
                .add(ModBlocks.FLUORITE_NETHER_ORE_KEY);

        builder(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.FLUORITE_DEEPSLATE_ORE_KEY);

        builder(BlockTags.NEEDS_DIAMOND_TOOL)
                .add(ModBlocks.FLUORITE_NETHER_ORE_KEY)
                .add(ModBlocks.FLUORITE_END_ORE_KEY);
    }
}
