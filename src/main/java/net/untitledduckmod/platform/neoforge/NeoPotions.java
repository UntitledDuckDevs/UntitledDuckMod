package net.untitledduckmod.platform.neoforge;

//? neoforge {

/*import net.untitledduckmod.common.helper.Ids;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.alchemy.Potion;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import net.untitledduckmod.common.init.ModPotions;
//? if < 26.3 {
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.brewing.RegisterBrewingRecipesEvent;
//?}

import java.util.function.Supplier;

//? if < 26.3 {
@EventBusSubscriber
//?}
public class NeoPotions extends ModPotions{

    public static final DeferredRegister<Potion> POTIONS = DeferredRegister.create(BuiltInRegistries.POTION, Ids.MOD_ID);

    public NeoPotions(IEventBus bus) {
        POTIONS.register(bus);
    }

    public Holder<Potion> registerPotion(String name, Supplier<Potion> potion) {
        return POTIONS.register(name, potion);
    }

    //? if < 26.3 {
    @SubscribeEvent
    public static void registerRecipes(RegisterBrewingRecipesEvent event) {
        ModPotions.registerRecipes(event.getBuilder());
    }
    //?}

}
*///?}
