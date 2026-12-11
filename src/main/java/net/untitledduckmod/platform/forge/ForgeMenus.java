package net.untitledduckmod.platform.forge;

//? forge {

/*import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.untitledduckmod.common.helper.Ids;
import net.untitledduckmod.common.init.ModMenus;
import net.untitledduckmod.common.screen.MouthMenu;

import java.util.function.Supplier;

public class ForgeMenus extends ModMenus {
    private static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(Registries.MENU, Ids.MOD_ID);

    public ForgeMenus(IEventBus eventBus) {
        super();
        MENUS.register(eventBus);
    }

    @Override
    public <T extends MenuType<?>> Supplier<T> registerMenu(String name, Supplier<T> screenHandler) {
        return MENUS.register(name, screenHandler);
    }

    @Override
    protected MenuType<MouthMenu> createMouthMenuType() {
        return IForgeMenuType.create((syncId, inv, buf) -> new MouthMenu(syncId, inv, buf));
    }
}
*///?}
