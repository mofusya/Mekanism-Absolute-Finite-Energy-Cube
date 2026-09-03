package net.mofusya.mek_absolute_finite_energy_cube.blocks.block;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraftforge.network.NetworkHooks;
import net.mofusya.mek_absolute_finite_energy_cube.blocks.entity.AbsoluteFiniteEnergyCubeBlockEntity;
import org.jetbrains.annotations.Nullable;

public class AbsoluteFiniteEnergyCubeBlock extends BaseEntityBlock {
    public AbsoluteFiniteEnergyCubeBlock(Properties build) {
        super(build);
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult result) {
        if (!level.isClientSide){
            if (level.getBlockEntity(pos) instanceof AbsoluteFiniteEnergyCubeBlockEntity blockEntity){
                NetworkHooks.openScreen((ServerPlayer) player, blockEntity, pos);
                return InteractionResult.SUCCESS;
            } else {
                throw new IllegalStateException("The BlockEntity could not open. :)");
            }
        }

        return super.use(state, level, pos, player, hand, result);
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new AbsoluteFiniteEnergyCubeBlockEntity(pos, state);
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }
}
