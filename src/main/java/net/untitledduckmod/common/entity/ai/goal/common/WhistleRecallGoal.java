package net.untitledduckmod.common.entity.ai.goal.common;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.untitledduckmod.common.entity.WaterfowlEntity;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;

public class WhistleRecallGoal extends Goal {
    private final WaterfowlEntity waterfowl;
    private final double speedModifier;
    private int repathCooldown;

    public WhistleRecallGoal(WaterfowlEntity waterfowl, double speedModifier) {
        this.waterfowl = waterfowl;
        this.speedModifier = speedModifier;
        this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        return waterfowl.isWhistleRecalling() && waterfowl.getTarget() == null && !waterfowl.isOrderedToSit();
    }

    @Override
    public boolean canContinueToUse() {
        return waterfowl.isWhistleRecalling() && waterfowl.getTarget() == null && !waterfowl.isOrderedToSit();
    }

    @Override
    public void start() {
        this.repathCooldown = 10;
        updateRecallPath();
    }

    @Override
    public void stop() {
        waterfowl.getNavigation().stop();
        waterfowl.stopWhistleRecall();
    }

    @Override
    public void tick() {
        LivingEntity owner = waterfowl.getOwner();
        if (owner != null) {
            waterfowl.getLookControl().setLookAt(owner, 10.0F, waterfowl.getMaxHeadXRot());
        }

        if (!waterfowl.isInWater() && (owner == null || waterfowl.distanceToSqr(owner) <= 20.0D)) {
            waterfowl.stopWhistleRecall();
            waterfowl.onWhistleRecallFinished();
            return;
        }

        if (--repathCooldown <= 0) {
            repathCooldown = 10;
            updateRecallPath();
        }
    }

    private void updateRecallPath() {
        LivingEntity owner = waterfowl.getOwner();
        if (waterfowl.isInWater()) {
            BlockPos searchCenter = owner != null ? owner.blockPosition() : waterfowl.blockPosition();
            BlockPos shore = findNearestShore(waterfowl.level(), searchCenter, 8);
            if (shore == null && owner != null) {
                shore = findNearestShore(waterfowl.level(), waterfowl.blockPosition(), 10);
            }
            if (shore != null) {
                waterfowl.getNavigation().moveTo(shore.getX() + 0.5D, shore.getY(), shore.getZ() + 0.5D, speedModifier);
                return;
            }
        }
        if (owner != null) {
            waterfowl.getNavigation().moveTo(owner, speedModifier);
        }
    }

    private static @Nullable BlockPos findNearestShore(Level level, BlockPos center, int radius) {
        BlockPos best = null;
        double bestDistSq = Double.MAX_VALUE;
        BlockPos.MutableBlockPos mutable = new BlockPos.MutableBlockPos();
        for (int r = 0; r <= radius; r++) {
            if ((double) r * r >= bestDistSq) {
                break;
            }
            for (int dx = -r; dx <= r; dx++) {
                for (int dz = -r; dz <= r; dz++) {
                    if (r != 0 && Math.abs(dx) != r && Math.abs(dz) != r) {
                        continue;
                    }
                    for (int dy = -2; dy <= 2; dy++) {
                        mutable.set(center.getX() + dx, center.getY() + dy, center.getZ() + dz);
                        double distSq = mutable.distSqr(center);
                        if (distSq < bestDistSq && isDryShore(level, mutable)) {
                            bestDistSq = distSq;
                            best = mutable.immutable();
                        }
                    }
                }
            }
        }
        return best;
    }

    private static boolean isDryShore(Level level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        if (!state.getFluidState().isEmpty()) {
            return false;
        }
        BlockPos below = pos.below();
        BlockState belowState = level.getBlockState(below);
        if (!belowState.getFluidState().isEmpty()) {
            return false;
        }
        return !belowState.getCollisionShape(level, below).isEmpty()
                && state.getCollisionShape(level, pos).isEmpty()
                && level.getBlockState(pos.above()).getCollisionShape(level, pos.above()).isEmpty();
    }
}
