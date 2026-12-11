package net.untitledduckmod.platform.forge;

//? forge {

/*import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraftforge.network.NetworkHooks;
import net.untitledduckmod.common.entity.WaterfowlEntity;
import net.untitledduckmod.common.helper.MouthGuiHelper;
import net.untitledduckmod.common.screen.MouthMenu;

public class ForgeMouthGuiHelper extends MouthGuiHelper {

    @Override
    protected void openMouthMenuInternal(Player player, WaterfowlEntity entity) {
        if (player instanceof ServerPlayer serverPlayer) {
            NetworkHooks.openScreen(serverPlayer, new MenuProvider() {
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
