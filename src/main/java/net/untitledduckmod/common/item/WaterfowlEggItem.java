package net.untitledduckmod.common.item;

import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
//? if >= 1.21.11 {
import net.minecraft.world.InteractionResult;
//?} else {
/*import net.minecraft.world.InteractionResultHolder;
*///?}
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
//? if >= 1.21.11 {
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
//?} else {
/*import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
*///?}
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
//? if >= 1.21.1 {
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ProjectileItem;
//?}
import net.minecraft.world.level.Level;
import net.untitledduckmod.common.entity.WaterfowlEggEntity;
import net.untitledduckmod.common.entity.WaterfowlEntity;
import net.untitledduckmod.common.helper.ItemHelper;

import java.util.function.Supplier;

//? if >= 1.21.1 {
public class WaterfowlEggItem extends Item implements ProjectileItem {
//?} else {
/*public class WaterfowlEggItem extends Item {
*///?}
    private final Supplier<EntityType<? extends ThrowableItemProjectile>> thrownEntityType;
    private final Supplier<EntityType<? extends WaterfowlEntity>> mobEntityType;

    public WaterfowlEggItem(Item.Properties properties, Supplier<EntityType<? extends ThrowableItemProjectile>> entityType, Supplier<EntityType<? extends WaterfowlEntity>> mobEntityType) {
        super(properties);
        this.thrownEntityType = entityType;
        this.mobEntityType = mobEntityType;
    }

    @Override
    //? if >= 1.21.11 {
    public InteractionResult use(Level world, Player user, InteractionHand hand) {
    //?} else {
    /*public InteractionResultHolder<ItemStack> use(Level world, Player user, InteractionHand hand) {
    *///?}
        ItemStack itemStack = user.getItemInHand(hand);
        world.playSound(null, user.getX(), user.getY(), user.getZ(), SoundEvents.EGG_THROW, SoundSource.PLAYERS, 0.5F, 0.4F / (world.getRandom().nextFloat() * 0.4F + 0.8F));

        if (world instanceof ServerLevel serverWorld) {
            //? if >= 1.21.11 {
            ThrowableItemProjectile.ProjectileFactory<WaterfowlEggEntity> projectileCreator = (world1, shooter, stack) -> new WaterfowlEggEntity(thrownEntityType.get(), world1, shooter, stack, mobEntityType.get());
            WaterfowlEggEntity.spawnProjectileFromRotation(projectileCreator, serverWorld, itemStack, user, 0.0F, 1.5F, 1.0F);
            //?} else {
            /*WaterfowlEggEntity egg = new WaterfowlEggEntity(thrownEntityType.get(), serverWorld, user, itemStack, mobEntityType.get());
            egg.shootFromRotation(user, user.getXRot(), user.getYRot(), 0.0F, 1.5F, 1.0F);
            serverWorld.addFreshEntity(egg);
            *///?}
        }

        user.awardStat(Stats.ITEM_USED.get(this));
        ItemHelper.consumeItem(user, itemStack);

        //? if >= 1.21.11 {
        return InteractionResult.SUCCESS;
        //?} else {
        /*return InteractionResultHolder.success(itemStack);
        *///?}
    }

    public WaterfowlEggEntity createEgg(Level world, Position pos, ItemStack stack, Direction direction) {
        WaterfowlEggEntity eggEntity = new WaterfowlEggEntity(thrownEntityType.get(), world, stack, pos.x(), pos.y(), pos.z(), mobEntityType.get());
        eggEntity.setItem(stack);
        return eggEntity;
    }

    //? if >= 1.21.1 {
    @Override
    public Projectile asProjectile(Level world, Position pos, ItemStack stack, Direction direction) {
        return createEgg(world, pos, stack, direction);
    }
    //?}
}
