package net.untitledduckmod.client.model;

import net.untitledduckmod.common.helper.Ids;

//? if >= 1.21.11 {
import com.geckolib.renderer.base.GeoRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
//?}
import net.minecraft.resources.Identifier;
import net.untitledduckmod.common.entity.DuckEntity;
import net.untitledduckmod.common.entity.WaterfowlEntity;

public class DuckModel extends WaterfowlModel<DuckEntity> {

    public DuckModel() {
        super(Ids.mod("duck"));
    }

    //? if >= 1.21.11 {
    @Override
    public Identifier getTextureResource(GeoRenderState renderState) {
        boolean baby = renderState instanceof LivingEntityRenderState livingEntityRenderState && livingEntityRenderState.isBaby;
        int variant = renderState.hasGeckolibData(WaterfowlEntity.VARIANT_TICKET) ? renderState.getGeckolibData(WaterfowlEntity.VARIANT_TICKET) : 0;
        return texture(baby, variant);
    }
    //?} else {
    /*@Override
    public Identifier getTextureResource(DuckEntity animatable) {
        return texture(animatable.isBaby(), animatable.getVariant());
    }
    *///?}

    private static Identifier texture(boolean baby, int variant) {
        if (baby) {
            return ModelPaths.DUCKLING_TEXTURE;
        }

        return switch (variant) {
            case 1 -> ModelPaths.FEMALE_TEXTURE;
            case 2 -> ModelPaths.CAMPBELL_TEXTURE;
            case 3 -> ModelPaths.PEKIN_TEXTURE;
            default -> ModelPaths.NORMAL_TEXTURE;
        };
    }
}
