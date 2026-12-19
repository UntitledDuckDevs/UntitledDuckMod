package net.untitledduckmod.client.screen;

import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
//? if < 1.21.11 {
/*import net.minecraft.client.gui.screens.inventory.InventoryScreen;
*///?}
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Inventory;
import net.untitledduckmod.common.entity.WaterfowlEntity;
import net.untitledduckmod.common.helper.Ids;
import net.untitledduckmod.common.screen.MouthMenu;

import net.minecraft.client.gui.GuiGraphicsExtractor;
//? if >= 1.21.11 {
import com.geckolib.renderer.base.GeoRenderState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.Pose;
import org.joml.Quaternionf;
import org.joml.Vector3f;
//?}

//? if >= 26.4.1 {
/*import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.screens.social.EntityPortraitWidget;
*///?} elif >= 1.21.11 {
import net.minecraft.client.renderer.RenderPipelines;
//?}

public class MouthScreen extends AbstractContainerScreen<MouthMenu> {
    private static final Identifier CHEST_SLOTS_TEXTURE = Ids.mc("container/horse/chest_slots");
    private static final Identifier TEXTURE = Ids.mc("textures/gui/container/horse.png");

    private WaterfowlEntity renderEntity;
    private float mouseX;
    private float mouseY;

    public MouthScreen(MouthMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        Entity entity = inventory.player.level().getEntity(menu.getEntityId());
        if (entity instanceof WaterfowlEntity waterfowl) {
            renderEntity = waterfowl;
        }
    }

    //? if >= 26.1.2 {
    @Override
    //? if >= 26.4.1 {
    /*public void extractBackground(GuiGraphicsExtractor graphics) {
        super.extractBackground(graphics);
    *///?} else {
    public void extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        super.extractBackground(graphics, mouseX, mouseY, a);
    //?}
        int x = (this.width - this.imageWidth) / 2;
        int y = (this.height - this.imageHeight) / 2;

        //? if >= 26.4.1 {
        /*graphics.blit(GuiPipeline.TEXTURED, TEXTURE, x, y, 0, 0, this.imageWidth, this.imageHeight, 256, 256);
        graphics.blitSprite(GuiPipeline.TEXTURED, CHEST_SLOTS_TEXTURE, 90, 54, 0, 0, x + 7, y + 17, 18, 18);

        if (this.renderEntity != null) {
            EntityRenderState state = this.previewState(Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false));
            EntityPortraitWidget.extractEntityInInventoryFollowsMouse(graphics, x + 26, y + 18, x + 78, y + 70, 30.0F, 0.0625F, 0.025F, state);
        }
        *///?} else {
        graphics.blit(RenderPipelines.GUI_TEXTURED, TEXTURE, x, y, 0, 0, this.imageWidth, this.imageHeight, 256, 256);
        graphics.blitSprite(RenderPipelines.GUI_TEXTURED, CHEST_SLOTS_TEXTURE, 90, 54, 0, 0, x + 7, y + 17, 18, 18);

        if (this.renderEntity != null) {
            this.renderPreviewState(graphics, x, y);
        }
        //?}
    }
    //?} elif >= 1.21.11 {
    /*@Override
    protected void renderBg(GuiGraphicsExtractor graphics, float partialTick, int mouseX, int mouseY) {
        int x = (this.width - this.imageWidth) / 2;
        int y = (this.height - this.imageHeight) / 2;

        graphics.blit(RenderPipelines.GUI_TEXTURED, TEXTURE, x, y, 0, 0, this.imageWidth, this.imageHeight, 256, 256);
        graphics.blitSprite(RenderPipelines.GUI_TEXTURED, CHEST_SLOTS_TEXTURE, 90, 54, 0, 0, x + 7, y + 17, 18, 18);

        if (this.renderEntity != null) {
            this.renderPreviewState(graphics, x, y);
        }
    }
    *///?} elif >= 1.21.1 {
    /*@Override
    protected void renderBg(GuiGraphicsExtractor graphics, float partialTick, int mouseX, int mouseY) {
        int x = (this.width - this.imageWidth) / 2;
        int y = (this.height - this.imageHeight) / 2;

        graphics.blit(TEXTURE, x, y, 0, 0, this.imageWidth, this.imageHeight);
        graphics.blitSprite(CHEST_SLOTS_TEXTURE, 90, 54, 0, 0, x + 7, y + 17, 18, 18);

        if (this.renderEntity != null) {
            InventoryScreen.renderEntityInInventoryFollowsMouse(graphics, x + 26, y + 18, x + 78, y + 70, 30, 0.0625F, mouseX, mouseY, this.renderEntity);
        }
    }
    *///?} else {
    /*@Override
    protected void renderBg(GuiGraphicsExtractor graphics, float partialTick, int mouseX, int mouseY) {
        int x = (this.width - this.imageWidth) / 2;
        int y = (this.height - this.imageHeight) / 2;

        graphics.blit(TEXTURE, x, y, 0, 0, this.imageWidth, this.imageHeight);
        graphics.blit(TEXTURE, x + 7, y + 17, 0, this.imageHeight, 18, 18);

        if (this.renderEntity != null) {
            InventoryScreen.renderEntityInInventoryFollowsMouse(graphics, x + 51, y + 60, 30, (float) (x + 51) - mouseX, (float) (y + 75 - 50) - mouseY, this.renderEntity);
        }
    }
    *///?}

    //? if >= 1.21.11 && < 26.4.1 {
    private void renderPreviewState(GuiGraphicsExtractor graphics, int x, int y) {
        EntityRenderState state = this.previewState(Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(true));
        float centerX = x + 52.0F;
        float centerY = y + 44.0F;
        float angleX = (float) Math.atan((centerX - this.mouseX) / 40.0F);
        float angleY = (float) Math.atan((centerY - this.mouseY) / 40.0F);
        Quaternionf rotation = new Quaternionf().rotateZ((float) Math.PI);
        Quaternionf camera = new Quaternionf().rotateX(angleY * 20.0F * (float) (Math.PI / 180.0));
        rotation.mul(camera);
        if (state instanceof LivingEntityRenderState living) {
            living.bodyRot = 180.0F + angleX * 20.0F;
            living.yRot = angleX * 20.0F;
            if (living.pose != Pose.FALL_FLYING) {
                living.xRot = -angleY * 20.0F;
            } else {
                living.xRot = 0.0F;
            }
        }
        Vector3f offset = new Vector3f(0.0F, state.boundingBoxHeight / 2.0F + 0.0625F, 0.0F);
        graphics.entity(state, 30.0F, offset, rotation, camera, x + 26, y + 18, x + 78, y + 70);
    }
    //?}

    //? if >= 1.21.11 {
    private EntityRenderState previewState(float partialTick) {
        EntityRenderState state = Minecraft.getInstance().getEntityRenderDispatcher().getRenderer(this.renderEntity).createRenderState(this.renderEntity, partialTick);
        if (state instanceof GeoRenderState geoState) {
            geoState.addGeckolibData(WaterfowlEntity.LOOKING_AROUND_TICKET, false);
        }
        //? if < 26.1.2 {
        state.lightCoords = 15728880;
        //?}
        state.shadowPieces.clear();
        state.outlineColor = 0;
        if (state instanceof LivingEntityRenderState living) {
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
        return state;
    }
    //?}

    //? if >= 26.1.2 && < 26.4.1 {
    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        this.mouseX = mouseX;
        this.mouseY = mouseY;
        super.extractRenderState(graphics, mouseX, mouseY, a);
    }
    //?}

    //? if >= 1.21.11 && < 26.1.2 {
    /*@Override
    public void render(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        this.mouseX = mouseX;
        this.mouseY = mouseY;
        this.renderTooltip(graphics, mouseX, mouseY);
    }
    *///?}

    //? if < 1.21.11 {
    /*@Override
    public void render(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        //? if >= 1.21.1 {
        this.renderBackground(graphics, mouseX, mouseY, partialTick);
        //?} else {
        this.renderBackground(graphics);
        //?}
        super.render(graphics, mouseX, mouseY, partialTick);
        this.renderTooltip(graphics, mouseX, mouseY);
    }
    *///?}
}
