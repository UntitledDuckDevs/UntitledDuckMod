package net.untitledduckmod.compat.jade.provider;

import net.untitledduckmod.common.helper.Ids;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

import net.untitledduckmod.common.entity.WaterfowlEntity;
import net.untitledduckmod.common.platform.Services;
import snownee.jade.api.EntityAccessor;
import snownee.jade.api.IEntityComponentProvider;
import snownee.jade.api.IServerDataProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;
import snownee.jade.api.theme.IThemeHelper;

public class LayEggProvider implements IServerDataProvider<EntityAccessor> {

    public static final LayEggProvider INSTANCE = new LayEggProvider();

    static final Identifier UID = Ids.mod("lay_egg");

    @Override
    public void appendServerData(CompoundTag tag, EntityAccessor accessor) {
        if (accessor.getEntity() instanceof WaterfowlEntity entity) {
            if (!entity.isBaby() && entity.getEggLayTime() > 0) {
                tag.putInt("NextEggIn", entity.getEggLayTime());
            }
        }
    }

    @Override
    public Identifier getUid() {
        return UID;
    }

    public static class Client implements IEntityComponentProvider {
        public static final Client INSTANCE = new Client();

        @Override
        public void appendTooltip(ITooltip tooltip, EntityAccessor accessor, IPluginConfig config) {
            if (!accessor.getServerData().contains("NextEggIn")) {
                return;
            }
            var nextEggIn = nextEggIn(accessor.getServerData());

            //? if >= 1.21.1 {
            tooltip.add(Component.translatable("jade.nextEgg", IThemeHelper.get().seconds(nextEggIn, accessor.tickRate())));
            //?} else {
            /*tooltip.add(Component.translatable("jade.nextEgg", IThemeHelper.get().seconds(nextEggIn)));
            *///?}
        }

        private static int nextEggIn(CompoundTag tag) {
            //? if >= 1.21.11 {
            return tag.getInt("NextEggIn").orElse(Services.CONFIG.minEggLayTime());
            //?} else {
            /*return tag.contains("NextEggIn") ? tag.getInt("NextEggIn") : Services.CONFIG.minEggLayTime();
            *///?}
        }

        @Override
        public Identifier getUid() {
            return UID;
        }
    }
}
