package net.untitledduckmod.common.item;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
//? if < 1.21.11 {
/*import net.minecraft.world.InteractionResultHolder;
*///?}
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
//? if >= 1.21.11 {
import net.minecraft.world.item.component.TooltipDisplay;
//?}
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.untitledduckmod.common.entity.DuckEntity;
import net.untitledduckmod.common.entity.GooseEntity;
import net.untitledduckmod.common.init.ModSoundEvents;
import net.untitledduckmod.common.platform.Services;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class WhistleItem extends Item {
    public enum Type {
        DUCK(() -> ModSoundEvents.DUCK_WHISTLE.get()),
        GOOSE(() -> ModSoundEvents.GOOSE_WHISTLE.get());

        final Supplier<SoundEvent> sound;

        Type(Supplier<SoundEvent> sound) {
            this.sound = sound;
        }
    }

    private final Type type;

    public WhistleItem(Properties properties, Type type) {
        super(properties);
        this.type = type;
    }

    @Override
    //? if >= 1.21.11 {
    public InteractionResult use(Level world, Player user, InteractionHand hand) {
    //?} else {
    /*public InteractionResultHolder<ItemStack> use(Level world, Player user, InteractionHand hand) {
    *///?}
        ItemStack stack = user.getItemInHand(hand);
        if (world instanceof ServerLevel serverWorld) {
            world.playSound(null, user.getX(), user.getY(), user.getZ(), type.sound.get(), SoundSource.PLAYERS, 1.0F, 1.0F);
            world.gameEvent(user, GameEvent.INSTRUMENT_PLAY, user.position());
            user.awardStat(Stats.ITEM_USED.get(this));
            int cooldownTicks = type == Type.DUCK
                    ? Services.CONFIG.duckWhistleCooldownTicks()
                    : Services.CONFIG.gooseWhistleCooldownTicks();
            //? if >= 1.21.11 {
            user.getCooldowns().addCooldown(stack, cooldownTicks);
            //?} else {
            /*user.getCooldowns().addCooldown(this, cooldownTicks);
            *///?}

            AABB area = user.getBoundingBox().inflate(Services.CONFIG.whistleRadius());
            if (type == Type.DUCK) {
                List<DuckEntity> ducks = serverWorld.getEntitiesOfClass(DuckEntity.class, area, Entity::isAlive);
                if (user.isShiftKeyDown()) {
                    for (DuckEntity duck : ducks) {
                        duck.toggleWhistleSit(user);
                    }
                } else {
                    for (DuckEntity duck : ducks) {
                        int delay = 2 + world.getRandom().nextInt(9);
                        duck.onWhistleCommand(user, delay);
                    }
                }
            } else {
                LivingEntity focusTarget = findFocusTarget(serverWorld, user);
                List<GooseEntity> geese = serverWorld.getEntitiesOfClass(GooseEntity.class, area, Entity::isAlive);
                for (GooseEntity goose : geese) {
                    int delay = 2 + world.getRandom().nextInt(9);
                    goose.onWhistleCommand(user, focusTarget, delay);
                }
            }
        }

        //? if >= 1.21.11 {
        return InteractionResult.SUCCESS;
        //?} else {
        /*return InteractionResultHolder.sidedSuccess(stack, world.isClientSide());
        *///?}
    }

    @Override
    //? if >= 1.21.11 {
    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay display, Consumer<Component> adder, TooltipFlag flag) {
        appendTooltip(adder);
    }
    //?} elif >= 1.21.1 {
    /*public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> lines, TooltipFlag flag) {
        appendTooltip(lines::add);
    }
    *///?} else {
    /*public void appendHoverText(ItemStack stack, Level level, List<Component> lines, TooltipFlag flag) {
        appendTooltip(lines::add);
    }
    *///?}

    private void appendTooltip(Consumer<Component> adder) {
        String id = getDescriptionId() + ".tooltip.";
        adder.accept(Component.translatable(id + "1"));
        adder.accept(Component.translatable(id + "2"));
    }

    private static @Nullable LivingEntity findFocusTarget(ServerLevel world, Player player) {
        Vec3 eyePos = player.getEyePosition();
        Vec3 look = player.getLookAngle();
        double focusRange = Services.CONFIG.whistleFocusRange();
        Vec3 endPos = eyePos.add(look.scale(focusRange));

        HitResult blockHit = world.clip(new ClipContext(eyePos, endPos, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, player));
        if (blockHit.getType() != HitResult.Type.MISS) {
            endPos = blockHit.getLocation();
        }

        double maxDistSq = eyePos.distanceToSqr(endPos);
        AABB searchBox = player.getBoundingBox().expandTowards(look.scale(focusRange)).inflate(1.5D);
        EntityHitResult entityHit = ProjectileUtil.getEntityHitResult(
                player, eyePos, endPos, searchBox,
                entity -> isCrosshairTarget(player, entity),
                maxDistSq
        );
        if (entityHit != null && entityHit.getEntity() instanceof LivingEntity living) {
            return living;
        }

        LivingEntity lastHurt = player.getLastHurtMob();
        if (lastHurt != null
                && (player.tickCount - player.getLastHurtMobTimestamp()) <= Services.CONFIG.whistleRecentAttackWindowTicks()
                && isValidCombatTarget(player, lastHurt)
                && lastHurt.distanceToSqr(player) <= focusRange * focusRange) {
            return lastHurt;
        }
        return null;
    }

    private static boolean isCrosshairTarget(Player player, Entity entity) {
        if (!(entity instanceof LivingEntity living) || !isValidCombatTarget(player, living)) {
            return false;
        }
        return living instanceof Enemy || (living instanceof Mob mob && mob.getTarget() == player);
    }

    private static boolean isValidCombatTarget(Player player, LivingEntity target) {
        if (!target.isAlive() || target == player || target.isSpectator()) {
            return false;
        }
        if (target instanceof TamableAnimal tamable && tamable.isTame() && tamable.isOwnedBy(player)) {
            return false;
        }
        return !(target instanceof Player other) || player.canHarmPlayer(other);
    }
}
