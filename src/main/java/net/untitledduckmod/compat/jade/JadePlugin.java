package net.untitledduckmod.compat.jade;

import net.untitledduckmod.common.helper.Ids;


import net.untitledduckmod.common.entity.DuckEntity;
import net.untitledduckmod.common.entity.GooseEntity;
import net.untitledduckmod.compat.jade.provider.LayEggProvider;
import net.untitledduckmod.compat.jade.provider.NextEatProvider;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaCommonRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;

@WailaPlugin(Ids.MOD_ID)
public class JadePlugin implements IWailaPlugin {

    @Override
    public void register(IWailaCommonRegistration registration) {
        registration.registerEntityDataProvider(LayEggProvider.INSTANCE, DuckEntity.class);
        registration.registerEntityDataProvider(LayEggProvider.INSTANCE, GooseEntity.class);
        registration.registerEntityDataProvider(NextEatProvider.INSTANCE, DuckEntity.class);
        registration.registerEntityDataProvider(NextEatProvider.INSTANCE, GooseEntity.class);
    }

    @Override
    public void registerClient(IWailaClientRegistration registration) {
        registration.registerEntityComponent(LayEggProvider.Client.INSTANCE, DuckEntity.class);
        registration.registerEntityComponent(LayEggProvider.Client.INSTANCE, GooseEntity.class);
        registration.registerEntityComponent(NextEatProvider.Client.INSTANCE, DuckEntity.class);
        registration.registerEntityComponent(NextEatProvider.Client.INSTANCE, GooseEntity.class);
    }

}
