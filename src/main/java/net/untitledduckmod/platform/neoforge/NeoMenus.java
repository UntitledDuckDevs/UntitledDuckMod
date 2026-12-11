package net.untitledduckmod.platform.neoforge;

//? neoforge {

/*//? if >= 1.21.11 {
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.untitledduckmod.common.screen.ExtendedFactory;
//?} else {
import net.untitledduckmod.common.screen.MouthMenu;
//?}
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.untitledduckmod.common.helper.Ids;
import net.untitledduckmod.common.init.ModMenus;

import java.util.function.Supplier;

public class NeoMenus extends ModMenus {
    public static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(BuiltInRegistries.MENU, Ids.MOD_ID);

    public NeoMenus(IEventBus eventBus) {
        super();
        MENUS.register(eventBus);
    }

    //? if >= 1.21.11 {
    @Override
    public <T extends AbstractContainerMenu, D> MenuType<T> createExtendedMenuType(
            ExtendedFactory<T, D> factory,
            StreamCodec<? super RegistryFriendlyByteBuf, D> codec
    ) {
        return IMenuTypeExtension.create((syncId, inventory, buf) -> {
            D data = codec.decode(buf);
            return factory.create(syncId, inventory, data);
        });
    }
    //?} else {
    @Override
    protected MenuType<MouthMenu> createMouthMenuType() {
        return IMenuTypeExtension.create((syncId, inv, buf) -> new MouthMenu(syncId, inv, buf));
    }
    //?}

    @Override
    public <T extends MenuType<?>> Supplier<T> registerMenu(String name, Supplier<T> screenHandler) {
        return MENUS.register(name, screenHandler);
    }
}
*///?}
