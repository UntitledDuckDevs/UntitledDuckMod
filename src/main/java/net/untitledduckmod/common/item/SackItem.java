package net.untitledduckmod.common.item;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
//? if >= 1.21.1 {
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.component.CustomData;
//?}
import net.minecraft.nbt.CompoundTag;
//? if < 1.21.11 {
/*import net.minecraft.nbt.NbtUtils;
*///?}
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.util.Mth;
//? if >= 1.21.11 {
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.level.storage.TagValueInput;
//?} else {
/*import net.minecraft.world.InteractionResultHolder;
*///?}
//? if >= 26.2 {
import net.minecraft.world.entity.EntitySpawnRequest;
//?}
//? if >= 26.3 {
import net.minecraft.util.Prediction;
import net.minecraft.world.item.component.SwingAnimation;
//?}
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.untitledduckmod.common.entity.DuckEntity;
import net.untitledduckmod.common.entity.GooseEntity;
import net.untitledduckmod.common.entity.WaterfowlEntity;
import net.untitledduckmod.common.helper.ItemHelper;
import net.untitledduckmod.common.helper.NbtHelper;
import net.untitledduckmod.common.init.ModEntityTypes;
import net.untitledduckmod.common.init.ModItems;
import net.untitledduckmod.common.init.ModSoundEvents;

import java.util.Optional;
import java.util.function.Supplier;

public class SackItem extends Item {
    public enum Type {
        DUCK("duck", () -> ModItems.DUCK_SACK.get(),
                () -> ModEntityTypes.getDuck(), () -> ModSoundEvents.DUCK_SACK_USE.get(), DuckEntity.class),
        GOOSE("goose", () -> ModItems.GOOSE_SACK.get(),
                () -> ModEntityTypes.getGoose(), () -> ModSoundEvents.GOOSE_SACK_USE.get(), GooseEntity.class);

        public final String id;
        public final Supplier<Item> filledSack;
        public final Supplier<EntityType<?>> entityType;
        public final Supplier<SoundEvent> useSound;
        public final Class<? extends WaterfowlEntity> entityClass;

        Type(String id, Supplier<Item> filledSack, Supplier<EntityType<?>> entityType,
             Supplier<SoundEvent> useSound, Class<? extends WaterfowlEntity> entityClass) {
            this.id = id;
            this.filledSack = filledSack;
            this.entityType = entityType;
            this.useSound = useSound;
            this.entityClass = entityClass;
        }
    }

    private final Type type;

    public SackItem(Properties properties, Type type) {
        super(properties);
        this.type = type;
    }

    @Override
    public Optional<TooltipComponent> getTooltipImage(ItemStack stack) {
        CompoundTag itemData = sackData(stack);
        if (itemData.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(new SackTooltipComponent(type, itemData, getName(stack).getString()));
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level world = context.getLevel();
        if (!world.isClientSide()) {
            BlockPos pos = context.getClickedPos();
            BlockState blockState = world.getBlockState(pos);
            Player user = context.getPlayer();
            Direction blockSide = context.getClickedFace();
            InteractionHand hand = context.getHand();
            ItemStack stack = context.getItemInHand();

            if (user != null) {
                //? if >= 26.3 {
                user.swing(hand, SwingAnimation.DEFAULT, false);
                //?} else {
                /*user.swing(hand);
                *///?}

                BlockPos placePos = blockState.getCollisionShape(world, pos).isEmpty() ? pos : pos.relative(blockSide);
                if (placeCreature((ServerLevel) world, placePos, sackData(stack))) {
                    ItemStack emptySack = onSackUsed(world, user, pos, stack);
                    if (stack.isEmpty()) {
                        user.setItemInHand(hand, emptySack);
                    } else if (!ItemHelper.hasInfiniteMaterials(user) && !user.addItem(emptySack)) {
                        dropItem(user, emptySack);
                    }
                    return InteractionResult.CONSUME;
                }
            }
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    //? if >= 1.21.11 {
    public InteractionResult use(Level world, Player user, InteractionHand hand) {
    //?} else {
    /*public InteractionResultHolder<ItemStack> use(Level world, Player user, InteractionHand hand) {
    *///?}
        ItemStack stack = user.getItemInHand(hand);
        BlockHitResult blockHitResult = getPlayerPOVHitResult(world, user, ClipContext.Fluid.SOURCE_ONLY);
        if (blockHitResult.getType() != HitResult.Type.BLOCK) {
            return passResult(stack);
        } else if (!(world instanceof ServerLevel)) {
            return successResult(stack);
        }

        BlockPos pos = blockHitResult.getBlockPos();
        if (!(world.getBlockState(pos).getBlock() instanceof LiquidBlock)) {
            return passResult(stack);
        } else if (!world.mayInteract(user, pos) || !user.mayUseItemAt(pos, blockHitResult.getDirection(), stack)) {
            return failResult(stack);
        }

        if (placeCreature((ServerLevel) world, pos, sackData(stack))) {
            ItemStack emptySack = onSackUsed(world, user, pos, stack);
            if (stack.isEmpty()) {
                return transformedResult(emptySack);
            } else if (!ItemHelper.hasInfiniteMaterials(user) && !user.addItem(emptySack)) {
                dropItem(user, emptySack);
            }
            return consumeResult(stack);
        }
        return passResult(stack);
    }

    private ItemStack onSackUsed(Level world, Player user, BlockPos pos, ItemStack stack) {
        user.awardStat(Stats.ITEM_USED.get(this));
        world.gameEvent(user, GameEvent.ENTITY_PLACE, pos);
        world.playSound(user, pos, type.useSound.get(), SoundSource.NEUTRAL, 1.0F, 1.0F);
        ItemHelper.consumeItem(user, stack);
        return new ItemStack(ModItems.EMPTY_SACK.get());
    }

    private static void dropItem(Player user, ItemStack stack) {
        //? if >= 26.3 {
        user.drop(stack, false, Prediction.SERVER_ONLY);
        //?} else {
        /*user.drop(stack, false);
        *///?}
    }

    private static CompoundTag sackData(ItemStack stack) {
        //? if >= 1.21.1 {
        return stack.getOrDefault(DataComponents.BUCKET_ENTITY_DATA, CustomData.EMPTY).copyTag();
        //?} else {
        /*CompoundTag tag = stack.getTag();
        return tag != null ? tag.getCompound("EntityTag") : new CompoundTag();
        *///?}
    }

    private boolean placeCreature(ServerLevel world, BlockPos pos, CompoundTag itemData) {
        CompoundTag entityData = itemData.copy();
        // Remove uuid when there already is a creature with same uuid.
        // This makes it possible to use the sack in creative, cloning every tag except the uuid.
        //? if >= 1.21.11 {
        if (NbtHelper.containsUuid(entityData, Entity.TAG_UUID) && world.getEntity(NbtHelper.getUuid(entityData, Entity.TAG_UUID)) != null) {
            entityData.remove("UUID");
        }
        //?} else {
        /*if (entityData.contains("UUID") && world.getEntity(NbtUtils.loadUUID(entityData.get("UUID"))) != null) {
            entityData.remove("UUID");
        }
        *///?}

        var entityType = EntityType.getKey(type.entityType.get()).toString();

        // This makes it possible to use the sack with an empty nbt
        if (!entityData.contains("id")) {
            entityData.putString("id", entityType);
        }

        Optional<Entity> optional;
        //? if >= 1.21.11 {
        try (var errorReporter = new ProblemReporter.ScopedCollector(() -> entityType, WaterfowlEntity.LOGGER)) {
            var nbtReadView = TagValueInput.create(errorReporter, world.registryAccess(), entityData);
            //? if >= 26.2 {
            optional = EntityType.create(nbtReadView, world, new EntitySpawnRequest(EntitySpawnReason.BUCKET, false));
            //?} else {
            /*optional = EntityType.create(nbtReadView, world, EntitySpawnReason.BUCKET);
            *///?}
        }
        //?} else {
        /*optional = EntityType.create(entityData, world);
        *///?}

        if (optional.isPresent() && type.entityClass.isInstance(optional.get())) {
            WaterfowlEntity waterfowl = (WaterfowlEntity) optional.get();
            waterfowl.setFromSack(true);
            //? if >= 1.21.11 {
            waterfowl.snapTo(
            //?} else {
            /*waterfowl.moveTo(
            *///?}
                    (double) pos.getX() + 0.5D, (double) pos.getY() + 0.4D, (double) pos.getZ() + 0.5D,
                    Mth.wrapDegrees(world.getRandom().nextFloat() * 360.0F), 0.0F
            );
            waterfowl.playAmbientSound();
            world.addFreshEntityWithPassengers(waterfowl);
            return true;
        }

        return false;
    }

    @Override
    public Component getName(ItemStack stack) {
        //? if >= 1.21.1 {
        if (stack.has(DataComponents.BUCKET_ENTITY_DATA)) {
            CompoundTag itemData = sackData(stack);
        //?} else {
        /*if (stack.hasTag()) {
            CompoundTag itemData = sackData(stack);
        *///?}
            if (itemData.contains("CustomName")) {
                //? if >= 1.21.11 {
                Component waterfowlName = Component.literal(itemData.getString("CustomName").orElse(type.id));
                //?} elif >= 1.21.1 {
                /*Component waterfowlName = Component.literal(itemData.getString("CustomName"));
                *///?} else {
                /*Component waterfowlName = Component.Serializer.fromJson(itemData.getString("CustomName"));
                *///?}
                return Component.translatable("item.untitledduckmod." + type.id + "_sack.named", waterfowlName);
            }
        }
        return super.getName(stack);
    }

    //? if >= 1.21.11 {
    private static InteractionResult passResult(ItemStack stack) { return InteractionResult.PASS; }
    private static InteractionResult successResult(ItemStack stack) { return InteractionResult.SUCCESS; }
    private static InteractionResult failResult(ItemStack stack) { return InteractionResult.FAIL; }
    private static InteractionResult consumeResult(ItemStack stack) { return InteractionResult.CONSUME; }
    private static InteractionResult transformedResult(ItemStack emptySack) { return InteractionResult.CONSUME.heldItemTransformedTo(emptySack); }
    //?} else {
    /*private static InteractionResultHolder<ItemStack> passResult(ItemStack stack) { return InteractionResultHolder.pass(stack); }
    private static InteractionResultHolder<ItemStack> successResult(ItemStack stack) { return InteractionResultHolder.success(stack); }
    private static InteractionResultHolder<ItemStack> failResult(ItemStack stack) { return InteractionResultHolder.fail(stack); }
    private static InteractionResultHolder<ItemStack> consumeResult(ItemStack stack) { return InteractionResultHolder.consume(stack); }
    private static InteractionResultHolder<ItemStack> transformedResult(ItemStack emptySack) { return new InteractionResultHolder<>(InteractionResult.SUCCESS, emptySack); }
    *///?}
}
