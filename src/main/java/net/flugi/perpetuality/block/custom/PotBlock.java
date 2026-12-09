package net.flugi.perpetuality.block.custom;

import com.mojang.serialization.MapCodec;
import net.flugi.perpetuality.block.entity.ModBlockEntities;
import net.flugi.perpetuality.block.entity.custom.PotBlockEntity;

import net.flugi.perpetuality.item.ModItems;
import net.minecraft.world.level.block.Block.*;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.Item.*;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.Nullable;

public class PotBlock extends BaseEntityBlock {

    public static final EnumProperty<Direction> FACING = HorizontalDirectionalBlock.FACING;
    public static final IntegerProperty LEVEL = IntegerProperty.create("level",0,6);
    public static final BooleanProperty WATER = BooleanProperty.create("water");

    private static final VoxelShape SHAPE = Shapes.or(
            Block.column(16,0,4),
            Block.column(12,4,11)
    );


    public PotBlock(Properties settings) {
        super(settings);

        registerDefaultState(defaultBlockState().setValue(FACING, Direction.NORTH));
        registerDefaultState(defaultBlockState().setValue(LEVEL, 0));
        registerDefaultState(defaultBlockState().setValue(WATER, false));
    }
    /*
    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return simpleCodec(PotBlock::new);
    }*/

    @Nullable
    @Override
    public  BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new PotBlockEntity(pos, state);
    }


    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level world, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        if (world.getBlockEntity(pos) instanceof PotBlockEntity potBlockEntity) {

            boolean IS_FULL = state.getValue(WATER);

            if (world.isClientSide()) {
                // this is just cuz i want the sound to play and im a stupid chud so uhh idk yea
                if (!IS_FULL && state.getValue(LEVEL) == 0 && stack.getItem() == Items.WATER_BUCKET) {
                    world.playSound(player, pos, SoundEvents.BUCKET_EMPTY, SoundSource.BLOCKS, 1.0F, 1.0F);
                }
            }else{

            //filling with water
            if (!IS_FULL && potBlockEntity.getIngredientCount() ==0 && stack.getItem() == Items.WATER_BUCKET){
                stack.consume(1, player);
                if (!player.hasInfiniteMaterials()){player.handleExtraItemsCreatedOnUse(new ItemStack(Items.BUCKET));}
                world.setBlockAndUpdate(pos, state.setValue(WATER, true));
                world.playSound(player, pos, SoundEvents.BUCKET_EMPTY, SoundSource.BLOCKS, 1.0F, 1.0F);
                return InteractionResult.SUCCESS_SERVER;
            }

            // setup/first stew

            if (IS_FULL && potBlockEntity.addIngredient(player, stack)) {
                //player.sendMessage(Text.literal(String.valueOf(potBlockEntity.getStewIngredients())), true);
                return InteractionResult.SUCCESS_SERVER;
            }


            // non setup normal perpetual stew shit
            if (potBlockEntity.getIngredientCount() >0 && !IS_FULL ) {
                if ((potBlockEntity.addIngredient(player, stack) || potBlockEntity.collectStew( player, stack, (ServerLevel) world))) {
                    world.setBlockAndUpdate(pos, state.setValue(LEVEL, potBlockEntity.getIngredientCount()));
                    return InteractionResult.SUCCESS_SERVER;
                }
            }
        }}
        return InteractionResult.CONSUME;
    }


    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }



    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        return this.defaultBlockState().setValue(FACING, ctx.getHorizontalDirection().getOpposite());
    }
    @Override
    protected BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
    }
    @Override
    protected BlockState mirror(BlockState state, Mirror mirror) {
        return state.rotate(mirror.getRotation(state.getValue(FACING)));
    }
    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING).add(LEVEL).add(WATER);
    }


    public static int getLuminance(BlockState currentBlockState) {
        return 10 ;
    }


    @Override
    protected boolean hasAnalogOutputSignal(BlockState state) {
        return true;
    }
    @Override
    protected int getAnalogOutputSignal(BlockState state, Level world, BlockPos pos, Direction direction) {
        if ((world.getBlockEntity(pos) instanceof PotBlockEntity potBlockEntity)) {
            return Math.round((float) potBlockEntity.getIngredientCount()/6*15);
        }
        return 0;
    }


    @Override
    public void animateTick(BlockState state, Level world, BlockPos pos, RandomSource random) {
        if (random.nextInt(20) == 0) {
            world.playLocalSound(
                    pos.getX() + 0.5,
                    pos.getY() + 0.5,
                    pos.getZ() + 0.5,
                    SoundEvents.CAMPFIRE_CRACKLE,
                    SoundSource.BLOCKS,
                    0.25F + random.nextFloat()/3,
                    random.nextFloat() * 0.7F + 0.6F,
                    false
            );
        }

    }

    @Override
    protected boolean isPathfindable(BlockState state, PathComputationType type) {
        return false;
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level world, BlockState state, BlockEntityType<T> type) {
        return createTickerHelper(type, ModBlockEntities.POT_BLOCK_ENTITY, PotBlockEntity::tick);
    }

    @Override
    protected ItemStack getCloneItemStack(LevelReader world, BlockPos pos, BlockState state, boolean includeData) {
        return new ItemStack(ModItems.CROCKPOT);
    }
}

