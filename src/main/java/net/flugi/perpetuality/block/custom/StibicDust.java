package net.flugi.perpetuality.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class StibicDust extends VeiledBlock{

    public static final IntegerProperty AMOUNT = IntegerProperty.create("amount",1,4);
    public StibicDust(Properties settings) {
        super(settings
                  .isSuffocating(Blocks::never)
                  .isViewBlocking((state, level, pos, var4) -> true)
                  .noOcclusion()

                , true);
        this.registerDefaultState(this.stateDefinition.any().setValue(AMOUNT, 1));
    }

    @Override
    protected void entityInside(BlockState state, Level world, BlockPos pos, Entity entity, InsideBlockEffectApplier handler, boolean bl) {

        super.entityInside(state, world, pos, entity, handler, bl);
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        if (state.getValue(AMOUNT) == 4 && solid.get()) {
            return Shapes.block();
        }
        return Shapes.empty();
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(AMOUNT);
    }



}
