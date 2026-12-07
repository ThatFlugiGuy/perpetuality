package net.flugi.perpetuality.block.custom;

import net.flugi.perpetuality.Perpetuality;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;

public class VerticalConnectingBlock extends Block {

    public static final BooleanProperty UP = BooleanProperty.create("up");
    public static final BooleanProperty DOWN = BooleanProperty.create("down");


    public VerticalConnectingBlock(Properties settings) {
        super(settings);
        this.registerDefaultState(this.stateDefinition.any().setValue(UP, false).setValue(DOWN,false));
    }


    @Override
    protected void tick(BlockState state, ServerLevel world, BlockPos pos, RandomSource random) {
        /*
        if (world.getBlockState(pos.up()).isOf(this)) {
            world.setBlockState(pos, state.with(UP, true), Block.SKIP_REDRAW_AND_BLOCK_ENTITY_REPLACED_CALLBACK);
        } else {
            world.setBlockState(pos, state.with(UP, false), Block.SKIP_REDRAW_AND_BLOCK_ENTITY_REPLACED_CALLBACK);
        }

        if (world.getBlockState(pos.down()).isOf(this)) {
            world.setBlockState(pos, state.with(DOWN, true), Block.SKIP_REDRAW_AND_BLOCK_ENTITY_REPLACED_CALLBACK);
        } else {
            world.setBlockState(pos, state.with(DOWN, false), Block.SKIP_REDRAW_AND_BLOCK_ENTITY_REPLACED_CALLBACK);
        }*/

        super.tick(state, world, pos, random);
    }

    @Override
    protected BlockState updateShape(
            BlockState state,
            LevelReader world,
            ScheduledTickAccess tickView,
            BlockPos pos,
            Direction direction,
            BlockPos neighborPos,
            BlockState neighborState,
            RandomSource random
    ) {
        //Perpetuality.LOGGER.info(String.valueOf(world.getBlockState(pos.up()).isOf(this)));

        if (world.getBlockState(pos.above()).is(this)) {
            return state.setValue(UP,true);
        } else if (world.getBlockState(pos.below()).is(this)) {
            return state.setValue(DOWN,true);
        } else if (!world.getBlockState(pos.below()).is(this)) {
            return state.setValue(DOWN,false);
        } else {
            return state.setValue(UP,false);
        }

        //return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
    }





    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(UP).add(DOWN);
    }


}
