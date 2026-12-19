package net.untitledduckmod.client.tooltip;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
//? if >= 1.21.11 {
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.level.storage.TagValueInput;
//?}
//? if >= 26.2 {
import net.minecraft.world.entity.EntitySpawnRequest;
//?}
import org.joml.Quaternionf;
import org.joml.Vector3f;
import net.untitledduckmod.common.entity.DuckEntity;
import net.untitledduckmod.common.entity.GooseEntity;
import net.untitledduckmod.common.entity.WaterfowlEntity;
import net.untitledduckmod.common.item.SackTooltipComponent;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

public class SackClientTooltipComponent implements ClientTooltipComponent {
    private static final int WIDTH = 40;
    private static final int HEIGHT = 40;
    private static final int SCALE = 27;
    private static final int DUCK_SCALE = 34;
    private static final int CACHE_SIZE = 32;
    private static final Map<SackTooltipComponent, WaterfowlEntity> PREVIEW_CACHE = new LinkedHashMap<>(16, 0.75F, true) {
        @Override
        protected boolean removeEldestEntry(Map.Entry<SackTooltipComponent, WaterfowlEntity> eldest) {
            return size() > CACHE_SIZE;
        }
    };

    private static Level cachedLevel;
    private final SackTooltipComponent data;

    public SackClientTooltipComponent(SackTooltipComponent data) {
        this.data = data;
    }

    @Override
    public int getWidth(Font font) {
        return Math.max(WIDTH, font.width(data.title()));
    }

    //? if >= 1.21.11 {
    @Override
    public int getHeight(Font font) {
        return HEIGHT;
    }

    @Override
    public void extractImage(Font font, int x, int y, int width, int height, GuiGraphicsExtractor graphics) {
        renderPreview(graphics, x, y, width, HEIGHT);
    }
    //?} else {
    /*@Override
    public int getHeight() {
        return HEIGHT;
    }

    @Override
    public void renderImage(Font font, int x, int y, GuiGraphicsExtractor graphics) {
        renderPreview(graphics, x, y, getWidth(font), HEIGHT);
    }
    *///?}

    private void renderPreview(GuiGraphicsExtractor graphics, int x, int y, int width, int height) {
        WaterfowlEntity entity = getPreview();
        if (entity == null) return;

        entity.tickCount = (int) entity.level().getGameTime();
        float yaw = (System.currentTimeMillis() % 8000L) * 360.0F / 8000.0F;
        float pitch = -20.0F * (float) Math.PI / 180.0F;
        Quaternionf rotation = new Quaternionf().rotateZ((float) Math.PI);
        Quaternionf camera = new Quaternionf().rotateX(pitch);
        rotation.mul(camera);

        //? if >= 1.21.11 {
        renderStatePreview(graphics, entity, x, y, width, height, yaw, rotation, camera);
        //?} else {
        /*float bodyRot = 180.0F + yaw;
        entity.yBodyRot = bodyRot;
        entity.yBodyRotO = bodyRot;
        entity.setYRot(bodyRot);
        entity.yHeadRot = bodyRot;
        entity.yHeadRotO = bodyRot;
        entity.setXRot(0.0F);
        entity.xRotO = 0.0F;
        Vector3f offset = new Vector3f(0.0F, entity.getBbHeight() / 2.0F + 0.0625F * entity.getScale() - getSittingLift(entity) * entity.getScale(), 0.0F);
        InventoryScreen.renderEntityInInventory(graphics, x + width / 2.0F, y + height / 2.0F, previewScale(entity) / entity.getScale(), offset, rotation, camera, entity);
        *///?}
    }

    //? if >= 1.21.11 {
    private static void renderStatePreview(GuiGraphicsExtractor graphics, WaterfowlEntity entity, int x, int y, int width, int height, float yaw,
                                           Quaternionf rotation, Quaternionf camera) {
        EntityRenderState state = Minecraft.getInstance().getEntityRenderDispatcher().getRenderer(entity).createRenderState(entity, 1.0F);
        state.lightCoords = 15728880;
        state.shadowPieces.clear();
        state.outlineColor = 0;

        if (state instanceof LivingEntityRenderState living) {
            living.bodyRot = 180.0F + yaw;
            living.yRot = 0.0F;
            living.xRot = 0.0F;
            float scale = living.scale;
            if (scale > 0.0F && scale != 1.0F) {
                living.boundingBoxWidth /= scale;
                living.boundingBoxHeight /= scale;
                //? if >= 26.4.1 {
                /*living.eyeHeight /= scale;
                *///?}
                living.scale = 1.0F;
            }
        }

        Vector3f offset = new Vector3f(0.0F, state.boundingBoxHeight / 2.0F + 0.0625F - getSittingLift(entity), 0.0F);
        graphics.entity(state, previewScale(entity), offset, rotation, camera, x, y, x + width, y + height);
    }
    //?}

    private static float previewScale(WaterfowlEntity entity) {
        return entity instanceof DuckEntity ? DUCK_SCALE : SCALE;
    }

    private static float getSittingLift(WaterfowlEntity entity) {
        if (!entity.isInSittingPose()) return 0.0F;
        return (entity instanceof GooseEntity ? 3.7F : 1.875F) / 16.0F;
    }

    private WaterfowlEntity getPreview() {
        Level level = Minecraft.getInstance().level;
        if (level == null) {
            PREVIEW_CACHE.clear();
            cachedLevel = null;
            return null;
        }
        if (cachedLevel != level) {
            PREVIEW_CACHE.clear();
            cachedLevel = level;
        }
        if (PREVIEW_CACHE.containsKey(data)) {
            return PREVIEW_CACHE.get(data);
        }

        WaterfowlEntity preview = createPreview(level);
        PREVIEW_CACHE.put(data, preview);
        return preview;
    }

    private WaterfowlEntity createPreview(Level level) {
        CompoundTag entityData = data.data().copy();
        if (!entityData.contains("id")) {
            entityData.putString("id", EntityType.getKey(data.type().entityType.get()).toString());
        }

        try {
            Optional<Entity> optional;
            //? if >= 1.21.11 {
            try (var errorReporter = new ProblemReporter.ScopedCollector(() -> "Sack tooltip preview", WaterfowlEntity.LOGGER)) {
                var nbtReadView = TagValueInput.create(errorReporter, level.registryAccess(), entityData);
                optional = EntityType.create(nbtReadView, level, new EntitySpawnRequest(EntitySpawnReason.BUCKET, false));
            }
            //?} else {
            /*optional = EntityType.create(entityData, level);
            *///?}

            if (optional.isEmpty() || !data.type().entityClass.isInstance(optional.get())) {
                return null;
            }

            WaterfowlEntity waterfowl = (WaterfowlEntity) optional.get();
            //? if >= 26.2 {
            waterfowl.setId(Integer.MAX_VALUE);
            //?}
            return waterfowl;
        } catch (RuntimeException e) {
            WaterfowlEntity.LOGGER.warn("Failed to create a sack tooltip preview", e);
            return null;
        }
    }
}
