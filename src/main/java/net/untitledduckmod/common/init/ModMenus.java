package net.untitledduckmod.common.init;

import net.untitledduckmod.common.helper.Ids;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.inventory.MenuType;

import net.untitledduckmod.common.screen.MouthMenu;

//? if >= 1.21.11 {
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.untitledduckmod.common.packet.MouthData;
import net.untitledduckmod.common.screen.ExtendedFactory;
//?}

import java.util.function.Supplier;

public abstract class ModMenus {
    public static Supplier<MenuType<MouthMenu>> MOUTH;

    public ModMenus() {
        //? if >= 1.21.11 {
        MOUTH = registerMenu("mouth", () -> createExtendedMenuType(MouthMenu::new, MouthData.CODEC));
        //?} else {
        /*MOUTH = registerMenu("mouth", this::createMouthMenuType);
        *///?}
    }

    //? if >= 1.21.11 {
    public abstract <T extends AbstractContainerMenu, D> MenuType<T> createExtendedMenuType(ExtendedFactory<T, D> factory, StreamCodec<? super RegistryFriendlyByteBuf, D> codec);
    //?} else {
    /*protected abstract MenuType<MouthMenu> createMouthMenuType();
    *///?}

    public <T extends MenuType<?>> Supplier<T> registerMenu(String name, Supplier<T> screenHandler) {
        var registry = Registry.register(BuiltInRegistries.MENU, Ids.mod(name), screenHandler.get());
        return () -> registry;
    }
}
