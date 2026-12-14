package net.untitledduckmod.platform.neoforge;

//? neoforge {

/*import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.untitledduckmod.client.renderer.entity.DuckRenderer;
import net.untitledduckmod.client.renderer.entity.GooseRenderer;
import net.untitledduckmod.client.screen.MouthScreen;
import net.untitledduckmod.common.init.ModEntityTypes;
import net.untitledduckmod.common.init.ModMenus;
//? if < 1.21.11 {
import net.untitledduckmod.common.helper.Ids;
//?}

//? if >= 1.21.11 {
@EventBusSubscriber(value = Dist.CLIENT)
//?} else {
@EventBusSubscriber(value = Dist.CLIENT, modid = Ids.MOD_ID, bus = EventBusSubscriber.Bus.MOD)
//?}
public class NeoforgeClientEntrypoint {

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntityTypes.getDuck(), DuckRenderer::new);
        event.registerEntityRenderer(ModEntityTypes.getDuckEgg(), ThrownItemRenderer::new);
        event.registerEntityRenderer(ModEntityTypes.getGoose(), GooseRenderer::new);
        event.registerEntityRenderer(ModEntityTypes.getGooseEgg(), ThrownItemRenderer::new);
    }

    @SubscribeEvent
    public static void registerScreens(RegisterMenuScreensEvent event) {
        event.register(ModMenus.MOUTH.get(), MouthScreen::new);
    }
}
*///?}
