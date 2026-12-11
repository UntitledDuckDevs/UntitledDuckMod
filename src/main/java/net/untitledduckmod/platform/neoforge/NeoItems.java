package net.untitledduckmod.platform.neoforge;

//? neoforge {

/*import net.untitledduckmod.common.helper.Ids;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import net.untitledduckmod.common.init.ModItems;

import java.util.function.Function;
import java.util.function.Supplier;

public class NeoItems extends ModItems {
    private static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Ids.MOD_ID);

    public NeoItems(IEventBus eventBus)
    {
        super();
        ITEMS.register(eventBus);
    }

    @Override
    public Supplier<Item> registerItem(String name, Function<Item.Properties, Item> factory, Supplier<Item.Properties> settings)
    {
        //? if >= 1.21.11 {
        return ITEMS.registerItem(name, factory, settings);
        //?} else {
        return ITEMS.register(name, () -> factory.apply(settings.get()));
        //?}
    }
}
*///?}
