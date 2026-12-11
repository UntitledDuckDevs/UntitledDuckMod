package net.untitledduckmod.client.renderer.entity;

//? if >= 1.21.11 {

import com.geckolib.renderer.base.GeoRenderState;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.untitledduckmod.client.model.GooseModel;
import net.untitledduckmod.common.entity.GooseEntity;

public class GooseRenderer<R extends LivingEntityRenderState & GeoRenderState> extends WaterfowlRenderer<GooseEntity, R> {
    public GooseRenderer(EntityRendererProvider.Context context) {
        super(new GooseModel(), context);
    }
}
//?} else {

/*import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.untitledduckmod.client.model.GooseModel;
import net.untitledduckmod.common.entity.GooseEntity;

public class GooseRenderer extends WaterfowlRenderer<GooseEntity> {
    public GooseRenderer(EntityRendererProvider.Context context) {
        super(context, new GooseModel());
    }
}
*///?}
