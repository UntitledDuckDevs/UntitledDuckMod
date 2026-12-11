package net.untitledduckmod.platform.forge;

//? forge {

/*import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.untitledduckmod.common.helper.Ids;
import net.untitledduckmod.common.init.ModItems;

import java.util.function.Function;
import java.util.function.Supplier;

public class ForgeItems extends ModItems {
    private static final DeferredRegister<Item> ITEMS = DeferredRegister.create(Registries.ITEM, Ids.MOD_ID);

    public ForgeItems(IEventBus eventBus) {
        super();
        ITEMS.register(eventBus);
    }

    @Override
    public Supplier<Item> registerItem(String name, Function<Item.Properties, Item> factory, Supplier<Item.Properties> properties) {
        return ITEMS.register(name, () -> factory.apply(properties.get()));
    }

    @Override
    public Supplier<Item> registerSpawnEggItem(String name, Supplier<? extends EntityType<? extends Mob>> type) {
        int highlight = name.startsWith("duck") ? 0x17a300 : 0xffe100;
        return registerItem(name, properties -> new ForgeSpawnEggItem(type, 0xd0c0c0, highlight, properties), Item.Properties::new);
    }
}
*///?}
