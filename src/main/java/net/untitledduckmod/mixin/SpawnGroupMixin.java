package net.untitledduckmod.mixin;

import net.minecraft.world.entity.MobCategory;
import net.untitledduckmod.common.entity.CustomSpawnGroup;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Arrays;

// credit to hybrid aquatic for the code
@SuppressWarnings("unused")
@Mixin(MobCategory.class)
public class SpawnGroupMixin {

    //? forge {
    /*@Inject(method = "<clinit>", at = @At("TAIL"))
    private static void addGroups(CallbackInfo ci) {
        CustomSpawnGroup group = CustomSpawnGroup.WATERFOWL;
        MobCategory spawnGroup = MobCategory.byName(group.name);
        if (spawnGroup == null) {
            spawnGroup = MobCategory.create(
                    group.name,
                    group.name,
                    group.spawnCap,
                    group.peaceful,
                    group.rare,
                    group.immediateDespawnRange);
        }
        group.spawnGroup = spawnGroup;
    }
    *///?} else {

    //? if >= 26.2 {
    SpawnGroupMixin(String enumname, int ordinal, String name, String debugAbbreviation, int spawnCap, boolean peaceful, boolean rare, int immediateDespawnRange) {
        throw new AssertionError();
    }
    //?} else {
    /*SpawnGroupMixin(String enumname, int ordinal, String name, int spawnCap, boolean peaceful, boolean rare, int immediateDespawnRange) {
        throw new AssertionError();
    }
    *///?}

    @Shadow
    @Mutable
    @Final
    private static MobCategory[] $VALUES;

    @Unique
    private static MobCategory untitledDuck$createSpawnGroup(String enumname, int ordinal, CustomSpawnGroup spawnGroup) {
        //? if >= 26.2 {
        return ((MobCategory)(Object) new SpawnGroupMixin(enumname, ordinal, spawnGroup.name, spawnGroup.name.toLowerCase(), spawnGroup.spawnCap, spawnGroup.peaceful, spawnGroup.rare, spawnGroup.immediateDespawnRange));
        //?} else {
        /*return ((MobCategory)(Object) new SpawnGroupMixin(enumname, ordinal, spawnGroup.name, spawnGroup.spawnCap, spawnGroup.peaceful, spawnGroup.rare, spawnGroup.immediateDespawnRange));
        *///?}
    }

    @Inject(method = "<clinit>", at = @At(value = "FIELD", target = "Lnet/minecraft/world/entity/MobCategory;$VALUES:[Lnet/minecraft/world/entity/MobCategory;", shift = At.Shift.AFTER, opcode = Opcodes.PUTSTATIC))
    private static void addGroups(CallbackInfo ci) {
        int vanillaSpawnGroupsLength = $VALUES.length;
        CustomSpawnGroup[] groups = CustomSpawnGroup.values();
        $VALUES = Arrays.copyOf($VALUES, vanillaSpawnGroupsLength + groups.length);

        for(int i = 0; i < groups.length; i++) {
            int pos = vanillaSpawnGroupsLength + i;
            CustomSpawnGroup spawnGroup = groups[i];
            spawnGroup.spawnGroup = $VALUES[pos] = untitledDuck$createSpawnGroup(spawnGroup.name(), pos, spawnGroup);
        }
    }
    //?}
}
