package net.untitledduckmod.common.screen;

//? if >= 1.21.11 {

import net.minecraft.world.entity.player.Inventory;

public interface ExtendedFactory<T, D> {
    T create(int syncId, Inventory inventory, D data);
}
//?}
