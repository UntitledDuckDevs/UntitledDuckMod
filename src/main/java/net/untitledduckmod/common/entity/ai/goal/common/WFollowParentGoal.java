package net.untitledduckmod.common.entity.ai.goal.common;

import net.minecraft.world.entity.ai.goal.FollowParentGoal;
import net.untitledduckmod.common.entity.WaterfowlEntity;

public class WFollowParentGoal extends FollowParentGoal {
    private final WaterfowlEntity entity;

    public WFollowParentGoal(WaterfowlEntity entity, double speed) {
        super(entity, speed);
        this.entity = entity;
    }

    private boolean canFollow() {
        return !entity.isInSittingPose() && !entity.isPassenger() && !entity.isLeashed();
    }

    @Override
    public boolean canUse() {
        return canFollow() && super.canUse();
    }

    @Override
    public boolean canContinueToUse() {
        return canFollow() && super.canContinueToUse();
    }
}
