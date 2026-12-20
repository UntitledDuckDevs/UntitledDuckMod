package net.untitledduckmod.common.entity;

//? if >= 1.21.11 {
import com.geckolib.animatable.GeoAnimatable;
import com.geckolib.animation.RawAnimation;
import com.geckolib.constant.dataticket.DataTicket;
import com.geckolib.renderer.base.GeoRenderState;
//?} elif >= 1.21.1 {
/*import software.bernie.geckolib.animatable.GeoAnimatable;
import software.bernie.geckolib.animation.RawAnimation;
*///?} else {
/*import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.animation.RawAnimation;
*///?}
import com.mojang.logging.LogUtils;
//? if >= 1.21.1 {
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.component.CustomData;
//?}
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
//? if >= 26.3 {
import net.minecraft.util.Prediction;
//?}
//? if >= 1.21.11 {
import net.minecraft.util.ProblemReporter;
//?}
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.material.Fluid;
//? if >= 1.21.1 {
import net.minecraft.world.level.pathfinder.PathType;
//?} else {
/*import net.minecraft.world.level.pathfinder.BlockPathTypes;
*///?}
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.untitledduckmod.common.entity.ai.navigation.WaterfowlPathNavigation;
//? if >= 1.21.11 {
import net.minecraft.world.level.storage.TagValueOutput;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
//?} else {
/*import net.minecraft.nbt.CompoundTag;
*///?}
import net.minecraft.world.phys.Vec3;
import net.untitledduckmod.common.entity.inv.ListenableSimpleContainer;
import net.untitledduckmod.common.helper.ItemHelper;
import net.untitledduckmod.common.helper.MouthGuiHelper;
import net.untitledduckmod.common.init.ModItems;
import net.untitledduckmod.common.item.SackItem;
import net.untitledduckmod.common.platform.Services;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;

import java.util.List;
import java.util.Objects;

public abstract class WaterfowlEntity extends TamableAnimal implements GeoAnimatable, MouthHoldable {
    //? if >= 1.21.11 {
    protected ProblemReporter errorReporter;
    //?}
    public static final Logger LOGGER = LogUtils.getLogger();

    public static final float BABY_MIN_SCALE = 0.25f;
    public static final float BABY_MAX_SCALE = 0.7f;
    public static final String EGG_LAY_TIME_TAG = "EggLayTime";
    public static final String HELD_FOOD_TICK_TAG = "HeldFoodTick";
    public static final String RANDOM_FORCE_EAT_TICK_TAG = "RandomForceEatTick";
    public static final String MOUTH_ITEM_TAG = "MouthItem";
    public static final String VARIANT_TAG = "Variant";
    public static final String BABY_SCALE_TAG = "BabyScale";
    public static final String IS_FROM_SACK_TAG = "isFromSack";
    public static final float SWIM_SPEED_MULTIPLIER = 3.0f;
    //? if >= 1.21.11 {
    public static final DataTicket<Boolean> LOOKING_AROUND_TICKET = DataTicket.create("look_around", Boolean.class);
    public static final DataTicket<Byte> VARIANT_TICKET = DataTicket.create("waterfowl_variant", Byte.class);
    public static final DataTicket<Float> BABY_SCALE_TICKET = DataTicket.create("waterfowl_baby_scale", Float.class);
    //?}
    protected static final EntityDataAccessor<Byte> VARIANT = SynchedEntityData.defineId(WaterfowlEntity.class, EntityDataSerializers.BYTE);
    protected static final EntityDataAccessor<Float> BABY_SCALE = SynchedEntityData.defineId(WaterfowlEntity.class, EntityDataSerializers.FLOAT);
    protected static final EntityDataAccessor<Byte> ANIMATION = SynchedEntityData.defineId(WaterfowlEntity.class, EntityDataSerializers.BYTE);
    public static final byte ANIMATION_IDLE = 0;
    public static final byte ANIMATION_CLEAN = 1;
    public static final byte ANIMATION_DANCE = 3;
    public static final byte ANIMATION_PANIC = 4;
    public static final byte ANIMATION_EAT = 5;

    protected static final RawAnimation WALK_ANIM = RawAnimation.begin().thenPlay("walk");
    protected static final RawAnimation IDLE_ANIM = RawAnimation.begin().thenPlay("idle");
    protected static final RawAnimation SWIM_ANIM = RawAnimation.begin().thenPlay("swim");
    protected static final RawAnimation SWIM_IDLE_ANIM = RawAnimation.begin().thenPlay("idle_swim");
    protected static final RawAnimation PANIC_ANIM = RawAnimation.begin().thenPlay("panic");
    protected static final RawAnimation FLY_ANIM = RawAnimation.begin().thenPlay("fly");
    protected static final RawAnimation CLEAN_ANIM = RawAnimation.begin().thenPlay("clean").thenPlay("idle");
    protected static final RawAnimation EAT_ANIM = RawAnimation.begin().thenPlay("eat");
    protected static final RawAnimation SIT_ANIM = RawAnimation.begin().thenPlay("sit");

    public final ListenableSimpleContainer mouthInventory = new ListenableSimpleContainer(1);

    protected int maxVariant = 3;
    protected int eggLayTime;
    private int heldFoodTick = 0;
    private int randomForceEatTick = 0;
    public float flap;
    public float flapSpeed;
    public float oFlapSpeed;
    public float oFlap;
    public float flapping = 1.0F;
    private float nextFlap = 1.0F;
    protected boolean panicked = false;
    private int whistleRespondDelayTicks = 0;
    private int whistleRecallTicks = 0;
    private boolean isFromSack = false;
    protected WaterfowlEntity(EntityType<? extends TamableAnimal> entityType, Level world) {
        super(entityType, world);
        eggLayTime = getRandomLayTime();
        //? if >= 1.21.1 {
        this.setPathfindingMalus(PathType.WATER, 0.0f);
        //?} else {
        /*this.setPathfindingMalus(BlockPathTypes.WATER, 0.0f);
        *///?}

        //? if >= 1.21.11 {
        errorReporter = new ProblemReporter.ScopedCollector(() -> entityType.getDescription().toString(), LOGGER);
        //?}

        this.mouthInventory.addChangeListener(inventory -> {
            ItemStack stackInGui = inventory.getItem(0);
            this.setItemSlot(EquipmentSlot.MAINHAND, stackInGui);
        });
    }

    //? if >= 1.21.11 {
    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor world, DifficultyInstance difficulty, EntitySpawnReason spawnReason, @Nullable SpawnGroupData entityData) {
        var babyScale = getRandomBabyScale();
        var variant = getRandomVariant();

        //? if < 26.1.2 {
        /*if (entityData instanceof GeoRenderState geoRenderState) {
            geoRenderState.addGeckolibData(WaterfowlEntity.BABY_SCALE_TICKET, babyScale);
            geoRenderState.addGeckolibData(WaterfowlEntity.VARIANT_TICKET, variant);
            geoRenderState.addGeckolibData(WaterfowlEntity.LOOKING_AROUND_TICKET, lookingAround());
        }
        *///?}
        this.setVariant(variant); // Randomly choose between the two variants
        this.setBabyScale(babyScale);
        return super.finalizeSpawn(world, difficulty, spawnReason, entityData);
    }
    //?} elif >= 1.21.1 {
    /*@Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType spawnReason, @Nullable SpawnGroupData entityData) {
        this.setVariant(getRandomVariant());
        this.setBabyScale(getRandomBabyScale());
        return super.finalizeSpawn(world, difficulty, spawnReason, entityData);
    }
    *///?} else {
    /*@Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType spawnReason, @Nullable SpawnGroupData entityData, @Nullable CompoundTag tag) {
        this.setVariant(getRandomVariant());
        this.setBabyScale(getRandomBabyScale());
        return super.finalizeSpawn(world, difficulty, spawnReason, entityData, tag);
    }
    *///?}

    //? if >= 1.21.1 {
    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(VARIANT, (byte) 0);
        builder.define(ANIMATION, ANIMATION_IDLE);
        builder.define(BABY_SCALE, getRandomBabyScale());
    }
    //?} else {
    /*@Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(VARIANT, (byte) 0);
        this.entityData.define(ANIMATION, ANIMATION_IDLE);
        this.entityData.define(BABY_SCALE, getRandomBabyScale());
    }
    *///?}

    @Override
    //? if >= 1.21.11 {
    public void addAdditionalSaveData(ValueOutput output) {
        super.addAdditionalSaveData(output);
        output.putByte(VARIANT_TAG, getVariant());
        output.putInt(EGG_LAY_TIME_TAG, eggLayTime);
        output.putInt(HELD_FOOD_TICK_TAG, heldFoodTick);
        output.putInt(RANDOM_FORCE_EAT_TICK_TAG, randomForceEatTick);
        output.putFloat(BABY_SCALE_TAG, getBabyScale());
        output.storeNullable(MOUTH_ITEM_TAG, ItemStack.OPTIONAL_CODEC, this.mouthInventory.getItem(0));
        output.putBoolean(IS_FROM_SACK_TAG, isFromSack);
    }
    //?} elif >= 1.21.1 {
    /*public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putByte(VARIANT_TAG, getVariant());
        tag.putInt(EGG_LAY_TIME_TAG, eggLayTime);
        tag.putInt(HELD_FOOD_TICK_TAG, heldFoodTick);
        tag.putInt(RANDOM_FORCE_EAT_TICK_TAG, randomForceEatTick);
        tag.putFloat(BABY_SCALE_TAG, getBabyScale());
        tag.putBoolean(IS_FROM_SACK_TAG, isFromSack);
        tag.put(MOUTH_ITEM_TAG, this.mouthInventory.getItem(0).saveOptional(this.registryAccess()));
    }
    *///?} else {
    /*public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putByte(VARIANT_TAG, getVariant());
        tag.putInt(EGG_LAY_TIME_TAG, eggLayTime);
        tag.putInt(HELD_FOOD_TICK_TAG, heldFoodTick);
        tag.putInt(RANDOM_FORCE_EAT_TICK_TAG, randomForceEatTick);
        tag.putFloat(BABY_SCALE_TAG, getBabyScale());
        tag.putBoolean(IS_FROM_SACK_TAG, isFromSack);
        tag.put(MOUTH_ITEM_TAG, this.mouthInventory.getItem(0).save(new CompoundTag()));
    }
    *///?}

    //? if >= 1.21.11 {
    @Override
    public void readAdditionalSaveData(ValueInput view) {
        super.readAdditionalSaveData(view);
        setVariant(view.getByteOr(VARIANT_TAG, getRandomVariant()));
        setBabyScale(view.getFloatOr(BABY_SCALE_TAG, getRandomBabyScale()));
        this.eggLayTime = view.getIntOr(EGG_LAY_TIME_TAG, getRandomLayTime());
        this.heldFoodTick = view.getIntOr(HELD_FOOD_TICK_TAG, 0);
        this.randomForceEatTick = view.getIntOr(RANDOM_FORCE_EAT_TICK_TAG, generateRandomForceEatTick());
        this.mouthInventory.setItem(0, view.read(MOUTH_ITEM_TAG, ItemStack.OPTIONAL_CODEC).orElse(ItemStack.EMPTY));
        setFromSack(view.getBooleanOr(IS_FROM_SACK_TAG, false));
    }
    //?} elif >= 1.21.1 {
    /*@Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setVariant(tag.contains(VARIANT_TAG) ? tag.getByte(VARIANT_TAG) : getRandomVariant());
        setBabyScale(tag.contains(BABY_SCALE_TAG) ? tag.getFloat(BABY_SCALE_TAG) : getRandomBabyScale());
        this.eggLayTime = tag.contains(EGG_LAY_TIME_TAG) ? tag.getInt(EGG_LAY_TIME_TAG) : getRandomLayTime();
        this.heldFoodTick = tag.getInt(HELD_FOOD_TICK_TAG);
        this.randomForceEatTick = tag.contains(RANDOM_FORCE_EAT_TICK_TAG) ? tag.getInt(RANDOM_FORCE_EAT_TICK_TAG) : generateRandomForceEatTick();
        this.mouthInventory.setItem(0, ItemStack.parseOptional(this.registryAccess(), tag.getCompound(MOUTH_ITEM_TAG)));
        setFromSack(tag.getBoolean(IS_FROM_SACK_TAG));
    }
    *///?} else {
    /*@Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setVariant(tag.contains(VARIANT_TAG) ? tag.getByte(VARIANT_TAG) : getRandomVariant());
        setBabyScale(tag.contains(BABY_SCALE_TAG) ? tag.getFloat(BABY_SCALE_TAG) : getRandomBabyScale());
        this.eggLayTime = tag.contains(EGG_LAY_TIME_TAG) ? tag.getInt(EGG_LAY_TIME_TAG) : getRandomLayTime();
        this.heldFoodTick = tag.getInt(HELD_FOOD_TICK_TAG);
        this.randomForceEatTick = tag.contains(RANDOM_FORCE_EAT_TICK_TAG) ? tag.getInt(RANDOM_FORCE_EAT_TICK_TAG) : generateRandomForceEatTick();
        this.mouthInventory.setItem(0, ItemStack.of(tag.getCompound(MOUTH_ITEM_TAG)));
        setFromSack(tag.getBoolean(IS_FROM_SACK_TAG));
    }
    *///?}

    @Override
    public ListenableSimpleContainer getMouthInventory() {
        return this.mouthInventory;
    }

    @Override
    public Component getDisplayName() {
        return super.getDisplayName();
    }

    @Override
    public void setItemSlot(EquipmentSlot slot, ItemStack stack) {
        super.setItemSlot(slot, stack);
        if (slot == EquipmentSlot.MAINHAND && !ItemStack.matches(this.mouthInventory.getItem(0), stack)) {
            this.mouthInventory.setItem(0, stack);
        }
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
        if (tamed) {
            Objects.requireNonNull(getAttribute(Attributes.MAX_HEALTH)).setBaseValue(20.0);
            setHealth(20.0F);
        } else {
            Objects.requireNonNull(getAttribute(Attributes.MAX_HEALTH)).setBaseValue(7.0);
        }
    }

    //? if >= 1.21.11 {
    @Override
    public boolean causeFallDamage(double fallDistance, float damageMultiplier, DamageSource damageSource) {
        return false;
    }
    //?} else {
    /*@Override
    public boolean causeFallDamage(float fallDistance, float damageMultiplier, DamageSource damageSource) {
        return false;
    }
    *///?}

    @Override
    public void tick() {
        super.tick();
        ItemStack mainHand = getMainHandItem();
        if (isEdibleFood(mainHand)) {
            heldFoodTick++;
            if (randomForceEatTick == 0) {
                randomForceEatTick = generateRandomForceEatTick();
            }
        } else {
            heldFoodTick = 0;
            randomForceEatTick = 0;
        }
    }

    private int generateRandomForceEatTick() {
        int min = Services.CONFIG.forceEatRandomMinTick();
        int max = Services.CONFIG.forceEatRandomMaxTick();
        int actualMin = Math.min(min, max);
        int actualMax = Math.max(min, max);
        return random.nextIntBetweenInclusive(actualMin, actualMax);
    }

    public abstract boolean isEdibleFood(ItemStack stack);

    protected abstract SackItem.Type getSackType();

    public byte getVariant() {
        return entityData.get(VARIANT);
    }

    public void setVariant(byte variant) {
        entityData.set(VARIANT, variant);
    }

    public float getRandomBabyScale() {
        return random.nextFloat() * (BABY_MAX_SCALE - BABY_MIN_SCALE) + BABY_MIN_SCALE;
    }

    public float getBabyScale() {
        return entityData.get(BABY_SCALE);
    }

    //? if < 1.21.11 {
    /*public float getScaleFactor() {
        return isBaby() ? getBabyScale() : 1.0f;
    }
    *///?}

    public void setBabyScale(float scale) {
        entityData.set(BABY_SCALE, scale);
    }

    public byte getRandomVariant() {
        return (byte) random.nextInt(maxVariant);
    }

    public int getRandomLayTime() {
        int min = Services.CONFIG.minEggLayTime();
        int max = Services.CONFIG.maxEggLayTime();
        return random.nextInt(min) + (max - min);
    }

    public byte getAnimation() {
        return entityData.get(ANIMATION);
    }

    public void setAnimation(byte animation) {
        entityData.set(ANIMATION, animation);
    }

    public boolean isHungry() {
        return getHealth() <= getMaxHealth() - 0.5f;
    }

    public void tryEating() {
        assert !this.level().isClientSide();

        ItemStack stack = getMainHandItem();
        stack.shrink(1);
        //? if >= 1.21.11 {
        playSound(SoundEvents.GENERIC_EAT.value(), 0.5F + 0.5F * (float) this.random.nextInt(2), (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F);
        //?} else {
        /*playSound(SoundEvents.GENERIC_EAT, 0.5F + 0.5F * (float) this.random.nextInt(2), (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F);
        *///?}
        if (stack.isEmpty()) {
            setItemInHand(InteractionHand.MAIN_HAND, ItemStack.EMPTY);
        }
        if (isHungry()) {
            //? if >= 1.21.1 {
            FoodProperties food = stack.get(DataComponents.FOOD);
            heal(food != null ? food.nutrition() : Services.CONFIG.foodHealingValue());
            //?} else {
            /*FoodProperties food = stack.getItem().getFoodProperties();
            heal(food != null ? food.getNutrition() : Services.CONFIG.foodHealingValue());
            *///?}
        }
    }

    public boolean lookingAround() {
        return getAnimation() != ANIMATION_CLEAN && getAnimation() != ANIMATION_EAT;
    }

    protected abstract SoundEvent getLayEggSound();

    public abstract Item getEggItem();

    public abstract boolean dropEggItem(ServerLevel world);

    @Override
    public void aiStep() {
        super.aiStep();

        if (this.level() instanceof ServerLevel world) {
            // Lay egg
            if (isAlive() && !isBaby() && --eggLayTime <= 0) {
                if (this.dropEggItem(world)) {
                    this.playSound(this.getLayEggSound(), 1.0F, (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F);
                    this.gameEvent(GameEvent.ENTITY_PLACE);
                }
                this.eggLayTime = getRandomLayTime();
            }

            this.oFlap = this.flap;
            this.oFlapSpeed = this.flapSpeed;
            this.flapSpeed += (this.onGround() ? -1.0F : 4.0F) * 0.3F;
            //? if >= 26.4.1 {
            this.flapSpeed = Math.max(0.0F, Math.min(1.0F, this.flapSpeed));
            //?} else {
            this.flapSpeed = Mth.clamp(this.flapSpeed, 0.0F, 1.0F);
            //?}
            if (!this.onGround() && this.flapping < 1.0F) {
                this.flapping = 1.0F;
            }

            this.flapping *= 0.9F;
            // Slow fall speed when flapping
            Vec3 vec3 = this.getDeltaMovement();
            if (!this.onGround() && vec3.y < (double)0.0F) {
                this.setDeltaMovement(vec3.multiply(1.0F, 0.6, 1.0F));
            }

            this.flap += this.flapping * 2.0F;

            // Trigger panic animation when being attacked or being on fire
            this.handlePanicAnimation();

            if (whistleRespondDelayTicks > 0 && --whistleRespondDelayTicks == 0) {
                playWhistleResponseSound();
            }
            if (whistleRecallTicks > 0) {
                whistleRecallTicks--;
            }
        }

    }

    // Play flapping/fly animation when falling
    protected boolean isFlapping() {
        return this.flyDist > this.nextFlap;
    }

    protected void onFlap() {
        this.nextFlap = this.flyDist + this.flapSpeed / 2.0F;
    }

    protected abstract void handlePanicAnimation();

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack stackInHand = player.getItemInHand(hand);
        SackItem.Type sackType = getSackType();
        if (stackInHand.getItem() == ModItems.EMPTY_SACK.get()) {
            //? if >= 1.21.11 {
            TagValueOutput data = TagValueOutput.createWithoutContext(errorReporter);

            if (saveAsPassenger(data)) {
            //?} else {
            /*CompoundTag data = this.saveWithoutId(new CompoundTag());

            if (true) {
            *///?}
                ItemHelper.consumeItem(player, stackInHand);

                ItemStack sack = new ItemStack(sackType.filledSack.get());
                //? if >= 1.21.11 {
                sack.set(DataComponents.BUCKET_ENTITY_DATA, CustomData.of(data.buildResult()));
                //?} elif >= 1.21.1 {
                /*sack.set(DataComponents.BUCKET_ENTITY_DATA, CustomData.of(data));
                *///?} else {
                /*CompoundTag sackTag = new CompoundTag();
                sackTag.put("EntityTag", data);
                sack.setTag(sackTag);
                *///?}

                if (stackInHand.isEmpty()) {
                    player.setItemInHand(hand, sack);
                } else if (!player.addItem(sack)) {
                    //? if >= 26.3 {
                    player.drop(sack, false, Prediction.SERVER_ONLY);
                    //?} else {
                    /*player.drop(sack, false);
                    *///?}
                }
                this.level().playSound(null, blockPosition(), sackType.useSound.get(), SoundSource.NEUTRAL, 1.0F, 1.0F);
            } else {
                LOGGER.error("Could not save {} data to {} sack!", sackType.id, sackType.id);
            }

            discard();
            return InteractionResult.SUCCESS;
        }

        // TODO: Cleanup
        //? if >= 1.21.11 {
        if (player.isShiftKeyDown() && this.isTame() && this.isOwnedBy(player)) {
            if (!this.level().isClientSide()) {
                MouthGuiHelper.openMouthMenu(player, this);
                return InteractionResult.SUCCESS_SERVER;
            }
            return InteractionResult.SUCCESS;
        }
        //?} else {
        /*if (player.isShiftKeyDown() && this.isTame() && this.isOwnedBy(player)) {
            if (!this.level().isClientSide()) {
                MouthGuiHelper.openMouthMenu(player, this);
            }
            return InteractionResult.SUCCESS;
        }
        *///?}
        ItemStack stack = player.getItemInHand(hand);
        if (this.level().isClientSide() && (!this.isBaby() || !this.isFood(stack))) {
            if (this.isTame() && this.isOwnedBy(player)) {
                return InteractionResult.SUCCESS;
            } else {
                return !isTamableItem(stack) || !(this.getHealth() < this.getMaxHealth()) && this.isTame() ? InteractionResult.PASS : InteractionResult.SUCCESS;
            }
        } else {
            if (isTame() && this.isOwnedBy(player)) {
                if (this.isFood(stack) && this.getHealth() < this.getMaxHealth()) {
                    //? if >= 1.21.1 {
                    FoodProperties food = stack.get(DataComponents.FOOD);
                    this.usePlayerItem(player, hand, stack);
                    heal(food != null ? food.nutrition() : Services.CONFIG.foodHealingValue());
                    //?} else {
                    /*FoodProperties food = stack.getItem().getFoodProperties();
                    ItemHelper.consumeItem(player, stack);
                    heal(food != null ? food.getNutrition() : Services.CONFIG.foodHealingValue());
                    *///?}
                    return InteractionResult.CONSUME;
                }
                InteractionResult actionResult = super.mobInteract(player, hand);
                if ((!actionResult.consumesAction() || this.isBaby())) {
                    this.setOrderedToSit(!this.isOrderedToSit());
                    this.jumping = false;
                    this.navigation.stop();
                    this.setTarget(null);
                    //? if >= 1.21.11 {
                    return InteractionResult.SUCCESS.withoutItem();
                    //?} else {
                    /*return InteractionResult.SUCCESS;
                    *///?}
                }
                return actionResult;
            } else if (tryTaming(player, stack)) {
                ItemHelper.consumeItem(player, stack);
                if (this.random.nextInt(3) == 0) {
                    this.tame(player);
                    this.navigation.stop();
                    this.setTarget(null);
                    this.setOrderedToSit(true);
                    this.level().broadcastEntityEvent(this, EntityEvent.TAMING_SUCCEEDED);
                } else {
                    this.level().broadcastEntityEvent(this, EntityEvent.TAMING_FAILED);
                }
                //? if >= 1.21.11 {
                return InteractionResult.SUCCESS_SERVER;
                //?} else {
                /*return InteractionResult.SUCCESS;
                *///?}
            } else {
                return super.mobInteract(player, hand);
            }
        }
    }

    protected boolean tryTaming(Player player, ItemStack stack) {
        return this.isTamable(player, stack);
    }

    protected abstract boolean isTamableItem(ItemStack stack);

    protected boolean isTamable(Player player, ItemStack stack) {
        return this.isTamableItem(stack) && !this.isTame();
    }

    @Override
    protected PathNavigation createNavigation(Level world) {
        return new WaterfowlPathNavigation(this, world);
    }

    @Override
    //? if >= 26.4.1 {
    /*protected void jumpInLiquid(List<Holder<Fluid>> fluids) {
    *///?} else {
    protected void jumpInLiquid(TagKey<Fluid> fluid) {
    //?}
        // This bypasses forge modifying jump depending on swim speed
        if (this.getNavigation().canFloat()) {
            this.setDeltaMovement(this.getDeltaMovement().add(0.0D, 0.03999999910593033D, 0.0D));
        } else {
            this.setDeltaMovement(this.getDeltaMovement().add(0.0D, 0.3D, 0.0D));
        }
    }

    @Override
    public boolean checkSpawnObstruction(LevelReader world) {
        return world.isUnobstructed(this);
    }

    private boolean isFriendlyAttacker(Entity attacker) {
        if (attacker == null || attacker == this) {
            return false;
        }
		if (this.isTame() && attacker instanceof OwnableEntity ownable) {
			//? if >= 1.21.11 {
			EntityReference<LivingEntity> myOwner = this.getOwnerReference();
			EntityReference<LivingEntity> otherOwner = ownable.getOwnerReference();
			return myOwner != null && otherOwner != null
					&& Objects.equals(myOwner.getUUID(), otherOwner.getUUID());
			//?} else {
            /*return this.getOwnerUUID() != null
                    && Objects.equals(this.getOwnerUUID(), ownable.getOwnerUUID());
            *///?}
		}
        return super.isAlliedTo(attacker);
    }

    //? if >= 1.21.11 {
    @Override
    public boolean hurtServer(ServerLevel world, DamageSource source, float amount) {
        Entity attacker = source.getEntity();
        if (this.isFriendlyAttacker(attacker)) {
            return false;
        }
        if (this.isInvulnerableTo(world, source)) {
            return false;
        } else {
            this.setOrderedToSit(false);
            return super.hurtServer(world, source, amount);
        }
    }
    //?} else {
    /*@Override
    public boolean hurt(DamageSource source, float amount) {
        Entity attacker = source.getEntity();
        if (this.isFriendlyAttacker(attacker)) {
            return false;
        }
        if (this.isInvulnerableTo(source)) {
            return false;
        } else {
            this.setOrderedToSit(false);
            return super.hurt(source, amount);
        }
    }
    *///?}

    @Override
    public double getFluidJumpThreshold() {
        return this.isBaby() ? 0.1D : 0.2D;
    }

    public int getEggLayTime() {
        return this.eggLayTime;
    }

    public int getHeldFoodTick() {
        return this.heldFoodTick;
    }

    public int getRandomForceEatTick() {
        return randomForceEatTick;
    }

    public boolean tamedFollowOwner() {
        return true;
    }

    public void scheduleWhistleResponse(int delayTicks) {
        this.whistleRespondDelayTicks = Math.max(1, delayTicks);
    }

    protected void clearWhistleResponse() {
        this.whistleRespondDelayTicks = 0;
    }

    public void toggleWhistleSit(Player owner) {
        if (!this.isTame() || !this.isOwnedBy(owner)) {
            return;
        }
        this.setOrderedToSit(!this.isOrderedToSit());
        this.jumping = false;
        this.navigation.stop();
        this.setTarget(null);
        stopWhistleRecall();
        clearWhistleResponse();
    }

    protected void playWhistleResponseSound() {
        this.playAmbientSound();
    }

    public void recallFromWhistle() {
        if (this.isOrderedToSit()) {
            this.setOrderedToSit(false);
        }
        LivingEntity owner = this.getOwner();
        boolean farFromOwner = owner != null && this.distanceToSqr(owner) > 36.0D;
        if (this.isInWater() || farFromOwner) {
            this.whistleRecallTicks = 120;
        }
    }

    public boolean isWhistleRecalling() {
        return this.whistleRecallTicks > 0;
    }

    public void stopWhistleRecall() {
        this.whistleRecallTicks = 0;
    }

    public void onWhistleRecallFinished() {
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


}
