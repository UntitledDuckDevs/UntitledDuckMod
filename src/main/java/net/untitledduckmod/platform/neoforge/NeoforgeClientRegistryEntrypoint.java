package net.untitledduckmod.platform.neoforge;

//? if neoforge && >= 26.4.1 {

/*import net.minecraft.client.gui.screens.MenuScreens.ScreenConstructor;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.untitledduckmod.client.renderer.entity.DuckRenderer;
import net.untitledduckmod.client.renderer.entity.GooseRenderer;
import net.untitledduckmod.client.screen.MouthScreen;
import net.untitledduckmod.common.entity.DuckEntity;
import net.untitledduckmod.common.entity.GooseEntity;
import net.untitledduckmod.common.entity.WaterfowlEggEntity;
import net.untitledduckmod.common.helper.Ids;
import net.untitledduckmod.common.screen.MouthMenu;

@Mod(value = Ids.MOD_ID, dist = Dist.CLIENT)
public class NeoforgeClientRegistryEntrypoint {
    private static final DependentDeferredRegister.EntityRenderers ENTITY_RENDERERS = DependentDeferredRegister.createEntityRenderers(Ids.MOD_ID);
    private static final DependentDeferredRegister.MenuScreen MENU_SCREENS = DependentDeferredRegister.createMenuScreens(Ids.MOD_ID);

    public NeoforgeClientRegistryEntrypoint(IEventBus eventBus) {
        EntityRendererProvider<DuckEntity> duckRenderer = DuckRenderer::new;
        EntityRendererProvider<WaterfowlEggEntity> duckEggRenderer = ThrownItemRenderer::new;
        EntityRendererProvider<GooseEntity> gooseRenderer = GooseRenderer::new;
        EntityRendererProvider<WaterfowlEggEntity> gooseEggRenderer = ThrownItemRenderer::new;
        ScreenConstructor<MouthMenu, MouthScreen> mouthScreen = MouthScreen::new;
        ENTITY_RENDERERS.register("duck", () -> duckRenderer);
        ENTITY_RENDERERS.register("duck_egg", () -> duckEggRenderer);
        ENTITY_RENDERERS.register("goose", () -> gooseRenderer);
        ENTITY_RENDERERS.register("goose_egg", () -> gooseEggRenderer);
        MENU_SCREENS.register("mouth", () -> mouthScreen);
        ENTITY_RENDERERS.register(eventBus);
        MENU_SCREENS.register(eventBus);
    }
}
*///?}
