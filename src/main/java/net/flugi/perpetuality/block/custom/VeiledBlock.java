package net.flugi.perpetuality.block.custom;


import net.minecraft.world.level.block.Block.*;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.TransparentBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import java.util.function.Function;
import java.util.function.Supplier;

public class VeiledBlock extends TransparentBlock {

    public static Function<Properties, Block> of(boolean hidden) {
        return settings -> new VeiledBlock(settings, hidden);
    }

    private boolean hidden;

    // HEY yo no peeking get away from here booo you, this is for v1 of the mod :P

    //:: CONTRADICTORY :://

    public VeiledBlock(Properties settings, boolean hidden) {
        super(settings
                .isSuffocating(VeiledBlock.SUFFOCATION_PREDICATE)
                .isViewBlocking(VeiledBlock.VIEWBLOCK_PREDICATE)
                .noOcclusion()
        );
        this.hidden = hidden;
    }

    public static Supplier<Boolean> solid = () -> false;

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        if ((!solid.get() ^ hidden)) {
            return Shapes.block();
        }
        return Shapes.empty();
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        if (!solid.get() ^ hidden) {
            return Shapes.block();
        }
        return Shapes.empty();
    }

    /*@Override
    protected boolean canReplace(BlockState state, ItemPlacementContext context) {
        return (context.getPlayer().hasAttached(ModEntities.CONTRADICTORY) ^ hidden);
    }*/

    /*
    @Override
    protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
        if ((!solid.get() ^ hidden) || !world.isClient() ) { return super.canPlaceAt(state, world, pos); }
        return false;
    }
    */

    public static Function<BlockState, RenderShape> cb = null;

    public static final BlockBehaviour.StatePredicate SUFFOCATION_PREDICATE = (state, world, pos) -> solid.get();
    public static final BlockBehaviour.StateArgumentPredicate<AABB> VIEWBLOCK_PREDICATE = (state, level, pos, var4) -> solid.get();
    @Override
    protected RenderShape getRenderShape(BlockState state) {
        cb = STATE -> solid.get() ^ hidden ? RenderShape.INVISIBLE : RenderShape.MODEL;
        return cb.apply(state);
    }





}

