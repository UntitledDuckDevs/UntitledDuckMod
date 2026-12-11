package net.untitledduckmod.common.helper;

import net.minecraft.resources.Identifier;

public class Ids {
    public static final String MOD_ID = "untitledduckmod";

    public static Identifier mod(String path) {
        return of(MOD_ID, path);
    }

    public static Identifier mc(String path) {
        return of("minecraft", path);
    }

    public static Identifier of(String namespace, String path) {
        //? if >= 1.21.1 {
        return Identifier.fromNamespaceAndPath(namespace, path);
        //?} else {
        /*return new Identifier(namespace, path);
        *///?}
    }
}
