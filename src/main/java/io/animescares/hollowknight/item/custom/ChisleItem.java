package io.animescares.hollowknight.item.custom;

import io.animescares.hollowknight.block.ModBlocks;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

public class ChisleItem extends Item {
    private  static final Map<Block, Block> CHISEL_MAP =
            Map.of(
                    Blocks.STONE, Blocks.STONE_BRICKS,
                    Blocks.END_STONE, Blocks.END_STONE_BRICKS,
                    ModBlocks.FLUORITE_BLOCK, Blocks.NETHER_BRICKS,
                    Blocks.IRON_BLOCK, Blocks.GOLD_BLOCK
            );

    public ChisleItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {

        Level level = context.getLevel();
        Block clickedBlock = level.getBlockState(context.getClickedPos()).getBlock();

        return InteractionResult.SUCCESS;
    }
}
