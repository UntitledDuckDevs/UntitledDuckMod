package net.untitledduckmod.mixin;

//? fabric {

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.untitledduckmod.common.entity.DuckEntity;
import net.untitledduckmod.common.entity.GooseEntity;
import net.untitledduckmod.common.init.ModEntityTypes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LivingEntity.class)
public abstract class SwimSpeedMixin extends Entity {
    //? if >= 1.21.11 {
    private static final String TRAVEL_METHOD = "travelInWater";
    //?} else {
    /*private static final String TRAVEL_METHOD = "travel";
    *///?}

    public SwimSpeedMixin(EntityType<?> type, Level world) {
        super(type, world);
    }

    @WrapOperation(
            method = TRAVEL_METHOD,
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;moveRelative(FLnet/minecraft/world/phys/Vec3;)V")
    )
    private void wrapMoveRelative(LivingEntity instance, float speed, Vec3 relative, Operation<Void> original) {
        if (instance.getType() == ModEntityTypes.getDuck()) {
            speed *= DuckEntity.SWIM_SPEED_MULTIPLIER;
        } else if (instance.getType() == ModEntityTypes.getGoose()) {
            speed *= GooseEntity.SWIM_SPEED_MULTIPLIER;
        }
        original.call(instance, speed, relative);
    }
}
//?}
