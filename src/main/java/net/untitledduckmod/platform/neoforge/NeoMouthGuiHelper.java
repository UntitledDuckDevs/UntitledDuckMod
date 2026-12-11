package net.untitledduckmod.platform.neoforge;

//? if neoforge && >= 26.4 {

/*import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.neoforged.neoforge.common.extensions.IMenuProviderExtension;
import net.untitledduckmod.common.entity.WaterfowlEntity;
import net.untitledduckmod.common.helper.MouthGuiHelper;
import net.untitledduckmod.common.packet.MouthData;
import net.untitledduckmod.common.screen.MouthMenu;

public class NeoMouthGuiHelper extends MouthGuiHelper {
    @Override
    public void openMouthMenuInternal(Player player, WaterfowlEntity entity) {
        if (player instanceof ServerPlayer serverPlayer) {
            serverPlayer.openMenu(new MouthNeoProvider(entity));
        }
    }

    private static class MouthNeoProvider implements MenuProvider, IMenuProviderExtension {
        private final WaterfowlEntity entity;

        MouthNeoProvider(WaterfowlEntity entity) {
            this.entity = entity;
        }

        @Override
        public Component getDisplayName() {
            return entity.getDisplayName();
        }

        @Override
        public AbstractContainerMenu createMenu(int syncId, Inventory inv, Player p) {
            return new MouthMenu(syncId, inv, entity.getMouthInventory(), entity.getMouthHolderType(), entity.getId());
        }

        @Override
        public void writeClientSideData(AbstractContainerMenu menu, RegistryFriendlyByteBuf buf) {
            MouthData.CODEC.encode(buf, new MouthData(entity.getMouthHolderType(), entity.getId()));
        }
    }
}
*///?}

//? if neoforge && < 26.4 {

/*import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.untitledduckmod.common.entity.WaterfowlEntity;
import net.untitledduckmod.common.helper.MouthGuiHelper;
import net.untitledduckmod.common.screen.MouthMenu;

public class NeoMouthGuiHelper extends MouthGuiHelper {

    @Override
    protected void openMouthMenuInternal(Player player, WaterfowlEntity entity) {
        if (player instanceof ServerPlayer serverPlayer) {
            serverPlayer.openMenu(new MenuProvider() {
                @Override
                public Component getDisplayName() {
                    return entity.getDisplayName();
                }

                @Override
                public AbstractContainerMenu createMenu(int syncId, Inventory inv, Player p) {
                    return new MouthMenu(syncId, inv, entity.getMouthInventory(), entity.getMouthHolderType(), entity.getId());
                }
            }, buf -> {
                buf.writeVarInt(entity.getMouthHolderType());
                buf.writeVarInt(entity.getId());
            });
        }
    }
}
*///?}
