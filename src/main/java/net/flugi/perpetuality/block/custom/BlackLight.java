package net.flugi.perpetuality.block.custom;

import net.flugi.perpetuality.Perpetuality;
import net.flugi.perpetuality.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;

public class BlackLight extends VerticalConnectingBlock {

    public static final IntegerProperty AGE = IntegerProperty.create("age",0,5);
    public static final BooleanProperty POWERED = BooleanProperty.create("powered");
    private static final int RANGE = 3 ;


    public BlackLight(Properties settings) {
        super(settings);
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(AGE, 0).setValue(UP, false).setValue(DOWN,false).setValue(POWERED,false));
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel world, BlockPos pos, RandomSource random) {
        if (state.getValue(POWERED)) {
            int rx = random.nextIntBetweenInclusive(-RANGE, RANGE);
            int ry = random.nextIntBetweenInclusive(-RANGE, RANGE);
            int rz = random.nextIntBetweenInclusive(-RANGE, RANGE);

            BlockPos targetpos = pos.offset(new Vec3i(rx, ry, rz));
            BlockState target = world.getBlockState(targetpos);

            int j = state.getValue(AGE);
            if (j == 5 ) {
                if (world.isEmptyBlock(targetpos)) {
                    world.setBlockAndUpdate(pos.offset(new Vec3i(rx, ry, rz)), ModBlocks.STIBIC_DUST.defaultBlockState());

                } else if (target.is(ModBlocks.STIBIC_DUST)) {
                    if (target.getValue(StibicDust.AMOUNT) < 4) {
                        world.setBlockAndUpdate(pos.offset(new Vec3i(rx, ry, rz)), target.setValue(StibicDust.AMOUNT, target.getValue(StibicDust.AMOUNT) + 1));
                    }
                }
                world.setBlock(pos, state.setValue(AGE, 0), Block.UPDATE_NONE);
            } else {
                world.setBlock(pos, state.setValue(AGE, j + 1), Block.UPDATE_NONE);

            }
        }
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

        boolean shouldPower = world.getBlockState(pos.below()).isSignalSource();
        //Perpetuality.LOGGER.info(String.valueOf(shouldPower));
        boolean isDown = world.getBlockState(pos.below()).is(this);
        boolean isUp = world.getBlockState(pos.above()).is(this);

        if (isDown) {
            shouldPower = world.getBlockState(pos.below()).getValue(POWERED) || shouldPower;
        }

        //if (state.get(DOWN) != isDown && state.get(UP) != isUp && state.get(POWERED) != shouldPower) {
            return state.setValue(DOWN,isDown).setValue(UP,isUp).setValue(POWERED,shouldPower);
        //}
        //return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
    }

    @Override
    protected int getAnalogOutputSignal(BlockState state, Level world, BlockPos pos, Direction direction) {
        if (state.getValue(POWERED)) {
            return 15;
        }
        return 0;
    }
    @Override
    protected boolean hasAnalogOutputSignal(BlockState state) {
        return true;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(AGE).add(UP).add(DOWN).add(POWERED);
    }



}
