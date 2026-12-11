package net.untitledduckmod.platform.fabric;

//? fabric {

//? if >= 1.21.11 {

//? if >= 26.1.2 {
import net.fabricmc.fabric.api.menu.v1.ExtendedMenuType;
//?} else {
/*import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerType;
*///?}
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.untitledduckmod.common.init.ModMenus;
import net.untitledduckmod.common.screen.ExtendedFactory;

public class FabricMenus extends ModMenus {
    public FabricMenus() {
        super();
    }

    public <T extends AbstractContainerMenu, D> MenuType<T> createExtendedMenuType(ExtendedFactory<T, D> factory, StreamCodec<? super RegistryFriendlyByteBuf, D> codec) {
        //? if >= 26.1.2 {
        return new ExtendedMenuType<>(factory::create, codec);
        //?} else {
        /*return new ExtendedScreenHandlerType<>(factory::create, codec);
        *///?}
    }
}
//?}

//? if >= 1.21.1 && < 1.21.11 {

/*import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerType;
import net.minecraft.world.inventory.MenuType;
import net.untitledduckmod.common.init.ModMenus;
import net.untitledduckmod.common.packet.MouthData;
import net.untitledduckmod.common.screen.MouthMenu;

public class FabricMenus extends ModMenus {
    @Override
    protected MenuType<MouthMenu> createMouthMenuType() {
        return new ExtendedScreenHandlerType<MouthMenu, MouthData>(MouthMenu::new, MouthData.CODEC);
    }
}
*///?}

//? if < 1.21.1 {

/*import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerType;
import net.minecraft.world.inventory.MenuType;
import net.untitledduckmod.common.init.ModMenus;
import net.untitledduckmod.common.screen.MouthMenu;

public class FabricMenus extends ModMenus {
    @Override
    protected MenuType<MouthMenu> createMouthMenuType() {
        return new ExtendedScreenHandlerType<>(MouthMenu::new);
    }
}
*///?}
//?}
