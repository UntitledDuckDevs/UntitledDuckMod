package net.untitledduckmod.client.model;

//? if >= 1.21.11 {

import com.geckolib.model.DefaultedEntityGeoModel;
import com.geckolib.renderer.base.GeoRenderState;
import net.minecraft.resources.Identifier;
import net.untitledduckmod.common.entity.WaterfowlEntity;
import org.jspecify.annotations.Nullable;

public abstract class WaterfowlModel<T extends WaterfowlEntity>  extends DefaultedEntityGeoModel<T> {
    public WaterfowlModel(Identifier assetSubpath) { super(assetSubpath); }

    @Override
    public void addAdditionalStateData(WaterfowlEntity animatable, @Nullable Object relatedObject, GeoRenderState renderState) {
        renderState.addGeckolibData(WaterfowlEntity.BABY_SCALE_TICKET, animatable.getBabyScale());
        renderState.addGeckolibData(WaterfowlEntity.VARIANT_TICKET, animatable.getVariant());
        renderState.addGeckolibData(WaterfowlEntity.LOOKING_AROUND_TICKET, animatable.lookingAround());
    }
}
//?} else {

/*import software.bernie.geckolib.animation.AnimationState;
import software.bernie.geckolib.constant.DataTickets;
import com.geckolib.model.DefaultedEntityGeoModel;
import software.bernie.geckolib.model.data.EntityModelData;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.untitledduckmod.common.entity.WaterfowlEntity;

public abstract class WaterfowlModel<T extends WaterfowlEntity> extends DefaultedEntityGeoModel<T> {

    public WaterfowlModel(Identifier assetSubpath) {
        super(assetSubpath);
    }

    @Override
    public void setCustomAnimations(T animatable, long instanceId, AnimationState<T> animationState) {
        super.setCustomAnimations(animatable, instanceId, animationState);

        var head = this.getAnimationProcessor().getBone("head");
        if (animatable.lookingAround() && head != null) {
            EntityModelData extraData = animationState.getData(DataTickets.ENTITY_MODEL_DATA);
            head.setRotX(extraData.headPitch() * Mth.DEG_TO_RAD);
            head.setRotY(extraData.netHeadYaw() * Mth.DEG_TO_RAD);
        }
    }
}
*///?}
