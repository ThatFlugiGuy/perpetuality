package net.flugi.perpetuality.block.custom;

import net.flugi.perpetuality.Perpetuality;
import net.flugi.perpetuality.block.ModBlocks;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.SugarCaneBlock;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.tick.ScheduledTickView;

public class BlackLight extends VerticalConnectingBlock {

    public static final IntProperty AGE = IntProperty.of("age",0,5);
    public static final BooleanProperty POWERED = BooleanProperty.of("powered");
    private static final int RANGE = 3 ;


    public BlackLight(Settings settings) {
        super(settings);
        this.setDefaultState(this.stateManager.getDefaultState()
                .with(AGE, 0).with(UP, false).with(DOWN,false).with(POWERED,false));
    }

    @Override
    protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        if (state.get(POWERED)) {
            int rx = random.nextBetween(-RANGE, RANGE);
            int ry = random.nextBetween(-RANGE, RANGE);
            int rz = random.nextBetween(-RANGE, RANGE);

            BlockPos targetpos = pos.add(new Vec3i(rx, ry, rz));
            BlockState target = world.getBlockState(targetpos);

            int j = state.get(AGE);
            if (j == 5 ) {
                if (world.isAir(targetpos)) {
                    world.setBlockState(pos.add(new Vec3i(rx, ry, rz)), ModBlocks.STIBIC_DUST.getDefaultState());

                } else if (target.isOf(ModBlocks.STIBIC_DUST)) {
                    if (target.get(StibicDust.AMOUNT) < 4) {
                        world.setBlockState(pos.add(new Vec3i(rx, ry, rz)), target.with(StibicDust.AMOUNT, target.get(StibicDust.AMOUNT) + 1));
                    }
                }
                world.setBlockState(pos, state.with(AGE, 0), Block.SKIP_REDRAW_AND_BLOCK_ENTITY_REPLACED_CALLBACK);
            } else {
                world.setBlockState(pos, state.with(AGE, j + 1), Block.SKIP_REDRAW_AND_BLOCK_ENTITY_REPLACED_CALLBACK);

            }
        }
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

        boolean shouldPower = world.getBlockState(pos.down()).emitsRedstonePower();
        //Perpetuality.LOGGER.info(String.valueOf(shouldPower));
        boolean isDown = world.getBlockState(pos.down()).isOf(this);
        boolean isUp = world.getBlockState(pos.up()).isOf(this);

        if (isDown) {
            shouldPower = world.getBlockState(pos.down()).get(POWERED) || shouldPower;
        }

        //if (state.get(DOWN) != isDown && state.get(UP) != isUp && state.get(POWERED) != shouldPower) {
            return state.with(DOWN,isDown).with(UP,isUp).with(POWERED,shouldPower);
        //}
        //return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
    }

    @Override
    protected int getComparatorOutput(BlockState state, World world, BlockPos pos, Direction direction) {
        if (state.get(POWERED)) {
            return 15;
        }
        return 0;
    }
    @Override
    protected boolean hasComparatorOutput(BlockState state) {
        return true;
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(AGE).add(UP).add(DOWN).add(POWERED);
    }



}
