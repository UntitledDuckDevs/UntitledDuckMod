package net.untitledduckmod.platform.fabric;

//? fabric {

import net.fabricmc.fabric.api.menu.v1.ExtendedMenuType;

//? if >= 1.21.11 {
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.untitledduckmod.common.screen.ExtendedFactory;
//?} elif >= 1.21.1 {
/*import net.untitledduckmod.common.packet.MouthData;
import net.untitledduckmod.common.screen.MouthMenu;
*///?} else {
/*import net.untitledduckmod.common.screen.MouthMenu;
*///?}
import net.minecraft.world.inventory.MenuType;
import net.untitledduckmod.common.init.ModMenus;

public class FabricMenus extends ModMenus {

    public FabricMenus() {
        super();
    }

    //? if >= 1.21.11 {
    @Override
    public <T extends AbstractContainerMenu, D> MenuType<T> createExtendedMenuType(ExtendedFactory<T, D> factory, StreamCodec<? super RegistryFriendlyByteBuf, D> codec) {
        return new ExtendedMenuType<>(factory::create, codec);
    }
    //?} elif >= 1.21.1 {
    /*@Override
    protected MenuType<MouthMenu> createMouthMenuType() {
        return new ExtendedScreenHandlerType<MouthMenu, MouthData>(MouthMenu::new, MouthData.CODEC);
    }
    *///?} else {
    /*@Override
    protected MenuType<MouthMenu> createMouthMenuType() {
        return new ExtendedScreenHandlerType<>(MouthMenu::new);
    }
    *///?}
}
//?}
