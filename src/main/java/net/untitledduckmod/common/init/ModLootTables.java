package net.untitledduckmod.common.init;

import net.untitledduckmod.common.helper.Ids;

//? if >= 1.21.1 {
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
//?} else {
/*import net.minecraft.resources.Identifier;
*///?}
import net.minecraft.world.level.storage.loot.LootTable;


public class ModLootTables {

    //? if >= 1.21.1 {
    public static final ResourceKey<LootTable> DUCK_LAY = register("gameplay/duck_lay");
    public static final ResourceKey<LootTable> GOOSE_LAY = register("gameplay/goose_lay");

    private static ResourceKey<LootTable> register(String name) {
        return ResourceKey.create(Registries.LOOT_TABLE, Ids.mod(name));
    }
    //?} else {
    /*public static final Identifier DUCK_LAY = Ids.mod("gameplay/duck_lay");
    public static final Identifier GOOSE_LAY = Ids.mod("gameplay/goose_lay");
    *///?}
}
