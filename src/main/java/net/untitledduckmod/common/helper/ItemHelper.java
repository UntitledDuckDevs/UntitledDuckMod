package net.untitledduckmod.common.helper;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public class ItemHelper {

    public static void consumeItem(Player player, ItemStack stack) {
        //? if >= 1.21.1 {
        stack.consume(1, player);
        //?} else {
        /*if (!hasInfiniteMaterials(player)) {
            stack.shrink(1);
        }
        *///?}
    }

    public static boolean hasInfiniteMaterials(Player player) {
        //? if >= 1.21.11 {
        return player.hasInfiniteMaterials();
        //?} else {
        /*return player.getAbilities().instabuild;
        *///?}
    }
}
