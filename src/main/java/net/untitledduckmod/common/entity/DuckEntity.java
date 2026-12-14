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
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
//? if >= 26.3 {
import net.minecraft.util.Prediction;
//?}
import net.minecraft.world.item.ItemStack;
//? if >= 1.21.1 {
import net.minecraft.world.item.component.CustomData;
//?}
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.*;
import net.minecraft.world.level.gameevent.vibrations.VibrationSystem;
//? if >= 1.21.11 {
import net.minecraft.world.level.storage.TagValueOutput;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
//?} else {
/*import com.mojang.serialization.DataResult;
import com.mojang.serialization.Dynamic;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.nbt.NbtOps;
*///?}
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.Vec3;
import net.untitledduckmod.common.entity.ai.goal.common.EatGoal;
import net.untitledduckmod.common.entity.ai.goal.common.WFollowOwnerGoal;
import net.untitledduckmod.common.entity.ai.goal.common.SwimGoal;
import net.untitledduckmod.common.entity.ai.goal.common.WhistleRecallGoal;
import net.untitledduckmod.common.helper.ItemHelper;
import net.untitledduckmod.common.init.*;
import net.untitledduckmod.common.platform.Services;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.function.BiConsumer;

//? if >= 1.21.11 {
public class DuckEntity extends WaterfowlEntity implements VibrationSystem, AnimationController.KeyframeEventHandler<DuckEntity, ParticleKeyframeData> {
//?} else {
/*public class DuckEntity extends WaterfowlEntity implements VibrationSystem, AnimationController.ParticleKeyframeHandler<DuckEntity> {
*///?}
    public static final String IS_FROM_SACK_TAG = "isFromSack";

    private static final EntityDataAccessor<Boolean> DANCING = SynchedEntityData.defineId(DuckEntity.class, EntityDataSerializers.BOOLEAN);

    public static final byte ANIMATION_DIVE = 2;
    private static final RawAnimation SWIM_CLEAN_ANIM = RawAnimation.begin().thenPlay("clean_swim").thenPlay("idle_swim");
    private static final RawAnimation DIVE_ANIM = RawAnimation.begin().thenPlay("dive").thenPlay("idle_swim");
    private static final RawAnimation DANCE_ANIM = RawAnimation.begin().thenPlay("dance");

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private boolean isFromSack = false;
    private int whistleDanceTicks = 0;
    private @Nullable BlockPos jukeboxPos;
    private VibrationSystem.Data vibrationListenerData;
    private final VibrationSystem.User vibrationUser;
    private final DynamicGameEventListener<JukeboxEventListener> jukeboxEventHandler;

    public DuckEntity(EntityType<? extends WaterfowlEntity> entityType, Level world) {
        super(entityType, world);

        this.maxVariant = 4;
        this.vibrationUser = new VibrationUser();
        this.vibrationListenerData = new VibrationSystem.Data();
        this.jukeboxEventHandler = new DynamicGameEventListener<>(new JukeboxEventListener(this.vibrationUser.getPositionSource(), jukeboxRadius()));
    }

    private static int jukeboxRadius() {
        //? if >= 1.21.1 {
        return GameEvent.JUKEBOX_PLAY.value().notificationRadius();
        //?} else {
        /*return GameEvent.JUKEBOX_PLAY.getNotificationRadius();
        *///?}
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
                .add(Attributes.LUCK, 2.0D);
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
        Objects.requireNonNull(getAttribute(Attributes.LUCK)).setBaseValue(2.0);
    }

    //? if >= 1.21.11 {
    public static boolean checkDuckSpawnRules(EntityType<DuckEntity> duck, ServerLevelAccessor world, EntitySpawnReason spawnReason, BlockPos pos, RandomSource random) {
    //?} else {
    /*public static boolean checkDuckSpawnRules(EntityType<DuckEntity> duck, ServerLevelAccessor world, MobSpawnType spawnReason, BlockPos pos, RandomSource random) {
    *///?}
        BlockState downState = world.getBlockState(pos.below());

        boolean isValidSurface = downState.is(ModTags.BlockTags.DUCKS_SPAWNABLE_ON)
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

    //? if >= 1.21.1 {
    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DANCING, false);
    }
    //?} else {
    /*@Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DANCING, false);
    }
    *///?}

    //? if >= 1.21.11 {
    @Override
    public void addAdditionalSaveData(ValueOutput view) {
        super.addAdditionalSaveData(view);
        view.putBoolean(IS_FROM_SACK_TAG, isFromSack);
        view.store("listener", Data.CODEC, this.vibrationListenerData);
    }

    @Override
    public void readAdditionalSaveData(ValueInput view) {
        super.readAdditionalSaveData(view);
        setFromSack(view.getBooleanOr(IS_FROM_SACK_TAG, false));
        this.vibrationListenerData = view.read("listener", Data.CODEC).orElseGet(VibrationSystem.Data::new);
    }
    //?} else {
    /*@Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean(IS_FROM_SACK_TAG, isFromSack);
        DataResult<Tag> result = Data.CODEC.encodeStart(NbtOps.INSTANCE, this.vibrationListenerData);
        result.resultOrPartial(LOGGER::error).ifPresent(nbt -> tag.put("listener", nbt));
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setFromSack(tag.getBoolean(IS_FROM_SACK_TAG));
        if (tag.contains("listener", Tag.TAG_COMPOUND)) {
            DataResult<VibrationSystem.Data> result = Data.CODEC.parse(new Dynamic<>(NbtOps.INSTANCE, tag.getCompound("listener")));
            result.resultOrPartial(LOGGER::error).ifPresent(data -> this.vibrationListenerData = data);
        }
    }
    *///?}

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide()) {
            Ticker.tick(this.level(), this.vibrationListenerData, this.vibrationUser);
        }
    }

    public void setJukeboxPlaying(BlockPos jukeboxPos, boolean playing) {
        if (playing) {
            if (!this.isDancing()) {
                this.jukeboxPos = jukeboxPos;
                this.setDancing(true);
            }
        } else if (jukeboxPos.equals(this.jukeboxPos) || this.jukeboxPos == null) {
            this.jukeboxPos = null;
            this.setDancing(false);
        }
    }

    //? if < 1.21.11 {
    /*@Override
    public void setRecordPlayingNearby(BlockPos jukeboxPos, boolean playing) {
        this.setJukeboxPlaying(jukeboxPos, playing);
    }
    *///?}

    public boolean isDancing() {
        return this.entityData.get(DANCING);
    }

    public void setDancing(boolean dancing) {
        if (!this.level().isClientSide() && this.isEffectiveAi() && (!dancing || !this.panicked)) {
            if (dancing) {
                setAnimation(ANIMATION_DANCE);
            } else {
                setAnimation(ANIMATION_IDLE);
            }
            this.entityData.set(DANCING, dancing);
        }
    }

    private boolean shouldStopDancing() {
        if (this.panicked) {
            return true;
        }
        if (this.whistleDanceTicks > 0) {
            return false;
        }
        return this.jukeboxPos == null
                || !this.jukeboxPos.closerToCenterThan(this.position(), jukeboxRadius())
                || !this.level().getBlockState(this.jukeboxPos).is(Blocks.JUKEBOX);
    }

    public void onWhistleCommand(Player owner, int responseDelayTicks) {
        scheduleWhistleResponse(responseDelayTicks);
        if (this.isTame() && this.isOwnedBy(owner)) {
            recallFromWhistle();
            if (isWhistleRecalling()) {
                this.whistleDanceTicks = 0;
                this.setDancing(false);
            } else {
                startWhistleDance(100);
            }
        }
    }

    @Override
    public void onWhistleRecallFinished() {
        if (!this.isInWater() && !this.panicked) {
            startWhistleDance(100);
        }
    }

    public void startWhistleDance(int ticks) {
        this.whistleDanceTicks = ticks;
    }

    @Override
    public VibrationSystem.Data getVibrationData() {
        return this.vibrationListenerData;
    }

    @Override
    public VibrationSystem.User getVibrationUser() {
        return this.vibrationUser;
    }

    @Override
    public void updateDynamicGameEventListener(BiConsumer<DynamicGameEventListener<?>, ServerLevel> user) {
        Level world = this.level();
        if (world instanceof ServerLevel serverWorld) {
            user.accept(this.jukeboxEventHandler, serverWorld);
        }
    }

    public boolean isEdibleFood(ItemStack stack) {
        return !stack.isEmpty() && getFoodIngredient().test(stack);
    }

    public static Ingredient getFoodIngredient() {
        //? if >= 1.21.11 {
        return Ingredient.of(BuiltInRegistries.ITEM.getOrThrow(ModTags.ItemTags.DUCK_FOOD));
        //?} else {
        /*return Ingredient.of(BuiltInRegistries.ITEM.getTag(ModTags.ItemTags.DUCK_FOOD).orElseThrow().stream().map(h -> h.value()).toList().toArray(new Item[0]));
        *///?}
    }

    public static Ingredient getBreedingIngredient() {
        //? if >= 1.21.11 {
        return Ingredient.of(BuiltInRegistries.ITEM.getOrThrow(ModTags.ItemTags.DUCK_BREEDING_FOOD));
        //?} else {
        /*return Ingredient.of(BuiltInRegistries.ITEM.getTag(ModTags.ItemTags.DUCK_BREEDING_FOOD).orElseThrow().stream().map(h -> h.value()).toList().toArray(new Item[0]));
        *///?}
    }

    public static Ingredient getTamingIngredient() {
        //? if >= 1.21.11 {
        return Ingredient.of(BuiltInRegistries.ITEM.getOrThrow(ModTags.ItemTags.DUCK_TAMING_FOOD));
        //?} else {
        /*return Ingredient.of(BuiltInRegistries.ITEM.getTag(ModTags.ItemTags.DUCK_TAMING_FOOD).orElseThrow().stream().map(h -> h.value()).toList().toArray(new Item[0]));
        *///?}
    }

    @Override
    public int getMouthHolderType() {
        return 2;
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new SwimGoal(this));
        //? if >= 1.21.1 {
        this.goalSelector.addGoal(1, new TamableAnimalPanicGoal(1.6D));
        //?} else {
        /*this.goalSelector.addGoal(1, new PanicGoal(this, 1.6D));
        *///?}
        this.goalSelector.addGoal(2, new BreedGoal(this, 1.0D));
        this.goalSelector.addGoal(2, new EatGoal(this));
        this.goalSelector.addGoal(3, new SitWhenOrderedToGoal(this));
        this.goalSelector.addGoal(4, new WhistleRecallGoal(this, 1.65D));
        this.goalSelector.addGoal(5, new WhistleDanceGoal(this));
        //? if >= 1.21.1 {
        this.goalSelector.addGoal(4, new TemptGoal(this, 1.0D, getBreedingIngredient().or(getFoodIngredient()).or(getTamingIngredient()), false));
        //?} else {
        /*this.goalSelector.addGoal(4, new TemptGoal(this, 1.0D, getFoodIngredient(), false));
        *///?}
        this.goalSelector.addGoal(5, new WFollowParentGoal(this, 1.1D));
        this.goalSelector.addGoal(6, new WFollowOwnerGoal(this, 1.6D, 10.0F, 2.0F));
        this.goalSelector.addGoal(6, new CleanGoal(this));
        this.goalSelector.addGoal(6, new DiveGoal(this));
        this.goalSelector.addGoal(7, new RandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 6.0F));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
    }

    @Override
    public boolean isFood(ItemStack stack) {
        if (this.isTame()) {
            return getTamingIngredient().test(stack) || getBreedingIngredient().test(stack);
        }
        return getBreedingIngredient().test(stack);
    }

    @Override
    public void aiStep() {
        super.aiStep();

        if (!this.level().isClientSide()) {
            // Stop dancing under certain conditions
            if (this.isDancing() && this.shouldStopDancing() && (this.tickCount % 20 == 0 || this.whistleDanceTicks == 0)) {
                this.setDancing(false);
                this.jukeboxPos = null;
            }
        }
    }

    @Override
    protected void handlePanicAnimation() {
        // Trigger panic animation when being attacked or being on fire
        if (!panicked && getLastHurtByMob() != null || isOnFire()) {
            setAnimation(ANIMATION_PANIC);
            panicked = true;
        } else if (panicked && getLastHurtByMob() == null && !isOnFire()) {
            setAnimation(ANIMATION_IDLE);
            panicked = false;
        }
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack stackInHand = player.getItemInHand(hand);
        if (stackInHand.getItem() == ModItems.EMPTY_DUCK_SACK.get()) {
            //? if >= 1.21.11 {
            TagValueOutput duckData = TagValueOutput.createWithoutContext(errorReporter);

            if (saveAsPassenger(duckData)) {
            //?} else {
            /*CompoundTag duckData = this.saveWithoutId(new CompoundTag());

            if (true) {
            *///?}
                ItemHelper.consumeItem(player, stackInHand);

                ItemStack duckSack = new ItemStack(ModItems.DUCK_SACK.get());
                //? if >= 1.21.11 {
                duckSack.set(DataComponents.BUCKET_ENTITY_DATA, CustomData.of(duckData.buildResult()));
                //?} elif >= 1.21.1 {
                /*duckSack.set(DataComponents.BUCKET_ENTITY_DATA, CustomData.of(duckData));
                *///?} else {
                /*CompoundTag sackTag = new CompoundTag();
                sackTag.put("EntityTag", duckData);
                duckSack.setTag(sackTag);
                *///?}

                if (stackInHand.isEmpty()) {
                    player.setItemInHand(hand, duckSack);
                } else if (!player.addItem(duckSack)) {
                    //? if >= 26.3 {
                    player.drop(duckSack, false, Prediction.SERVER_ONLY);
                    //?} else {
                    /*player.drop(duckSack, false);
                    *///?}
                }
                this.level().playSound(null, blockPosition(), ModSoundEvents.DUCK_SACK_USE.get(), SoundSource.NEUTRAL, 1.0F, 1.0F);
            } else {
                LOGGER.error("Could not save duck data to duck sack!");
            }

            discard();
            return InteractionResult.SUCCESS;
        }
        return super.mobInteract(player, hand);
    }

    protected boolean isTamableItem(ItemStack stack) {
        return getTamingIngredient().test(stack);
    }

    @Nullable
    @Override
    public DuckEntity getBreedOffspring(ServerLevel world, AgeableMob entity) {
        //? if >= 1.21.11 {
        DuckEntity duckEntity = ModEntityTypes.getDuck().create(world, EntitySpawnReason.BREEDING);
        //?} else {
        /*DuckEntity duckEntity = ModEntityTypes.getDuck().create(world);
        *///?}
        if (duckEntity != null && entity instanceof DuckEntity duck) {
            if (this.random.nextBoolean()) {
                duckEntity.setVariant(this.getVariant());
            } else {
                duckEntity.setVariant(duck.getVariant());
            }
            duckEntity.setBabyScale(getRandomBabyScale());
            if (this.isTame()) {
                //? if >= 1.21.11 {
            duckEntity.setOwnerReference(this.getOwnerReference());
            //?} else {
            /*duckEntity.setOwnerUUID(this.getOwnerUUID());
            *///?}
                //? if >= 1.21.1 {
                duckEntity.setTame(true, true);
                //?} else {
                /*duckEntity.setTame(true);
                *///?}
            }
        }
        return duckEntity;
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
        AnimationController<DuckEntity> controller = new AnimationController<>("controller", 2, this::predicate);
        //?} else {
        /*AnimationController<DuckEntity> controller = new AnimationController<>(this, "controller", 2, this::predicate);
        *///?}
        controller.setParticleKeyframeHandler(this);
        controllerRegistrar.add(controller);
    }

    @Override
    protected SoundEvent getLayEggSound() {
        return ModSoundEvents.DUCK_LAY_EGG.get();
    }

    @Override
    public Item getEggItem() {
        return ModItems.DUCK_EGG.get();
    }

    @Override
    public boolean dropEggItem(ServerLevel world) {
        //? if >= 1.21.11 {
        return this.dropFromGiftLootTable(world, ModLootTables.DUCK_LAY, this::spawnAtLocation);
        //?} else {
        /*LootTable lootTable = getLootTable(world.getServer(), ModLootTables.DUCK_LAY);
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
            case ANIMATION_CLEAN -> controller.setAnimation(inWater ? SWIM_CLEAN_ANIM : CLEAN_ANIM);
            case ANIMATION_DIVE -> controller.setAnimation(DIVE_ANIM);
            case ANIMATION_DANCE -> controller.setAnimation(DANCE_ANIM);
            case ANIMATION_PANIC -> controller.setAnimation(PANIC_ANIM);
            case ANIMATION_EAT -> controller.setAnimation(EAT_ANIM);
            default -> {
                if (inWater) {
                    controller.setAnimation(isMoving ? SWIM_ANIM : SWIM_IDLE_ANIM);
                } else {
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
    public void playAmbientSound() {
        if (isBaby()) {
            this.playSound(ModSoundEvents.DUCKLING_AMBIENT.get(), 0.3f, getVoicePitch());
            return;
        }
        this.playSound(ModSoundEvents.DUCK_AMBIENT.get(), 0.10f, getVoicePitch());
    }

    @Override
    protected void playHurtSound(DamageSource source) {
        if (isBaby()) {
            this.playSound(ModSoundEvents.DUCKLING_HURT.get(), 0.3f, getVoicePitch() + 0.25F);
            return;
        }
        this.playSound(ModSoundEvents.DUCK_HURT.get(), 0.10f, getVoicePitch() + 0.5F);
    }

    @Nullable
    @Override
    protected SoundEvent getDeathSound() {
        if (isBaby()) {
            return ModSoundEvents.DUCKLING_DEATH.get();
        }
        return ModSoundEvents.DUCK_DEATH.get();
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        this.playSound(ModSoundEvents.DUCK_STEP.get(), 0.15F, 1.0F);
    }

    @Override
    //? if >= 1.21.11 {
    public void handle(KeyFrameEvent<DuckEntity, ParticleKeyframeData> event) {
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

    @Override
    public boolean requiresCustomPersistence() {
        return super.requiresCustomPersistence() || isFromSack;
    }

    public boolean isFromSack() {
        return isFromSack;
    }

    public void setFromSack(boolean fromSack) {
        isFromSack = fromSack;
    }

    @Override
    //? if >= 1.21.11 {
    public ItemStack equipItemIfPossible(ServerLevel world, ItemStack equipment) {
    //?} else {
    /*public ItemStack equipItemIfPossible(ItemStack equipment) {
    *///?}
        EquipmentSlot equipmentSlot = EquipmentSlot.MAINHAND;
        ItemStack itemStack = getMainHandItem();

        if (canHoldItem(equipment)) {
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
        // Tamed duck should not be traded with non-owners
        if (this.isTame() && !this.getMainHandItem().isEmpty() && item.getOwner() != null && !item.getOwner().equals(this.getOwner()))
            return;
        if (item.getOwner() == this) {
            return;
        }
        //? if >= 1.21.11 {
        super.pickUpItem(world, item);
        //?} else {
        /*super.pickUpItem(item);
        *///?}
    }

    @Override
    public boolean canHoldItem(ItemStack stack) {
        if (stack.is(ModTags.ItemTags.COOKED_MEAT) || stack.is(ModTags.ItemTags.RAW_MEAT)) {
            return false;
        }
        ItemStack mainHandStack = getMainHandItem();
        // If the main hand is empty, allow pickup if it's a breeding or fish item
        if (mainHandStack.isEmpty()) {
            return isFood(stack) || isTamableItem(stack);
        }

        // If the entity is tamed and the main hand is not empty, allow pickup if it's a breeding item
        if (this.isTame() && !mainHandStack.isEmpty()) {
            return isFood(stack);
        }

        // If the main hand has a fish item, allow pickup of a breeding item
        return isTamableItem(mainHandStack) && isFood(stack);
    }

    @Override
    public boolean canPickUpLoot() {
        // Duckling shouldn't pick up items
        if (isBaby()) {
            return false;
        }
        return !getMainHandItem().isEmpty() || isHungry();
    }

    public void fishing() {
        MinecraftServer server = this.level().getServer();
        if (!this.level().isClientSide() && server != null) {
            ServerLevel world = (ServerLevel) this.level();
            LootParams lootWorldContext = new LootParams.Builder(world)
                    .withParameter(LootContextParams.ORIGIN, this.position())
                    .withParameter(LootContextParams.TOOL, ItemStack.EMPTY)
                    .withParameter(LootContextParams.THIS_ENTITY, this)
                    .withLuck((float) this.getAttributeValue(Attributes.LUCK))
                    .create(LootContextParamSets.FISHING);
            //? if >= 1.21.1 {
            LootTable lootTable = getLootTable(server, BuiltInLootTables.FISHING);
            //?} else {
            /*LootTable lootTable = server.getLootData().getLootTable(BuiltInLootTables.FISHING);
            *///?}
            List<ItemStack> list = lootTable.getRandomItems(lootWorldContext);
            for (ItemStack stack : list) {
                if (this.isTame() || isTamableItem(stack)) {
                    this.setItemInHand(InteractionHand.MAIN_HAND, stack);
                    this.setItemSlotAndDropWhenKilled(EquipmentSlot.MAINHAND, stack);
                    break;
                }
            }
        }
    }

    @Override
    public boolean tamedFollowOwner() {
        return !Services.CONFIG.duckTamedNotFollow();
    }

    //? if >= 1.21.1 {
    @Override
    public float sanitizeScale(float scale) {
        if (Services.CONFIG.duckBabyRandomSize()) {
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

    private class VibrationUser implements VibrationSystem.User {

        private final PositionSource positionSource = new EntityPositionSource(DuckEntity.this, DuckEntity.this.getEyeHeight());

        @Override
        public int getListenerRadius() {
            return 10;
        }

        @Override
        public PositionSource getPositionSource() {
            return positionSource;
        }

        //? if >= 1.21.1 {
        @Override
        public boolean canReceiveVibration(ServerLevel level, BlockPos pos, Holder<GameEvent> gameEvent, GameEvent.Context context) {
            return !DuckEntity.this.isNoAi();
        }

        @Override
        public void onReceiveVibration(ServerLevel level, BlockPos pos, Holder<GameEvent> gameEvent, @org.jspecify.annotations.Nullable Entity entity, @org.jspecify.annotations.Nullable Entity playerEntity, float distance) {
        }
        //?} else {
        /*@Override
        public boolean canReceiveVibration(ServerLevel level, BlockPos pos, GameEvent gameEvent, GameEvent.Context context) {
            return !DuckEntity.this.isNoAi();
        }

        @Override
        public void onReceiveVibration(ServerLevel level, BlockPos pos, GameEvent gameEvent, @org.jetbrains.annotations.Nullable Entity entity, @org.jetbrains.annotations.Nullable Entity playerEntity, float distance) {
        }
        *///?}

        @Override
        public TagKey<GameEvent> getListenableEvents() {
            return ModGameEventTags.DUCK_CAN_LISTEN;
        }
    }

    private class JukeboxEventListener implements GameEventListener {
        private final PositionSource positionSource;
        private final int range;

        public JukeboxEventListener(PositionSource positionSource, int range) {
            this.positionSource = positionSource;
            this.range = range;
        }

        public PositionSource getListenerSource() {
            return this.positionSource;
        }

        public int getListenerRadius() {
            return this.range;
        }

        //? if >= 1.21.1 {
        public boolean handleGameEvent(ServerLevel level, Holder<GameEvent> event, GameEvent.Context context, Vec3 emitterPos) {
            if (event == GameEvent.JUKEBOX_PLAY) {
                DuckEntity.this.setJukeboxPlaying(BlockPos.containing(emitterPos), true);
                return true;
            } else if (event == GameEvent.JUKEBOX_STOP_PLAY) {
                DuckEntity.this.setJukeboxPlaying(BlockPos.containing(emitterPos), false);
                return true;
            } else {
                return false;
            }
        }
        //?} else {
        /*public boolean handleGameEvent(ServerLevel level, GameEvent event, GameEvent.Context context, Vec3 emitterPos) {
            if (event == GameEvent.JUKEBOX_PLAY) {
                DuckEntity.this.setJukeboxPlaying(BlockPos.containing(emitterPos), true);
                return true;
            } else if (event == GameEvent.JUKEBOX_STOP_PLAY) {
                DuckEntity.this.setJukeboxPlaying(BlockPos.containing(emitterPos), false);
                return true;
            } else {
                return false;
            }
        }
        *///?}
    }

    static class CleanGoal extends Goal {
        private static final int ANIMATION_LENGTH = 32;
        private final DuckEntity duck;
        private int cleanTime;
        private int nextCleanTime;

        public CleanGoal(DuckEntity duck) {
            this.duck = duck;
            this.setFlags(EnumSet.of(Flag.LOOK, Flag.MOVE));
            nextCleanTime = duck.tickCount + (10 * 20 + duck.getRandom().nextInt(10) * 20);
        }

        @Override
        public boolean canUse() {
            // Don't clean if not near player
            if (nextCleanTime > duck.tickCount || duck.getNoActionTime() >= 100 || duck.getAnimation() != DuckEntity.ANIMATION_IDLE) {
                return false;
            }
            return duck.getRandom().nextInt(40) == 0;
        }

        @Override
        public void start() {
            cleanTime = ANIMATION_LENGTH;
            duck.setAnimation(DuckEntity.ANIMATION_CLEAN);
            nextCleanTime = duck.tickCount + (10 * 20 + duck.getRandom().nextInt(10) * 20);
        }

        @Override
        public void stop() {
            duck.setAnimation(DuckEntity.ANIMATION_IDLE);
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

    static class DiveGoal extends Goal {
        private static final int ANIMATION_LENGTH = 32;
        private final DuckEntity duck;
        private int diveTime;
        private int nextDiveTime;

        public DiveGoal(DuckEntity duck) {
            this.duck = duck;
            this.setFlags(EnumSet.of(Flag.LOOK, Flag.MOVE));
            nextDiveTime = duck.tickCount + (8 * 20 + duck.getRandom().nextInt(10) * 20);
        }

        @Override
        public boolean canUse() {
            // Don't dive if not in water
            if (nextDiveTime > duck.tickCount || duck.getNoActionTime() >= 100 || !duck.isInWater() || duck.getAnimation() != DuckEntity.ANIMATION_IDLE) {
                return false;
            }
            return duck.getRandom().nextInt(40) == 0 && duck.getMainHandItem().isEmpty();
        }

        @Override
        public void start() {
            //System.out.printf("[%d:%d] Start diving\n", nextDiveTime, duck.age);
            diveTime = ANIMATION_LENGTH;
            duck.setAnimation(DuckEntity.ANIMATION_DIVE);
            nextDiveTime = duck.tickCount + (8 * 20 + duck.getRandom().nextInt(10) * 20);
        }

        @Override
        public void stop() {
            duck.setAnimation(DuckEntity.ANIMATION_IDLE);
        }

        @Override
        public boolean canContinueToUse() {
            return diveTime >= 0;
        }

        @Override
        public void tick() {
            diveTime--;
            // Play splash sound 10 ticks = 0.5 seconds into the animation
            if (diveTime == 32 - 10) {
                if (duck.getRandom().nextDouble() < Services.CONFIG.duckFishingChange()) {
                    duck.fishing();
                }
                duck.playSound(SoundEvents.GENERIC_SPLASH, 1.0f, 1.0f);
            }
        }
    }

    static class WhistleDanceGoal extends Goal {
        private final DuckEntity duck;

        public WhistleDanceGoal(DuckEntity duck) {
            this.duck = duck;
            this.setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            return duck.whistleDanceTicks > 0 && !duck.isWhistleRecalling() && !duck.isInWater() && !duck.panicked && !duck.isOrderedToSit();
        }

        @Override
        public boolean canContinueToUse() {
            return canUse();
        }

        @Override
        public void start() {
            duck.getNavigation().stop();
            duck.setDancing(true);
        }

        @Override
        public void tick() {
            duck.whistleDanceTicks--;
        }

        @Override
        public void stop() {
            duck.whistleDanceTicks = 0;
            if (duck.shouldStopDancing()) {
                duck.setDancing(false);
                duck.jukeboxPos = null;
            }
        }
    }
}
