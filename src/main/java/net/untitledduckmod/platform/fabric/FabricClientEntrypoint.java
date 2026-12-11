package net.untitledduckmod.platform.fabric;

//? fabric {

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.gui.screens.MenuScreens;
//? if >= 26.4 {
/*import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.WritableRegistry;
*///?}
//? if >= 1.21.11 {
import net.minecraft.client.renderer.entity.EntityRenderers;
//?} else {
/*import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
*///?}
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.untitledduckmod.client.renderer.entity.DuckRenderer;
import net.untitledduckmod.client.renderer.entity.GooseRenderer;
import net.untitledduckmod.common.init.ModEntityTypes;
//? if >= 1.21.11 {
import net.untitledduckmod.client.screen.MouthScreen;
import net.untitledduckmod.common.init.ModMenus;
//?}
//? if < 1.21.11 {
/*import net.untitledduckmod.client.screen.MouthScreen;
import net.untitledduckmod.common.init.ModMenus;
*///?}

public class FabricClientEntrypoint implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        //? if >= 26.4 {
        /*EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntityTypes.getDuck(), DuckRenderer::new);
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntityTypes.getDuckEgg(), ThrownItemRenderer::new);
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntityTypes.getGoose(), GooseRenderer::new);
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntityTypes.getGooseEgg(), ThrownItemRenderer::new);
        *///?} elif >= 1.21.11 {
        EntityRenderers.register(ModEntityTypes.getDuck(), DuckRenderer::new);
        EntityRenderers.register(ModEntityTypes.getDuckEgg(), ThrownItemRenderer::new);
        EntityRenderers.register(ModEntityTypes.getGoose(), GooseRenderer::new);
        EntityRenderers.register(ModEntityTypes.getGooseEgg(), ThrownItemRenderer::new);
        //?} else {
        /*EntityRendererRegistry.register(ModEntityTypes.getDuck(), DuckRenderer::new);
        EntityRendererRegistry.register(ModEntityTypes.getDuckEgg(), ThrownItemRenderer::new);
        EntityRendererRegistry.register(ModEntityTypes.getGoose(), GooseRenderer::new);
        EntityRendererRegistry.register(ModEntityTypes.getGooseEgg(), ThrownItemRenderer::new);
        *///?}
        //? if >= 26.4 {
        /*MenuScreens.register((WritableRegistry<MenuScreens.ScreenConstructor<?, ?>>) BuiltInClientRegistries.MENU_SCREEN, ModMenus.MOUTH.get(), MouthScreen::new);
        *///?} elif >= 1.21.11 {
        MenuScreens.register(ModMenus.MOUTH.get(), MouthScreen::new);
        //?}
        //? if < 1.21.11 {
        /*MenuScreens.register(ModMenus.MOUTH.get(), MouthScreen::new);
        *///?}
    }
}
//?}