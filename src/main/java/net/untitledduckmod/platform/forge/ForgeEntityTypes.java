package net.untitledduckmod.platform.forge;

//? forge {

/*import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.untitledduckmod.common.helper.Ids;
import net.untitledduckmod.common.init.ModEntityTypes;

import java.util.function.Supplier;

public class ForgeEntityTypes extends ModEntityTypes {
    private static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(Registries.ENTITY_TYPE, Ids.MOD_ID);

    public ForgeEntityTypes(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }

    @Override
    public <T extends Entity> Supplier<EntityType<T>> registerEntity(String name, Supplier<EntityType.Builder<T>> builder) {
        return ENTITY_TYPES.register(name, () -> builder.get().build(Ids.mod(name).toString()));
    }
}
*///?}
