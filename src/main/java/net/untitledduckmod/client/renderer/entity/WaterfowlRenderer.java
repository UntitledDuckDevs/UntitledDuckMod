package net.untitledduckmod.client.renderer.entity;

//? if >= 1.21.11 {

import com.geckolib.cache.model.GeoBone;
import com.geckolib.renderer.GeoEntityRenderer;
import com.geckolib.renderer.base.BoneSnapshots;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.renderer.base.RenderPassInfo;
import com.geckolib.renderer.layer.builtin.ItemInHandGeoLayer;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShieldItem;
import net.untitledduckmod.client.model.WaterfowlModel;
import net.untitledduckmod.common.entity.WaterfowlEntity;
import net.untitledduckmod.common.init.ModEntityTypes;

//? if >= 26.1.2 {
import com.geckolib.util.RenderUtil;

import static com.geckolib.constant.DefaultAnimations.hardcodedHeadRotation;
//?} else {
/*import com.geckolib.constant.DataTickets;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.util.Mth;
*///?}

public class WaterfowlRenderer<T extends WaterfowlEntity, R extends LivingEntityRenderState & GeoRenderState> extends GeoEntityRenderer<T, R> {
    private static final float ADULT_SHADOW_RADIUS = 0.3f;

    public WaterfowlRenderer(WaterfowlModel<T> model, EntityRendererProvider.Context context) {
        super(context, model);
        this.shadowRadius = ADULT_SHADOW_RADIUS;
        //? if >= 26.1.2 {
        withRenderLayer(new ItemInHandGeoLayer<>(context, this, "beak", "beak") {
            protected RenderData renderDataForHand(String boneName, HumanoidArm arm, T animatable, R renderState) {
                final HumanoidArm mainHandArm = animatable.getMainArm() == HumanoidArm.LEFT ? HumanoidArm.LEFT : HumanoidArm.RIGHT;
                final EquipmentSlot slot = arm == mainHandArm ? EquipmentSlot.MAINHAND : EquipmentSlot.OFFHAND;
                final ItemDisplayContext context = switch (slot) {
                    case MAINHAND -> ItemDisplayContext.GROUND;
                    default -> ItemDisplayContext.NONE;
                };
                final ItemStack stack = animatable.getItemBySlot(slot);

                if (stack.getItem() instanceof ShieldItem)
                    renderState.addGeckolibData((slot == EquipmentSlot.MAINHAND ? MAINHAND_SHIELD : OFFHAND_SHIELD), true);

                return RenderData.item(boneName, context, RenderUtil.createRenderStateForItem(stack, this.itemModelResolver, context, animatable));
            }
            @Override
            protected void submitItemStackRender(PoseStack poseStack, GeoBone bone, ItemStackRenderState stackRenderState, ItemDisplayContext displayContext, R renderState, SubmitNodeCollector renderTasks, int packedLight) {
                if (displayContext == ItemDisplayContext.GROUND) {
                    poseStack.pushPose();
                    if (renderState.entityType == ModEntityTypes.getDuck()) {
                        rotateItemX(poseStack);
                        poseStack.translate(-0.1f, 0.0f, 0.0f);
                        rotateItemZ(poseStack);
                    } else if (renderState.entityType == ModEntityTypes.getGoose()) {
                        rotateItemX(poseStack);
                        poseStack.translate(0.16f, 0.03f, 0.00f);
                        rotateItemZ(poseStack);
                    }
                    poseStack.scale(0.7f, 0.7f, 0.7f);

                    stackRenderState.submit(poseStack, renderTasks, packedLight, OverlayTexture.NO_OVERLAY, renderState.outlineColor);
                    poseStack.popPose();
                }
            }
        });
        //?} else {
        /*withRenderLayer(new ItemInHandGeoLayer<>(this, "beak", "beak") {
            @Override
            protected void submitItemStackRender(PoseStack poseStack, GeoBone bone, ItemStack stack, ItemDisplayContext displayContext, R renderState, SubmitNodeCollector renderTasks,
                                                 CameraRenderState cameraState, int packedLight, int packedOverlay, int renderColor) {
                if (displayContext == ItemDisplayContext.THIRD_PERSON_RIGHT_HAND) {
                    poseStack.pushPose();
                    if (renderState.entityType == ModEntityTypes.getDuck()) {
                        poseStack.mulPose(Axis.XN.rotationDegrees(90f));
                        poseStack.translate(-0.1f, 0.0f, 0.0f);
                        poseStack.mulPose(Axis.ZN.rotationDegrees(45f));
                    } else if (renderState.entityType == ModEntityTypes.getGoose()) {
                        poseStack.mulPose(Axis.XN.rotationDegrees(90f));
                        poseStack.translate(0.16f, 0.03f, 0.00f);
                        poseStack.mulPose(Axis.ZN.rotationDegrees(45f));
                    }
                    poseStack.scale(0.7f, 0.7f, 0.7f);
                    final ItemStackRenderState stackRenderState = new ItemStackRenderState();
                    final Minecraft mc = Minecraft.getInstance();

                    mc.getItemModelResolver().updateForTopItem(stackRenderState, stack, ItemDisplayContext.GROUND, mc.level, null, (int) (long) renderState.getOrDefaultGeckolibData(DataTickets.ANIMATABLE_INSTANCE_ID, 0L) + displayContext.ordinal());
                    stackRenderState.submit(poseStack, renderTasks, packedLight, OverlayTexture.NO_OVERLAY, renderState.outlineColor);
                    poseStack.popPose();
                }
            }
        });
        *///?}
    }

    private static void rotateItemX(PoseStack poseStack) {
        //? if >= 26.3 {
        poseStack.rotateDegrees(Axis.XN, 90f);
        //?} else {
        /*poseStack.mulPose(Axis.XN.rotationDegrees(90f));
        *///?}
    }

    private static void rotateItemZ(PoseStack poseStack) {
        //? if >= 26.3 {
        poseStack.rotateDegrees(Axis.ZN, 45f);
        //?} else {
        /*poseStack.mulPose(Axis.ZN.rotationDegrees(45f));
        *///?}
    }

    @Override
    protected float getShadowRadius(R state) {
        return super.getShadowRadius(state) * state.ageScale;
    }

    @Override
    public void addRenderData(T animatable, Void relatedObject, R renderState, float partialTick) {
        // set the variant in the render state
        renderState.addGeckolibData(WaterfowlEntity.VARIANT_TICKET, animatable.getVariant());
        renderState.addGeckolibData(WaterfowlEntity.BABY_SCALE_TICKET, animatable.getBabyScale());
        //? if >= 26.1.2 {
        renderState.addGeckolibData(WaterfowlEntity.LOOKING_AROUND_TICKET, animatable.lookingAround());
        //?}
    }

    @Override
    public void scaleModelForRender(RenderPassInfo<R> renderState, float widthScale, float heightScale) {
        // set the entity scale for rendering (this replaces the need to change the scale in preRender)
        float modelScale = renderState.renderState().ageScale;

        this.withScale(modelScale);

        super.scaleModelForRender(renderState, widthScale, heightScale);
    }

    @Override
    public void adjustModelBonesForRender(RenderPassInfo<R> renderPassInfo, BoneSnapshots snapshots) {
        //? if >= 26.1.2 {
        super.adjustModelBonesForRender(renderPassInfo, snapshots);
        R animationState = renderPassInfo.renderState();
        boolean lookingAround = animationState.getOrDefaultGeckolibData(WaterfowlEntity.LOOKING_AROUND_TICKET, false);
        if (lookingAround) {
            hardcodedHeadRotation(renderPassInfo, snapshots, "head");
        }
        //?} else {
        /*snapshots.get("head").ifPresent(head -> {
            R animationState = renderPassInfo.renderState();
            boolean lookingAround = animationState.getGeckolibData(WaterfowlEntity.LOOKING_AROUND_TICKET);

            if (lookingAround) {
                head.setRotX(animationState.xRot * Mth.DEG_TO_RAD);
                head.setRotY(animationState.yRot * Mth.DEG_TO_RAD);
            }
        });
        *///?}
    }

}

//?} else {

/*import com.geckolib.cache.object.BakedGeoModel;
import com.geckolib.cache.object.GeoBone;
import com.geckolib.model.GeoModel;
import com.geckolib.renderer.GeoEntityRenderer;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.untitledduckmod.common.entity.DuckEntity;
import net.untitledduckmod.common.entity.GooseEntity;
import net.untitledduckmod.common.entity.WaterfowlEntity;
import org.jetbrains.annotations.Nullable;

public class WaterfowlRenderer<T extends WaterfowlEntity> extends GeoEntityRenderer<T> {

    private static final float ADULT_SHADOW_RADIUS = 0.3f;

    private final ItemInHandRenderer heldItemRenderer;

    public WaterfowlRenderer(EntityRendererProvider.Context renderManager, GeoModel<T> model) {
        super(renderManager, model);
        this.shadowRadius = ADULT_SHADOW_RADIUS;
        this.heldItemRenderer = renderManager.getItemInHandRenderer();
    }

    //? if >= 1.21.1 {
    @Override
    protected float getShadowRadius(T animatable) {
        return super.getShadowRadius(animatable) * animatable.getScaleFactor();
    }
    //?}

    private void applyScale(T animatable) {
        float modelScale = animatable.getScaleFactor();
        //? if < 1.21.1 {
        this.shadowRadius = ADULT_SHADOW_RADIUS * modelScale;
        //?}
        this.withScale(modelScale);
    }

    private void renderHeldItem(PoseStack poseStack, T animatable, GeoBone bone, MultiBufferSource bufferSource, int packedLight) {
        ItemStack mainHand = animatable.getMainHandItem();
        if (!"beak".equals(bone.getName()) || mainHand.isEmpty()) {
            return;
        }

        poseStack.pushPose();
        if (animatable instanceof DuckEntity) {
            poseStack.translate(-0.05, 0.50, -0.30);
        } else if (animatable instanceof GooseEntity) {
            poseStack.translate(0.15, 1.15, -0.40);
            if (mainHand.getItem() instanceof BlockItem) {
                poseStack.translate(-0.15, 0, 0.0);
            }
        }

        poseStack.mulPose(Axis.XP.rotationDegrees(-90f));
        poseStack.mulPose(Axis.ZP.rotationDegrees(-45f));
        poseStack.scale(0.7f, 0.7f, 0.7f);

        heldItemRenderer.renderItem(animatable, mainHand, ItemDisplayContext.GROUND, false, poseStack, bufferSource, packedLight);
        poseStack.popPose();
    }

    //? if >= 1.21.1 {
    @Override
    public void preRender(PoseStack poseStack, T animatable, BakedGeoModel model, @Nullable MultiBufferSource bufferSource, @Nullable VertexConsumer buffer, boolean isReRender, float partialTick, int packedLight, int packedOverlay, int colour) {
        this.applyScale(animatable);
        super.preRender(poseStack, animatable, model, bufferSource, buffer, isReRender, partialTick, packedLight, packedOverlay, colour);
    }
    //?} else {
    @Override
    public void preRender(PoseStack poseStack, T animatable, BakedGeoModel model, @Nullable MultiBufferSource bufferSource, @Nullable VertexConsumer buffer, boolean isReRender, float partialTick, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.applyScale(animatable);
        super.preRender(poseStack, animatable, model, bufferSource, buffer, isReRender, partialTick, packedLight, packedOverlay, red, green, blue, alpha);
    }
    //?}

    //? if >= 1.21.1 {
    @Override
    public void renderRecursively(PoseStack poseStack, T animatable, GeoBone bone, RenderType renderType, MultiBufferSource bufferSource, VertexConsumer buffer, boolean isReRender, float partialTick, int packedLight, int packedOverlay, int color) {
        renderHeldItem(poseStack, animatable, bone, bufferSource, packedLight);
        buffer = bufferSource.getBuffer(renderType);
        super.renderRecursively(poseStack, animatable, bone, renderType, bufferSource, buffer, isReRender, partialTick, packedLight, packedOverlay, color);
    }
    //?} else {
    @Override
    public void renderRecursively(PoseStack poseStack, T animatable, GeoBone bone, RenderType renderType, MultiBufferSource bufferSource, VertexConsumer buffer, boolean isReRender, float partialTick, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        renderHeldItem(poseStack, animatable, bone, bufferSource, packedLight);
        buffer = bufferSource.getBuffer(renderType);
        super.renderRecursively(poseStack, animatable, bone, renderType, bufferSource, buffer, isReRender, partialTick, packedLight, packedOverlay, red, green, blue, alpha);
    }
    //?}
}
*///?}

