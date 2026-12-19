package net.untitledduckmod.common;

//? if >= 26.4.1 {
//?} elif >= 1.21.1 {
import net.minecraft.core.dispenser.ProjectileDispenseBehavior;
//?} else {
/*import net.minecraft.core.BlockSource;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.core.dispenser.DefaultDispenseItemBehavior;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.projectile.Projectile;
*///?}
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.DispenserBlock;

public class CommonSetup {
    public static void setupDispenserProjectile(Item item) {
        // Setup projectile spawning for dispensers
        //? if >= 26.4.1 {
        //?} elif >= 1.21.1 {
        DispenserBlock.registerBehavior(item, new ProjectileDispenseBehavior(item));
        //?} else {
        /*DispenserBlock.registerBehavior(item, new DefaultDispenseItemBehavior() {
            @Override
            protected ItemStack execute(BlockSource source, ItemStack stack) {
                ServerLevel level = source.getLevel();
                Position position = DispenserBlock.getDispensePosition(source);
                Direction direction = source.getBlockState().getValue(DispenserBlock.FACING);
                Projectile projectile = ((net.untitledduckmod.common.item.WaterfowlEggItem) item).createEgg(level, position, stack, direction);
                projectile.shoot(direction.getStepX(), direction.getStepY() + 0.1F, direction.getStepZ(), 1.1F, 6.0F);
                level.addFreshEntity(projectile);
                stack.shrink(1);
                return stack;
            }
        });
        *///?}
    }
}
