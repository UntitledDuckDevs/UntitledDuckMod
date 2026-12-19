package net.untitledduckmod.platform.neoforge;

//? neoforge {

/*import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
//? if < 26.4.1 {
import net.neoforged.neoforge.fluids.FluidType;
//?}
import net.untitledduckmod.common.entity.GooseEntity;
import net.untitledduckmod.common.entity.WaterfowlEntity;

public class GooseEntityForge extends GooseEntity {
    public GooseEntityForge(EntityType<? extends WaterfowlEntity> entityType, Level world) {
        super(entityType, world);
    }

    //? if < 26.4.1 {
    @Override
    public void jumpInFluid(FluidType type) {
        this.setDeltaMovement(this.getDeltaMovement().add(0.0D, 0.04D, 0.0D));
    }
    //?}
}
*///?}
