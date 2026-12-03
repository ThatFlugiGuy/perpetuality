package net.flugi.perpetuality.block.custom;

import net.flugi.perpetuality.Perpetuality;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.WorldView;
import net.minecraft.world.tick.ScheduledTickView;

public class VerticalConnectingBlock extends Block {

    public static final BooleanProperty UP = BooleanProperty.of("up");
    public static final BooleanProperty DOWN = BooleanProperty.of("down");


    public VerticalConnectingBlock(Settings settings) {
        super(settings);
        this.setDefaultState(this.stateManager.getDefaultState().with(UP, false).with(DOWN,false));
    }


    @Override
    protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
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

        super.scheduledTick(state, world, pos, random);
    }

    @Override
    protected BlockState getStateForNeighborUpdate(
            BlockState state,
            WorldView world,
            ScheduledTickView tickView,
            BlockPos pos,
            Direction direction,
            BlockPos neighborPos,
            BlockState neighborState,
            Random random
    ) {
        //Perpetuality.LOGGER.info(String.valueOf(world.getBlockState(pos.up()).isOf(this)));

        if (world.getBlockState(pos.up()).isOf(this)) {
            return state.with(UP,true);
        } else if (world.getBlockState(pos.down()).isOf(this)) {
            return state.with(DOWN,true);
        } else if (!world.getBlockState(pos.down()).isOf(this)) {
            return state.with(DOWN,false);
        } else {
            return state.with(UP,false);
        }

        //return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
    }





    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(UP).add(DOWN);
    }


}
