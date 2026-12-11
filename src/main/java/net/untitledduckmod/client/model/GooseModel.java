package net.untitledduckmod.client.model;

import net.untitledduckmod.common.helper.Ids;

//? if >= 1.21.11 {
import com.geckolib.renderer.base.GeoRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
//?}
import net.minecraft.resources.Identifier;

import net.untitledduckmod.common.entity.GooseEntity;
import net.untitledduckmod.common.entity.WaterfowlEntity;

public class GooseModel extends WaterfowlModel<GooseEntity> {

    public GooseModel() {
        super(Ids.mod("goose"));
    }

    //? if >= 1.21.11 {
    @Override
    public Identifier getTextureResource(GeoRenderState renderState) {
        boolean baby = false;
        String customName = null;
        if (renderState instanceof LivingEntityRenderState livingEntityRenderState) {
            baby = livingEntityRenderState.isBaby;
            if (livingEntityRenderState.nameTag != null) {
                customName = livingEntityRenderState.nameTag.getString();
            }
        }
        int variant = renderState.hasGeckolibData(WaterfowlEntity.VARIANT_TICKET) ? renderState.getGeckolibData(WaterfowlEntity.VARIANT_TICKET) : 0;
        return texture(baby, customName, variant);
    }
    //?} else {
    /*@Override
    public Identifier getTextureResource(GooseEntity animatable) {
        String customName = animatable.hasCustomName() && animatable.getCustomName() != null ? animatable.getCustomName().getString() : null;
        return texture(animatable.isBaby(), customName, animatable.getVariant());
    }
    *///?}

    private static Identifier texture(boolean baby, String customName, int variant) {
        if (baby) {
            return ModelPaths.GOSLING_TEXTURE;
        }

        if (customName != null) {
            switch (customName.toLowerCase()) {
                case "ping":
                    return ModelPaths.PING_GOOSE_TEXTURE;
                case "sus":
                    return ModelPaths.SUS_GOOSE_TEXTURE;
                case "untitled":
                    return ModelPaths.UNTITLED_GOOSE_TEXTURE;
                default:
                    break;
            }
        }

        return switch (variant) {
            case 1 -> ModelPaths.CANADIAN_GOOSE_TEXTURE;
            case 2 -> ModelPaths.GREYLAG_GOOSE_TEXTURE;
            default -> ModelPaths.GOOSE_TEXTURE;
        };
    }
}
