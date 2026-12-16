package io.github.chakyl.fertileflowerbeds.block;

import com.mojang.serialization.MapCodec;
import io.github.chakyl.fertileflowerbeds.data.FlowerMutation;
import io.github.chakyl.fertileflowerbeds.data.FlowerMutations;
import io.github.chakyl.fertileflowerbeds.registry.DataMapRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.TallFlowerBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.util.TriState;

public class FlowerBedBlock extends Block {
    public FlowerBedBlock(Properties properties) {
        super(properties);
    }

    protected boolean isRandomlyTicking(BlockState state) {
        return true;
    }


    protected void randomTick(BlockState pState, ServerLevel pLevel, BlockPos pPos, RandomSource pRandom) {
        if (pLevel.isAreaLoaded(pPos, 1)) {
            if (pLevel.isClientSide()) return;
            BlockState originalFlower = pLevel.getBlockState(pPos.above());
            if (originalFlower.isAir()) return;
            Float spreadChance = originalFlower.getBlockHolder().getData(DataMapRegistry.SPREADING_FLOWERS);
            if (spreadChance == null || spreadChance < pRandom.nextFloat()) return;
            for (Direction direction : Direction.Plane.HORIZONTAL) {
                BlockPos neighborPos = pPos.relative(direction);
                BlockState neighborState = pLevel.getBlockState(neighborPos);

                if (!neighborState.is(pState.getBlock())) continue;

                BlockPos abovePos = neighborPos.above();
                BlockState aboveState = pLevel.getBlockState(abovePos);

                if (aboveState.isAir()) {
                    BlockState newState = getNewFlower(pLevel, pState, originalFlower, neighborPos);
                    if (newState.getBlock() instanceof DoublePlantBlock) {
                        if (pLevel.getBlockState(abovePos.above()).isAir()) {
                            DoublePlantBlock.placeAt(pLevel, newState, abovePos, Block.UPDATE_ALL);
                            break;
                        } else {
                            newState = originalFlower;
                        }
                    }
                    pLevel.setBlock(abovePos, newState, Block.UPDATE_ALL);
                    break;
                }
            }
        }
    }
    private BlockState getNewFlower(Level pLevel, BlockState pState, BlockState originalFlower, BlockPos neighborPos) {
        FlowerMutations mutations = originalFlower.getBlockHolder().getData(DataMapRegistry.FLOWER_MUTATIONS);
        if (mutations != null && !mutations.isEmpty()) {
            for (Direction targetDirection : Direction.Plane.HORIZONTAL) {
                BlockPos targetPos = neighborPos.relative(targetDirection);
                BlockState targetNeighborState = pLevel.getBlockState(targetPos);
                if (!targetNeighborState.is(pState.getBlock())) continue;
                BlockPos aboveTargetPos = targetPos.above();
                BlockState aboveTargetState = pLevel.getBlockState(aboveTargetPos);
                for (FlowerMutation mutation : mutations) {
                    if (aboveTargetState.is(mutation.getRequiredFlower()) && pLevel.getRandom().nextFloat() < mutation.getChance()) {
                        return mutation.getMutationFlower().defaultBlockState();
                    }
                }
            }
        }
        return originalFlower;
    }

    @Override
    public TriState canSustainPlant(BlockState state, BlockGetter level, BlockPos soilPosition, Direction facing, BlockState plant) {
        return TriState.TRUE;
    }

    @Override
    public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return true;
    }

    @Override
    public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return 20;
    }

    @Override
    public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return 5;
    }


    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return null;
    }

}