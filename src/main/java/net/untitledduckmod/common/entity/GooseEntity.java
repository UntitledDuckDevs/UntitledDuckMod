package net.untitledduckmod.common.entity;

import net.untitledduckmod.common.entity.ai.goal.common.WFollowParentGoal;

//? if >= 1.21.11 {
import com.geckolib.animatable.GeoAnimatable;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;
import com.geckolib.util.GeckoLibUtil;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.animation.object.PlayState;
import com.geckolib.animation.state.AnimationTest;
import com.geckolib.animation.state.KeyFrameEvent;
import com.geckolib.cache.animation.keyframeevent.ParticleKeyframeData;
//?} elif >= 1.21.1 {
/*import software.bernie.geckolib.animatable.GeoAnimatable;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.animation.AnimationState;
import software.bernie.geckolib.animation.PlayState;
import software.bernie.geckolib.animation.keyframe.event.ParticleKeyframeEvent;
import software.bernie.geckolib.util.GeckoLibUtil;
*///?} else {
/*import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.core.keyframe.event.ParticleKeyframeEvent;
import software.bernie.geckolib.util.GeckoLibUtil;
*///?}
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
//? if >= 1.21.1 {
import net.minecraft.core.component.DataComponents;
//?}
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
//? if < 1.21.1 {
/*import net.minecraft.resources.Identifier;
*///?}
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtTargetGoal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.ai.util.LandRandomPos;
import net.minecraft.world.entity.item.ItemEntity;
//? if >= 1.21.11 {
import net.minecraft.world.entity.monster.illager.AbstractIllager;
//?} else {
/*import net.minecraft.world.entity.monster.AbstractIllager;
*///?}
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
//? if >= 1.21.11 {
import net.minecraft.world.item.component.KineticWeapon;
//?}
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
//? if >= 1.21.11 {
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
//?} else {
/*import net.minecraft.nbt.CompoundTag;
*///?}
import net.minecraft.world.phys.Vec3;
import net.untitledduckmod.common.entity.ai.goal.common.EatGoal;
import net.untitledduckmod.common.entity.ai.goal.common.WFollowOwnerGoal;
import net.untitledduckmod.common.entity.ai.goal.common.SwimGoal;
import net.untitledduckmod.common.entity.ai.goal.common.WhistleRecallGoal;
import net.untitledduckmod.common.helper.ItemHelper;
import net.untitledduckmod.common.init.*;
import net.untitledduckmod.common.item.SackItem;
import net.untitledduckmod.common.platform.Services;
import org.jetbrains.annotations.Nullable;

import java.util.*;
import java.util.function.Predicate;

//? if >= 1.21.11 {
public class GooseEntity extends WaterfowlEntity implements NeutralMob, AnimationController.KeyframeEventHandler<GooseEntity, ParticleKeyframeData> {
//?} else {
/*public class GooseEntity extends WaterfowlEntity implements NeutralMob, AnimationController.ParticleKeyframeHandler<GooseEntity> {
*///?}
    private static final EntityDataAccessor<Long> ANGER_TIME = SynchedEntityData.defineId(GooseEntity.class, EntityDataSerializers.LONG);
    private static final UniformInt ANGER_TIME_RANGE = UniformInt.of(20, 39);
    //? if >= 1.21.11 {
    private @Nullable EntityReference<LivingEntity> persistentAngerTarget;
    //?} else {
    /*private @Nullable UUID persistentAngerTarget;
    *///?}
    public static final byte ANIMATION_BITE = 2;
    public static final int ANIMATION_BITE_LEN = 22;
    public static final byte ANIMATION_INTIMIDATE = 6;

    private static final RawAnimation INTIMIDATE_ANIM = RawAnimation.begin().thenPlay("intimidate");
    private static final RawAnimation HONK_ANIM = RawAnimation.begin().thenPlay("honk");
    private static final RawAnimation BITE_ANIM = RawAnimation.begin().thenPlay("bite");
    private static final RawAnimation CHARGE_ANIM = RawAnimation.begin().thenPlay("charge");

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private int animationTimer = 0;

    public GooseEntity(EntityType<? extends WaterfowlEntity> entityType, Level world) {
        super(entityType, world);
        this.setCanPickUpLoot(true);
    }

    //? if >= 1.21.11 {
    public static boolean checkGooseSpawnRules(EntityType<GooseEntity> goose, ServerLevelAccessor world, EntitySpawnReason spawnReason, BlockPos pos, RandomSource random) {
    //?} else {
    /*public static boolean checkGooseSpawnRules(EntityType<GooseEntity> goose, ServerLevelAccessor world, MobSpawnType spawnReason, BlockPos pos, RandomSource random) {
    *///?}
        BlockState downState = world.getBlockState(pos.below());

        boolean isValidSurface = downState.is(ModTags.BlockTags.GEESE_SPAWNABLE_ON)
                || downState.getFluidState().is(FluidTags.WATER)
                || downState.is(Blocks.ICE)
                || downState.is(Blocks.FROSTED_ICE);

        boolean hasEnoughSpace;
        if (downState.is(Blocks.ICE) || downState.is(Blocks.FROSTED_ICE)) {
            hasEnoughSpace = world.getBlockState(pos).isAir()
                    && world.getBlockState(pos.above()).isAir();
        } else {
            hasEnoughSpace = world.getBlockState(pos).isAir();
        }

        return isValidSurface && hasEnoughSpace;
    }

    @SuppressWarnings("unchecked")
    private static LootTable getLootTable(MinecraftServer server, Object key) {
        //? if >= 1.21.1 {
        return server.reloadableRegistries().getLootTable((ResourceKey<LootTable>) key);
        //?} else {
        /*return server.getLootData().getLootTable((Identifier) key);
        *///?}
    }

    public static AttributeSupplier.Builder getDefaultAttributes() {
        //? if >= 1.21.11 {
        return WaterfowlEntity.createAnimalAttributes()
        //?} else {
        /*return Mob.createMobAttributes()
        *///?}
                .add(Attributes.MAX_HEALTH, 7.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.2D)
                .add(Attributes.ATTACK_DAMAGE, 2.0D);
    }

    //? if >= 1.21.1 {
    @Override
    public void setTame(boolean tamed, boolean updateAttributes) {
        super.setTame(tamed, updateAttributes);
    //?} else {
    /*@Override
    public void setTame(boolean tamed) {
        super.setTame(tamed);
    *///?}
        Objects.requireNonNull(getAttribute(Attributes.ATTACK_DAMAGE)).setBaseValue(2.5);
    }

    //? if >= 1.21.1 {
    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(ANGER_TIME, 0L);
    }
    //?} else {
    /*@Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(ANGER_TIME, 0L);
    }
    *///?}

    //? if >= 1.21.11 {
    @Override
    public void addAdditionalSaveData(ValueOutput view) {
        super.addAdditionalSaveData(view);
        this.addPersistentAngerSaveData(view);
    }

    @Override
    public void readAdditionalSaveData(ValueInput view) {
        super.readAdditionalSaveData(view);
        this.readPersistentAngerSaveData(this.level(), view);
    }
    //?} else {
    /*@Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        this.addPersistentAngerSaveData(tag);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.readPersistentAngerSaveData(this.level(), tag);
    }
    *///?}

    @Override
    public void handleEntityEvent(byte status) {
        if (status == 100) {
            for (int i = 0; i < 7; ++i) {
                double d = this.random.nextGaussian() * 0.02D;
                double e = this.random.nextGaussian() * 0.02D;
                double f = this.random.nextGaussian() * 0.02D;
                this.level().addParticle(ParticleTypes.HAPPY_VILLAGER, this.getRandomX(1.0D), this.getRandomY() + 0.5D, this.getRandomZ(1.0D), d, e, f);
            }
        }
        super.handleEntityEvent(status);
    }

    public boolean isEdibleFood(ItemStack stack) {
        return !stack.isEmpty() && getFoodIngredient().test(stack);
    }

    public static Ingredient getFoodIngredient() {
        //? if >= 1.21.11 {
        return Ingredient.of(BuiltInRegistries.ITEM.getOrThrow(ModTags.ItemTags.GOOSE_FOOD));
        //?} else {
        /*return Ingredient.of(BuiltInRegistries.ITEM.getTag(ModTags.ItemTags.GOOSE_FOOD).orElseThrow().stream().map(h -> h.value()).toList().toArray(new Item[0]));
        *///?}
    }

    public static Ingredient getBreedingIngredient() {
        //? if >= 1.21.11 {
        return Ingredient.of(BuiltInRegistries.ITEM.getOrThrow(ModTags.ItemTags.GOOSE_BREEDING_FOOD));
        //?} else {
        /*return Ingredient.of(BuiltInRegistries.ITEM.getTag(ModTags.ItemTags.GOOSE_BREEDING_FOOD).orElseThrow().stream().map(h -> h.value()).toList().toArray(new Item[0]));
        *///?}
    }

    public static Ingredient getTamingIngredient() {
        //? if >= 1.21.11 {
        return Ingredient.of(BuiltInRegistries.ITEM.getOrThrow(ModTags.ItemTags.GOOSE_TAMING_FOOD));
        //?} else {
        /*return Ingredient.of(BuiltInRegistries.ITEM.getTag(ModTags.ItemTags.GOOSE_TAMING_FOOD).orElseThrow().stream().map(h -> h.value()).toList().toArray(new Item[0]));
        *///?}
    }

    @Override
    public int getMouthHolderType() {
        return 1;
    }

    @Override
    protected SackItem.Type getSackType() {
        return SackItem.Type.GOOSE;
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new SwimGoal(this));
        this.goalSelector.addGoal(1, new GooseEscapeDangerGoal(this, 2D));

        this.goalSelector.addGoal(2, new IntimidateMobsGoal(this));

        this.goalSelector.addGoal(3, new BreedGoal(this, 1.0D));
        this.goalSelector.addGoal(4, new SitWhenOrderedToGoal(this));
        this.goalSelector.addGoal(3, new WhistleRecallGoal(this, 1.65D));

        this.goalSelector.addGoal(4, new EatGoal(this));

        this.goalSelector.addGoal(4, new StealItemGoal(this));

        this.goalSelector.addGoal(5, new PickupFoodGoal(this));
        //? if >= 1.21.11 {
        this.goalSelector.addGoal(5, new GooseChargeGoal(this, 2.0D, 10.0D, 2.5D));
        //?}
        this.goalSelector.addGoal(6, new GooseMeleeAttackGoal(this, 1.5D, true));

        //? if >= 1.21.1 {
        this.goalSelector.addGoal(7, new TemptGoal(this, 1.0D, getBreedingIngredient().or(getFoodIngredient()).or(getTamingIngredient()), false));
        //?} else {
        /*this.goalSelector.addGoal(7, new TemptGoal(this, 1.0D, getFoodIngredient(), false));
        *///?}
        this.goalSelector.addGoal(8, new WFollowParentGoal(this, 1.1D));

        this.goalSelector.addGoal(9, new WFollowOwnerGoal(this, 1.6D, 10.0F, 2.0F));

        // Idle behaviour when there is nothing too urgent
        this.goalSelector.addGoal(9, new CleanGoal(this));

        this.goalSelector.addGoal(10, new LookAtPlayerGoal(this, Player.class, 6.0F));
        this.goalSelector.addGoal(10, new RandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(10, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new OwnerHurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new OwnerHurtTargetGoal(this));
        this.targetSelector.addGoal(3, new GooseRevengeGoal(this).setAlertOthers());
        this.targetSelector.addGoal(4, new DefendSelfTargetGoal(this, 12.0D));
    }

    //? if < 26.1.2 {
    /*@Override
    public void onEquipItem(EquipmentSlot slot, ItemStack oldStack, ItemStack newStack) {
        if (this.level().isClientSide()) {
            return;
        }
        Entity holder = newStack.getEntityRepresentation();
        if (holder != null && isAngry() && holder instanceof ItemEntity ie) {
            if (ie.getOwner() != null) {
                stopBeingAngry();
            }
        }
        super.onEquipItem(slot, oldStack, newStack);
    }
    *///?}

    @Override
    public boolean isFood(ItemStack stack) {
        if (isAngry()) {
            return false;
        }
        if (this.isTame()) {
            return getTamingIngredient().test(stack) || getBreedingIngredient().test(stack);
        }
        return getBreedingIngredient().test(stack);
    }

    @Override
    public void aiStep() {
        super.aiStep();

        if (!this.level().isClientSide()) {
            // Tick animation timer
            if (animationTimer > 0) {
                animationTimer--;
                if (animationTimer == 0) {
                    setAnimation(ANIMATION_IDLE);
                }
            }
        }
    }

    @Override
    protected void handlePanicAnimation() {
        if (!panicked && (((getHealth() < getMaxHealth() / 2) || isBaby()) && (getLastHurtByMob() != null || isOnFire()))) {
            setAnimation(ANIMATION_PANIC);
            panicked = true;
        } else if (panicked && getLastHurtByMob() == null && !isOnFire()) {
            setAnimation(ANIMATION_IDLE);
            panicked = false;
        }
    }

    protected boolean tryTaming(Player player, ItemStack stack) {
        if (isAngry() && this.level() instanceof ServerLevel world) {
            // Peace goose when angry with food
            if (getFoodIngredient().test(stack)) {
                ItemStack newStack = stack.copy();
                newStack.setCount(1);
                ItemHelper.consumeItem(player, stack);
                //? if >= 1.21.11 {
                if (!equipItemIfPossible(world, newStack).isEmpty()) {
                //?} else {
                /*if (!equipItemIfPossible(newStack).isEmpty()) {
                *///?}
                    stopBeingAngry();
                }
            }
            return false;
        }
        return super.tryTaming(player, stack);
    }

    protected boolean isTamableItem(ItemStack stack) {
        return getTamingIngredient().test(stack);
    }

    protected boolean isTamable(Player player, ItemStack stack) {
        return super.isTamable(player, stack) && !this.isAngry();
    }

    @Override
    public void stopBeingAngry() {
        this.setLastHurtByMob(null);
        this.setPersistentAngerTarget(null);
        this.setTarget(null);
        //? if >= 1.21.11 {
        this.setPersistentAngerEndTime(-1L);
        //?} else {
        /*this.setRemainingPersistentAngerTime(-1);
        *///?}
        this.level().broadcastEntityEvent(this, (byte) 100);
    }

    @Override
    //? if >= 1.21.11 {
    public ItemStack equipItemIfPossible(ServerLevel world, ItemStack equipment) {
    //?} else {
    /*public ItemStack equipItemIfPossible(ItemStack equipment) {
    *///?}
        EquipmentSlot equipmentSlot = EquipmentSlot.MAINHAND;
        ItemStack itemStack = getMainHandItem();
        if (getFoodIngredient().test(equipment) || this.canHoldItem(equipment)) {
            if (!itemStack.isEmpty()) {
                //? if >= 1.21.11 {
                ItemEntity itemEntity = this.spawnAtLocation(world, itemStack);
                //?} else {
                /*ItemEntity itemEntity = this.spawnAtLocation(itemStack);
                *///?}
                if (itemEntity != null) {
                    itemEntity.setPickUpDelay(40);
                }
            }
            this.setItemSlotAndDropWhenKilled(equipmentSlot, equipment);
            return equipment;
        } else {
            return ItemStack.EMPTY;
        }
    }

    @Override
    //? if >= 1.21.11 {
    protected void pickUpItem(ServerLevel world, ItemEntity item) {
    //?} else {
    /*protected void pickUpItem(ItemEntity item) {
    *///?}
        // Don't pick up threw/spat items
        if (item.getOwner() == this) {
            return;
        }
        //? if >= 26.1.2 {
        if (isAngry() && item.getOwner() != null) {
            stopBeingAngry();
        }
        //?}
        if (this.isTame()) {
            if (!Objects.equals(getOwner(), item.getOwner())) {
                return;
            }
        }
        //? if >= 1.21.11 {
        super.pickUpItem(world, item);
        //?} else {
        /*super.pickUpItem(item);
        *///?}
    }

    private static boolean isWeapon(ItemStack stack) {
        return stack.is(ItemTags.SWORDS) || stack.is(ItemTags.AXES);
    }

    @Override
    public boolean canHoldItem(ItemStack stack) {
        if (stack.is(ModTags.ItemTags.COOKED_MEAT) || stack.is(ModTags.ItemTags.RAW_MEAT)) {
            return false;
        }
        ItemStack mainHandStack = getMainHandItem();

        if (isWeapon(stack) && isTame()) {
            return getOwner() != null && this.getHealth() == this.getMaxHealth();
        }
        if ((!getFoodIngredient().test(mainHandStack) && getFoodIngredient().test(stack))) {
            return true;
        }
        if (mainHandStack.isEmpty()) {
            return !stack.is(ModItems.GOOSE_EGG.get());
        }
        return false;
    }

    @Override
    public boolean canPickUpLoot() {
        // Gosling shouldn't pick up items
        if (isBaby()) {
            return false;
        }
        return true;
        // return super.canPickUpLoot();
    }

    @Nullable
    @Override
    public GooseEntity getBreedOffspring(ServerLevel world, AgeableMob entity) {
        //? if >= 1.21.11 {
        GooseEntity gooseEntity = ModEntityTypes.getGoose().create(world, EntitySpawnReason.BREEDING);
        //?} else {
        /*GooseEntity gooseEntity = ModEntityTypes.getGoose().create(world);
        *///?}
        if (gooseEntity != null && entity instanceof GooseEntity goose) {
            if (this.random.nextBoolean()) {
                gooseEntity.setVariant(this.getVariant());
            } else {
                gooseEntity.setVariant(goose.getVariant());
            }
            gooseEntity.setBabyScale(getRandomBabyScale());
            if (this.isTame()) {
                //? if >= 1.21.11 {
                gooseEntity.setOwnerReference(this.getOwnerReference());
                //?} else {
                /*gooseEntity.setOwnerUUID(this.getOwnerUUID());
                *///?}
                //? if >= 1.21.1 {
                gooseEntity.setTame(true, true);
                //?} else {
                /*gooseEntity.setTame(true);
                *///?}
            }
        }
        return gooseEntity;
    }

    //? if < 1.21.11 {
    /*@Override
    public double getTick(Object animatable) {
        return this.tickCount;
    }
    *///?}

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllerRegistrar) {
        //? if >= 1.21.11 {
        AnimationController<GooseEntity> controller = new AnimationController<>("controller", 2, this::predicate);
        //?} else {
        /*AnimationController<GooseEntity> controller = new AnimationController<>(this, "controller", 2, this::predicate);
        *///?}
        controller.setParticleKeyframeHandler(this);
        controllerRegistrar.add(controller);
    }

    @Override
    protected SoundEvent getLayEggSound() {
        return ModSoundEvents.GOOSE_LAY_EGG.get();
    }

    @Override
    public Item getEggItem() {
        return ModItems.GOOSE_EGG.get();
    }

    @Override
    public boolean dropEggItem(ServerLevel world) {
        //? if >= 1.21.11 {
        return this.dropFromGiftLootTable(world, ModLootTables.GOOSE_LAY, this::spawnAtLocation);
        //?} else {
        /*LootTable lootTable = getLootTable(world.getServer(), ModLootTables.GOOSE_LAY);
        List<ItemStack> items = lootTable.getRandomItems(new LootParams.Builder(world)
                .withParameter(LootContextParams.ORIGIN, this.position())
                .withParameter(LootContextParams.THIS_ENTITY, this)
                .create(LootContextParamSets.GIFT));
        for (ItemStack item : items) {
            this.spawnAtLocation(item);
        }
        return !items.isEmpty();
        *///?}
    }

    @SuppressWarnings("SameReturnValue")
    //? if >= 1.21.11 {
    private <P extends GeoAnimatable> PlayState predicate(AnimationTest<P> event) {
        boolean isMoving = event.isMoving();
        boolean inWater = isInWater();
        AnimationController<P> controller = event.controller();
    //?} else {
    /*private <P extends GeoAnimatable> PlayState predicate(AnimationState<P> event) {
        float limbSwingAmount = event.getLimbSwingAmount();
        boolean isMoving = !(limbSwingAmount > -0.05F && limbSwingAmount < 0.05F);
        boolean inWater = isInWater();
        AnimationController<P> controller = event.getController();
    *///?}
        if (isFlapping()) {
            controller.setAnimation(FLY_ANIM);
            return PlayState.CONTINUE;
        }
        if (isInSittingPose()) {
            controller.setAnimation(SIT_ANIM);
            return PlayState.CONTINUE;
        }

        byte currentAnimation = getAnimation();
        switch (currentAnimation) {
            case ANIMATION_BITE -> {
                controller.setAnimation(BITE_ANIM);
                animationTimer = ANIMATION_BITE_LEN;
            }
            case ANIMATION_INTIMIDATE -> controller.setAnimation(INTIMIDATE_ANIM);
            case ANIMATION_EAT -> controller.setAnimation(EAT_ANIM);
            case ANIMATION_CLEAN -> controller.setAnimation(inWater ? SWIM_ANIM : CLEAN_ANIM);
            case ANIMATION_DANCE -> controller.setAnimation(HONK_ANIM);
            case ANIMATION_PANIC -> controller.setAnimation(PANIC_ANIM);
            default -> {
                if (inWater) {
                    controller.setAnimation(isMoving ? SWIM_ANIM : SWIM_IDLE_ANIM);
                } else {
                    if (isAggressive()) {
                        controller.setAnimation(CHARGE_ANIM);
                        return PlayState.CONTINUE;
                    }
                    controller.setAnimation(isMoving ? WALK_ANIM : IDLE_ANIM);
                }
            }
        }

        return PlayState.CONTINUE;
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }

    @Override
    protected void playWhistleResponseSound() {
        if (isBaby()) {
            this.playSound(ModSoundEvents.GOSLING_AMBIENT.get(), 0.4F, getVoicePitch());
            return;
        }
        this.playSound(ModSoundEvents.GOOSE_HONK.get(), 0.7F, getVoicePitch());
        if (getAnimation() == ANIMATION_IDLE && !isInWater() && getTarget() == null) {
            setAnimation(ANIMATION_DANCE);
            animationTimer = 20;
        }
    }

    public void onWhistleCommand(Player owner, @Nullable LivingEntity focusTarget, int responseDelayTicks) {
        if (focusTarget == null) {
            this.toggleWhistleSit(owner);
            return;
        }

        scheduleWhistleResponse(responseDelayTicks);
        if (this.isTame() && this.isOwnedBy(owner)) {
            if (this.isOrderedToSit()) {
                this.setOrderedToSit(false);
            }
            this.addEffect(new MobEffectInstance(rallySpeedEffect(), 60, 0));
            this.addEffect(new MobEffectInstance(rallyStrengthEffect(), 60, 0));
            this.level().broadcastEntityEvent(this, (byte) 100);

            if (!this.isBaby() && focusTarget != this && this.canAttack(focusTarget)) {
                stopWhistleRecall();
                this.setTarget(focusTarget);
            } else {
                recallFromWhistle();
            }
        }
    }

    //? if >= 1.21.11 {
    private static Holder<MobEffect> rallySpeedEffect() {
        return MobEffects.SPEED;
    }

    private static Holder<MobEffect> rallyStrengthEffect() {
        return MobEffects.STRENGTH;
    }
    //?} elif >= 1.21.1 {
    /*private static Holder<MobEffect> rallySpeedEffect() {
        return MobEffects.MOVEMENT_SPEED;
    }

    private static Holder<MobEffect> rallyStrengthEffect() {
        return MobEffects.DAMAGE_BOOST;
    }
    *///?} else {
    /*private static MobEffect rallySpeedEffect() {
        return MobEffects.MOVEMENT_SPEED;
    }

    private static MobEffect rallyStrengthEffect() {
        return MobEffects.DAMAGE_BOOST;
    }
    *///?}

    @Override
    public void playAmbientSound() {
        if (isBaby()) {
            this.playSound(ModSoundEvents.GOSLING_AMBIENT.get(), 0.3f, getVoicePitch());
            return;
        }
        if (isAngry()) {
            this.playSound(ModSoundEvents.GOOSE_HONK.get(), 0.6f, getVoicePitch());
        }
    }

    @Nullable
    @Override
    //? if >= 1.21.11 {
    public ItemEntity spawnAtLocation(ServerLevel world, ItemStack stack, float yOffset) {
        ItemEntity droppedStack = super.spawnAtLocation(world, stack, yOffset);
    //?} else {
    /*public ItemEntity spawnAtLocation(ItemStack stack, float yOffset) {
        ItemEntity droppedStack = super.spawnAtLocation(stack, yOffset);
    *///?}
        if (droppedStack == null) {
            return null;
        }
        //? if >= 1.21.1 {
        droppedStack.setThrower(this);
        //?} else {
        /*droppedStack.setThrower(this.getUUID());
        *///?}
        return droppedStack;
    }

    @Override
    protected void playHurtSound(DamageSource source) {
        if (isBaby()) {
            this.playSound(ModSoundEvents.GOSLING_HURT.get(), 0.3f, getVoicePitch() + 0.25F);
            return;
        }
        this.playSound(ModSoundEvents.GOOSE_HONK.get(), 0.7f, getVoicePitch());
    }

    @Nullable
    @Override
    protected SoundEvent getDeathSound() {
        if (isBaby()) {
            return ModSoundEvents.GOSLING_DEATH.get();
        }
        return ModSoundEvents.GOOSE_DEATH.get();
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        this.playSound(ModSoundEvents.DUCK_STEP.get(), 0.15F, 1.0F);
    }

    //? if >= 1.21.11 {
    @Override
    public long getPersistentAngerEndTime() {
        return entityData.get(ANGER_TIME);
    }

    @Override
    public void setPersistentAngerEndTime(long ticks) {
        entityData.set(ANGER_TIME, ticks);
    }
    //?} else {
    /*@Override
    public int getRemainingPersistentAngerTime() {
        return entityData.get(ANGER_TIME).intValue();
    }

    @Override
    public void setRemainingPersistentAngerTime(int ticks) {
        entityData.set(ANGER_TIME, (long) ticks);
    }
    *///?}

    //? if >= 1.21.11 {
    @Nullable
    @Override
    public EntityReference<LivingEntity> getPersistentAngerTarget() {
        return persistentAngerTarget;
    }

    @Override
    public void setPersistentAngerTarget(@Nullable EntityReference<LivingEntity> target) {
        this.persistentAngerTarget = target;
    }
    //?} else {
    /*@Nullable
    @Override
    public UUID getPersistentAngerTarget() {
        return persistentAngerTarget;
    }

    @Override
    public void setPersistentAngerTarget(@Nullable UUID target) {
        this.persistentAngerTarget = target;
    }
    *///?}

    @Override
    public void startPersistentAngerTimer() {
        //? if >= 1.21.11 {
        this.setPersistentAngerEndTime(ANGER_TIME_RANGE.sample(this.random));
        //?} else {
        /*this.setRemainingPersistentAngerTime(ANGER_TIME_RANGE.sample(this.random));
        *///?}
    }

    @Override
    //? if >= 1.21.11 {
    public void handle(KeyFrameEvent<GooseEntity, ParticleKeyframeData> event) {
    //?} else {
    /*public void handle(ParticleKeyframeEvent event) {
    *///?}
        ItemStack stack = getMainHandItem();
        if (stack == ItemStack.EMPTY) {
            return;
        }
        for (int i = 0; i < 8; ++i) {
            Vec3 vel = new Vec3(((double) this.random.nextFloat() - 0.5D) * 0.1D, Math.random() * 0.1D + 0.1D, 0.0D);
            vel = vel.xRot(-this.getXRot() * 0.017453292F);
            vel = vel.yRot(-this.getYRot() * 0.017453292F);

            Vec3 rotationVec = Vec3.directionFromRotation(0, yBodyRot);
            Vec3 pos = new Vec3(this.getX() + rotationVec.x / 2.0D, getEyeY() - 0.2D, this.getZ() + rotationVec.z / 2.0D);
            //? if >= 26.1.2 {
            this.level().addParticle(new ItemParticleOption(ParticleTypes.ITEM, stack.getItem()), pos.x, pos.y, pos.z,
                    vel.x, vel.y + 0.05D, vel.z);
            //?} else {
            /*this.level().addParticle(new ItemParticleOption(ParticleTypes.ITEM, stack), pos.x, pos.y, pos.z,
                    vel.x, vel.y + 0.05D, vel.z);
            *///?}
        }
    }

    public boolean wantsToPickupItem() {
        return !isOrderedToSit() && getLastHurtByMob() == null && getTarget() == null;
    }

    public boolean isHungry() {
        return isAngry() || super.isHungry();
    }

    @Override
    public boolean tamedFollowOwner() {
        return !Services.CONFIG.gooseTamedNotFollow();
    }

    //? if >= 1.21.1 {
    @Override
    public float sanitizeScale(float scale) {
        if (Services.CONFIG.gooseBabyRandomSize()) {
            float babyScale = getBabyScale();
            float modelScale;
            if (isBaby()) {
                modelScale = babyScale;
            } else {
                modelScale = 0.8f + babyScale * 0.5f;
            }
            return modelScale;
        }
        return super.sanitizeScale(scale);
    }
    //?}

    static class CleanGoal extends Goal {
        private static final int ANIMATION_LENGTH = 32;
        private final GooseEntity goose;
        private int cleanTime;
        private int nextCleanTime;

        public CleanGoal(GooseEntity goose) {
            this.goose = goose;
            this.setFlags(EnumSet.of(Flag.LOOK, Flag.MOVE));
            nextCleanTime = goose.tickCount + (10 * 20 + goose.getRandom().nextInt(10) * 20);
        }

        @Override
        public boolean canUse() {
            // Don't clean if not near player
            if (nextCleanTime > goose.tickCount || goose.getNoActionTime() >= 100 || goose.getAnimation() != GooseEntity.ANIMATION_IDLE) {
                return false;
            }
            return goose.getRandom().nextInt(40) == 0;
        }

        @Override
        public void start() {
            cleanTime = ANIMATION_LENGTH;
            goose.setAnimation(GooseEntity.ANIMATION_CLEAN);
            nextCleanTime = goose.tickCount + (10 * 20 + goose.getRandom().nextInt(10) * 20);
        }

        @Override
        public void stop() {
            goose.setAnimation(GooseEntity.ANIMATION_IDLE);
        }

        @Override
        public boolean canContinueToUse() {
            return cleanTime >= 0;
        }

        @Override
        public void tick() {
            cleanTime--;
        }
    }

    static class GooseEscapeDangerGoal extends PanicGoal {
        private final GooseEntity goose;

        public GooseEscapeDangerGoal(GooseEntity goose, double speed) {
            super(goose, speed);
            this.goose = goose;
        }

        @Override
        public boolean canUse() {
            return ((goose.getHealth() < goose.getMaxHealth() / 2) || goose.isBaby()) && super.canUse();
        }

        @Override
        protected boolean findRandomPosition() {
            if (this.goose.getLastDamageSource() != null) {
                Entity attacker = this.goose.getLastDamageSource().getEntity();
                if (attacker != null) {
                    Vec3 awayPos = LandRandomPos.getPosAway(this.goose, 16, 7, attacker.position());
                    if (awayPos != null) {
                        this.posX = awayPos.x;
                        this.posY = awayPos.y;
                        this.posZ = awayPos.z;
                        return true;
                    }
                }
            }
            return super.findRandomPosition();
        }

        @Override
        public void start() {
            super.start();

            if (!this.goose.getMainHandItem().isEmpty() && (
                //? if >= 1.21.11 {
                this.goose.getMainHandItem().has(DataComponents.KINETIC_WEAPON)
                //?} else {
                /*isWeapon(this.goose.getMainHandItem())
                *///?}
        )) {
                this.goose.startUsingItem(InteractionHand.MAIN_HAND);
            }
        }

        @Override
        public void stop() {
            super.stop();

            if (!this.goose.getMainHandItem().isEmpty()) {
                this.goose.stopUsingItem();
            }
        }
    }

    static class IntimidateMobsGoal extends Goal {
        private static final int STARTING_DELAY = 10;
        private static final int ANIMATION_LENGTH = 25;
        private static final double INTIMIDATE_DISTANCE = 12;
        private final GooseEntity goose;
        private int animationTime;
        private int delayTime;
        private int cooldown;
        protected Entity targetEntity;
        private Vec3 originalLocation;

        public IntimidateMobsGoal(GooseEntity goose) {
            this.setFlags(EnumSet.of(Flag.LOOK, Flag.MOVE));
            this.goose = goose;
        }

        @Override
        public boolean canUse() {
            // Check if creeper nearby
            if (cooldown-- > 0) {
                return false;
            }
            if (goose.tickCount % 5 == 0) {
                //? if >= 1.21.11 {
                targetEntity = getServerLevel(this.goose).getNearestEntity(AbstractIllager.class, TargetingConditions.forCombat(), goose, goose.getX(), goose.getY(), goose.getZ(), goose.getBoundingBox().inflate(INTIMIDATE_DISTANCE, 3, INTIMIDATE_DISTANCE));
                //?} else {
                /*targetEntity = ((ServerLevel) this.goose.level()).getNearestEntity(AbstractIllager.class, TargetingConditions.forCombat(), goose, goose.getX(), goose.getY(), goose.getZ(), goose.getBoundingBox().inflate(INTIMIDATE_DISTANCE, 3, INTIMIDATE_DISTANCE));
                *///?}
                return targetEntity != null;
            }
            return false;
        }

        @Override
        public void start() {
            goose.getNavigation().stop();
            animationTime = ANIMATION_LENGTH;
            delayTime = STARTING_DELAY;

            originalLocation = goose.position();
            goose.getNavigation().moveTo(targetEntity, 1.2);
        }

        @Override
        public void stop() {
            goose.setAnimation(GooseEntity.ANIMATION_IDLE);
            goose.getNavigation().moveTo(originalLocation.x, originalLocation.y, originalLocation.z, 1.2);
            cooldown = 20;
            targetEntity = null;
        }

        @Override
        public boolean canContinueToUse() {
            return targetEntity.isAlive() && goose.distanceToSqr(originalLocation) <= INTIMIDATE_DISTANCE * INTIMIDATE_DISTANCE && animationTime >= 0;
        }

        @Override
        public void tick() {
            goose.getLookControl().setLookAt(targetEntity.getX(), targetEntity.getEyeY(), targetEntity.getZ());
            if (delayTime > 0) {
                delayTime--;
                if (delayTime == 0) {
                    goose.getNavigation().stop();
                    goose.setAnimation(GooseEntity.ANIMATION_INTIMIDATE);
                    goose.playSound(ModSoundEvents.GOOSE_HONK.get(), 1.0f, 1.0f);
                }
                return;
            }
            animationTime--;
        }
    }

    static class GooseMeleeAttackGoal extends MeleeAttackGoal {
        private final GooseEntity goose;

        public GooseMeleeAttackGoal(GooseEntity gooseEntity, double speed, boolean pauseWhenIdle) {
            super(gooseEntity, speed, pauseWhenIdle);
            this.goose = gooseEntity;
        }

        private static final int ANIMATION_LEN = GooseEntity.ANIMATION_BITE_LEN;
        private static final int ANIMATION_ATTACK = 5; // Point in animation where to attack, counted from back
        private int animationTimer = 0;

        @Override
        public boolean canUse() {
            //? if >= 1.21.11 {
            return !goose.isBaby() && !goose.getMainHandItem().has(DataComponents.KINETIC_WEAPON) && super.canUse();
            //?} else {
            /*return !goose.isBaby() && !goose.isInWater() && super.canUse();
            *///?}
        }

        //? if >= 1.21.1 {
        @Override
        protected void checkAndPerformAttack(LivingEntity target) {
        //?} else {
        /*@Override
        protected void checkAndPerformAttack(LivingEntity target, double distanceSquared) {
        *///?}
            //? if >= 1.21.1 {
        if (canPerformAttack(target) && animationTimer <= 0) {
        //?} else {
        /*if (this.goose.canAttack(target) && animationTimer <= 0) {
        *///?}
                goose.setAnimation(GooseEntity.ANIMATION_BITE);
                animationTimer = ANIMATION_LEN;
                goose.playSound(ModSoundEvents.GOOSE_HONK.get(), 0.8f, 1.2f);
            }
            if (animationTimer > 0) {
                animationTimer--;
                if (animationTimer == ANIMATION_ATTACK) {
                    //? if >= 1.21.11 {
            this.mob.doHurtTarget(getServerLevel(this.goose), target);
            //?} else {
            /*this.mob.doHurtTarget(target);
            *///?}
                }
                if (animationTimer == 0) {
                    goose.setAnimation(GooseEntity.ANIMATION_IDLE);
                }
            }
        }

        @Override
        public void stop() {
            super.stop();
            goose.setAnimation(GooseEntity.ANIMATION_IDLE);
            animationTimer = 0;
        }
    }

    static class PickupFoodGoal extends Goal {
        public static final double SPEED = 1.3D;
        private final GooseEntity goose;

        public PickupFoodGoal(GooseEntity goose) {
            this.goose = goose;
            this.setFlags(EnumSet.of(Goal.Flag.MOVE));
        }

        private static final Predicate<ItemEntity> PICKABLE_DROP_FILTER = (itemEntity) -> !itemEntity.hasPickUpDelay() && itemEntity.isAlive() && GooseEntity.getFoodIngredient().test(itemEntity.getItem());

        public boolean canUse() {
            if (goose.isBaby() || !goose.getItemBySlot(EquipmentSlot.MAINHAND).isEmpty()) {
                return false;
            } else {
                if (!goose.wantsToPickupItem()) {
                    return false;
                } else if (goose.getRandom().nextInt(10) != 0) {
                    return false;
                } else {
                    List<ItemEntity> list = goose.level().getEntitiesOfClass(ItemEntity.class, goose.getBoundingBox().inflate(8.0D, 8.0D, 8.0D), PICKABLE_DROP_FILTER);
                    return !list.isEmpty() && goose.getItemBySlot(EquipmentSlot.MAINHAND).isEmpty();
                }
            }
        }

        public void tick() {
            ItemStack itemStack = goose.getItemBySlot(EquipmentSlot.MAINHAND);
            if (itemStack.isEmpty()) {
                start();
            }
        }

        public void start() {
            List<ItemEntity> list = goose.level().getEntitiesOfClass(ItemEntity.class, goose.getBoundingBox().inflate(8.0D, 8.0D, 8.0D), PICKABLE_DROP_FILTER);
            if (!list.isEmpty()) {
                //? if >= 1.21.1 {
        goose.getNavigation().moveTo(list.getFirst(), SPEED);
        //?} else {
        /*goose.getNavigation().moveTo(list.get(0), SPEED);
        *///?}
            }
        }
    }

    static class GooseRevengeGoal extends HurtByTargetGoal {
        private final GooseEntity goose;

        public GooseRevengeGoal(GooseEntity goose) {
            super(goose);
            this.goose = goose;
        }

        @Override
        public boolean canContinueToUse() {
            return goose.getTarget() != null && super.canContinueToUse();
        }
    }

    static class DefendSelfTargetGoal extends Goal {
        private final GooseEntity goose;
        private final double range;
        private @Nullable Mob nextTarget;
        private int scanCooldown;

        public DefendSelfTargetGoal(GooseEntity goose, double range) {
            this.goose = goose;
            this.range = range;
            this.setFlags(EnumSet.of(Flag.TARGET));
        }

        @Override
        public boolean canUse() {
            LivingEntity currentTarget = this.goose.getTarget();
            if (this.goose.isBaby() || this.goose.isOrderedToSit()
                    || (currentTarget != null && currentTarget.isAlive())) {
                return false;
            }
            if (--this.scanCooldown > 0) {
                return false;
            }
            this.scanCooldown = 5;

            List<Mob> attackers = this.goose.level().getEntitiesOfClass(
                    Mob.class,
                    this.goose.getBoundingBox().inflate(this.range, 4.0D, this.range),
                    mob -> mob != this.goose && mob.isAlive() && this.isTargetingUs(mob) && this.goose.canAttack(mob)
            );
            if (attackers.isEmpty()) {
                return false;
            }

            Mob closest = null;
            double bestDistSq = Double.MAX_VALUE;
            for (Mob mob : attackers) {
                double distSq = this.goose.distanceToSqr(mob);
                if (distSq < bestDistSq) {
                    bestDistSq = distSq;
                    closest = mob;
                }
            }
            this.nextTarget = closest;
            return this.nextTarget != null;
        }

        @Override
        public boolean canContinueToUse() {
            LivingEntity target = this.goose.getTarget();
            return target != null && target.isAlive();
        }

        @Override
        public void start() {
            this.goose.setTarget(this.nextTarget);
            this.scanCooldown = 0;
            super.start();
        }

        @Override
        public void stop() {
            this.nextTarget = null;
            super.stop();
        }

        private boolean isTargetingUs(Mob mob) {
            LivingEntity mobTarget = mob.getTarget();
            return mobTarget == this.goose || (this.goose.isTame() && mobTarget != null && mobTarget == this.goose.getOwner());
        }
    }

    static class StealItemGoal extends Goal {
        private static final double SPEED = 1.3D;
        private final GooseEntity goose;

        Player targetPlayer;
        int nextStealTime;
        private ItemStack playerHandStack;

        public StealItemGoal(GooseEntity goose) {
            this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
            this.goose = goose;
            nextStealTime = goose.tickCount + goose.getRandom().nextInt(20 * 60) + 20 * 60;
        }

        @Override
        public boolean canUse() {
            // Only wild geese with nothing in their beak(main hand) will attempt to steal items from you
            if (goose.isBaby() || goose.isTame() || !goose.getMainHandItem().isEmpty()) {
                return false;
            }
            if (goose.tickCount <= nextStealTime) {
                return false;
            }
            // Throttle starts
            if (goose.getRandom().nextInt(10) != 0) {
                return false;
            }
            targetPlayer = goose.level().getNearestPlayer(goose.getX(), goose.getY(), goose.getZ(), 10.0D, true);
            if (targetPlayer == null) {
                nextStealTime = goose.tickCount + goose.getRandom().nextInt(10 * 20) + 10 * 20;
                return false;
            }

            playerHandStack = targetPlayer.getMainHandItem();
            return GooseEntity.getFoodIngredient().test(playerHandStack);
        }

        @Override
        public boolean canContinueToUse() {
            if (targetPlayer == null) {
                return false;
            }

            playerHandStack = targetPlayer.getMainHandItem();
            return GooseEntity.getFoodIngredient().test(playerHandStack);
        }

        @Override
        public void start() {
            goose.getNavigation().moveTo(targetPlayer, SPEED);
        }

        @Override
        public void stop() {
            nextStealTime = goose.tickCount + goose.getRandom().nextInt(20 * 60) + 20 * 60;
            targetPlayer = null;
        }

        @Override
        public void tick() {
            if (goose.distanceTo(targetPlayer) <= 2.0f) {
                ItemStack stolenItemStack = playerHandStack.copy();
                stolenItemStack.setCount(1);
                //? if >= 1.21.11 {
            if (!goose.equipItemIfPossible(getServerLevel(goose), stolenItemStack).isEmpty()) {
            //?} else {
            /*if (!goose.equipItemIfPossible(stolenItemStack).isEmpty()) {
            *///?}
                    playerHandStack.shrink(1);
                }

                goose.setItemInHand(InteractionHand.MAIN_HAND, stolenItemStack);

                stop();
            } else {
                // Continue going to the player
                goose.getNavigation().moveTo(targetPlayer, SPEED);
            }
        }
    }

    //? if >= 1.21.11 {
    static class GooseChargeGoal extends Goal {
        private enum Phase {
            APPROACH,
            CHARGE,
            RETREAT
        }

        private static final long KILL_RETREAT_WINDOW_TICKS = 100L;
        private final GooseEntity goose;
        private final double chargeSpeed;
        private final double startRangeSq;
        private final double passRangeSq;

        private Phase phase = Phase.APPROACH;
        private int holdTicks;
        private int retreatTicks;
        private int repathCooldown;
        private @Nullable Vec3 retreatPos;
        private @Nullable LivingEntity lastTarget;
        private long lastTargetDeathTick;

        public GooseChargeGoal(GooseEntity goose, double chargeSpeed, double startRange, double passRange) {
            this.goose = goose;
            this.chargeSpeed = chargeSpeed;
            this.startRangeSq = startRange * startRange;
            this.passRangeSq = passRange * passRange;
            this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            return this.hasValidTargetAndWeapon() && !this.goose.isUsingItem();
        }

        @Override
        public boolean canContinueToUse() {
            return this.hasValidTargetAndWeapon() && (this.phase != Phase.APPROACH || this.canUse());
        }

        private boolean hasValidTargetAndWeapon() {
            LivingEntity target = this.goose.getTarget();
            return target != null
                    && target.isAlive()
                    && this.goose.getMainHandItem().has(DataComponents.KINETIC_WEAPON);
        }

        @Override
        public void start() {
            this.holdTicks = 0;
            this.repathCooldown = 0;
            this.retreatPos = null;
            this.goose.setAggressive(true);

            LivingEntity target = this.goose.getTarget();
            boolean previousTargetDied = this.lastTarget != null && !this.lastTarget.isAlive()
                    && this.goose.level().getGameTime() - this.lastTargetDeathTick <= KILL_RETREAT_WINDOW_TICKS;
            this.lastTarget = target;
            if (target != null && (previousTargetDied || this.goose.distanceToSqr(target) < 49.0D)) {
                this.enterRetreat(target);
            } else {
                this.phase = Phase.APPROACH;
                this.retreatTicks = 0;
            }
        }

        @Override
        public void stop() {
            if (this.lastTarget != null && !this.lastTarget.isAlive()) {
                this.lastTargetDeathTick = this.goose.level().getGameTime();
            }
            this.goose.getNavigation().stop();
            this.goose.stopUsingItem();
            this.goose.setAggressive(false);
            this.retreatPos = null;
            this.phase = Phase.APPROACH;
        }

        @Override
        public void tick() {
            LivingEntity target = this.goose.getTarget();
            if (target == null) {
                return;
            }

            if (target != this.lastTarget) {
                boolean previousTargetDied = this.lastTarget != null && !this.lastTarget.isAlive();
                this.lastTarget = target;
                if (previousTargetDied || this.goose.distanceToSqr(target) < 49.0D) {
                    this.enterRetreat(target);
                    return;
                }
                this.goose.stopUsingItem();
                this.goose.getNavigation().stop();
                this.phase = Phase.APPROACH;
                this.holdTicks = 0;
                this.retreatTicks = 0;
                this.repathCooldown = 0;
                this.retreatPos = null;
            }

            this.goose.getLookControl().setLookAt(target, 30.0F, 30.0F);
            double distSq = this.goose.distanceToSqr(target);

            switch (this.phase) {
                case APPROACH -> {
                    if (distSq > this.startRangeSq) {
                        this.pathTo(target, this.chargeSpeed);
                    } else {
                        KineticWeapon weapon = this.goose.getMainHandItem().get(DataComponents.KINETIC_WEAPON);
                        if (weapon == null) {
                            return;
                        }
                        this.holdTicks = reducedTickDelay(weapon.computeDamageUseDuration());
                        this.goose.startUsingItem(InteractionHand.MAIN_HAND);
                        this.phase = Phase.CHARGE;
                    }
                }
                case CHARGE -> {
                    this.pathTo(target, this.chargeSpeed);
                    if (--this.holdTicks <= 0 || distSq <= this.passRangeSq || !this.goose.isUsingItem()) {
                        this.enterRetreat(target);
                    }
                }
                case RETREAT -> {
                    if (this.retreatPos != null) {
                        this.pathTo(this.retreatPos, this.chargeSpeed * 1.15D);
                    }
                    boolean reachedSpot = this.retreatPos != null
                            && this.goose.position().distanceToSqr(this.retreatPos) < 2.25D;
                    if (--this.retreatTicks <= 0 || reachedSpot) {
                        this.retreatPos = null;
                        this.repathCooldown = 0;
                        this.phase = Phase.APPROACH;
                    }
                }
            }
        }

        private void enterRetreat(LivingEntity target) {
            this.goose.stopUsingItem();
            this.goose.getNavigation().stop();
            Vec3 away = this.findAwayDirection(target);
            this.retreatPos = this.findRetreatSpot(away, target);
            this.repathCooldown = 0;
            this.phase = Phase.RETREAT;

            if (this.retreatPos == null) {
                this.retreatTicks = reducedTickDelay(12);
                Vec3 velocity = this.goose.getDeltaMovement();
                this.goose.setDeltaMovement(velocity.add(away.x * 0.35D, 0.15D, away.z * 0.35D));
            } else {
                this.retreatTicks = reducedTickDelay(40);
            }
        }

        private void pathTo(Entity target, double speed) {
            if (--this.repathCooldown <= 0 || this.goose.getNavigation().isDone()) {
                this.goose.getNavigation().moveTo(target, speed);
                this.repathCooldown = 5;
            }
        }

        private void pathTo(Vec3 pos, double speed) {
            if (--this.repathCooldown <= 0 || this.goose.getNavigation().isDone()) {
                this.goose.getNavigation().moveTo(pos.x, pos.y, pos.z, speed);
                this.repathCooldown = 5;
            }
        }

        private Vec3 findAwayDirection(LivingEntity primaryTarget) {
            Vec3 goosePos = this.goose.position();
            Vec3 awaySum = Vec3.ZERO;
            List<LivingEntity> threats = this.goose.level().getEntitiesOfClass(
                    LivingEntity.class,
                    this.goose.getBoundingBox().inflate(10.0D, 4.0D, 10.0D),
                    entity -> entity != this.goose && entity.isAlive() && this.isThreat(entity, primaryTarget)
            );
            for (LivingEntity threat : threats) {
                Vec3 diff = goosePos.subtract(threat.position());
                double distSq = Math.max(diff.lengthSqr(), 0.25D);
                awaySum = awaySum.add(diff.scale(1.0D / distSq));
            }
            if (awaySum.lengthSqr() > 1.0E-4D) {
                return awaySum.normalize();
            }
            Vec3 direction = goosePos.subtract(primaryTarget.position());
            return direction.lengthSqr() > 1.0E-4D ? direction.normalize() : Vec3.ZERO;
        }

        private boolean isThreat(LivingEntity entity, LivingEntity primaryTarget) {
            if (entity == primaryTarget) {
                return true;
            }
            if (entity instanceof Mob mob) {
                LivingEntity mobTarget = mob.getTarget();
                return mobTarget == this.goose || (this.goose.isTame() && mobTarget != null && mobTarget == this.goose.getOwner());
            }
            return false;
        }

        private @Nullable Vec3 findRetreatSpot(Vec3 away, LivingEntity target) {
            Vec3 threatCenter = away.lengthSqr() > 0.0D
                    ? this.goose.position().subtract(away.scale(4.0D))
                    : target.position();
            return LandRandomPos.getPosAway(this.goose, 6.0D, 10.0D, 5, threatCenter);
        }
    }
    //?}

}
