package net.flugi.perpetuality.item.custom;

import net.flugi.perpetuality.block.ModBlocks;
import net.flugi.perpetuality.block.custom.PotBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.state.BlockState;
import java.util.Objects;

public class CrockPotItem extends Item{

    public CrockPotItem(Item.Properties settings) { super(settings); }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        BlockPos pos = context.getClickedPos();
        Level world = context.getLevel();
        BlockState target = world.getBlockState(pos);

            if (target.getBlock() == Blocks.CAMPFIRE) {
                world.addDestroyBlockEffect(pos,target);
                world.playSound(context.getPlayer(),context.getPlayer(), SoundEvents.DECORATED_POT_PLACE, SoundSource.BLOCKS,0.75f,1f);
                if (!world.isClientSide()) {
                    Objects.requireNonNull(context.getPlayer()).getItemInHand(context.getHand()).consume(1,context.getPlayer());
                    Direction facing = target.getValue(CampfireBlock.FACING);
                    world.setBlockAndUpdate(pos, ModBlocks.CROCKPOT_BLOCK.defaultBlockState().setValue(PotBlock.FACING,facing));
                }
                return InteractionResult.SUCCESS;
            }
        return InteractionResult.FAIL;
    }



}
