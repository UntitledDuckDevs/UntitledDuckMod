package net.untitledduckmod.platform.neoforge;

//? neoforge {

/*import com.google.common.collect.Lists;
import net.neoforged.fml.ModLoadingContext;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.ModConfigSpec;
import net.untitledduckmod.common.platform.service.IUntitledConfig;

import java.util.List;

public class NeoForgeUntitledConfig implements IUntitledConfig {
    //? if >= 26.3 {
    public final ModConfigSpec COMMON_SPEC;
    //?} else {
    public final ModConfigSpec SERVER_SPEC;
    //?}

    public final ModConfigSpec.IntValue DUCK_WEIGHT;
    public final ModConfigSpec.IntValue DUCK_MIN_GROUP_SIZE;
    public final ModConfigSpec.IntValue DUCK_MAX_GROUP_SIZE;
    public final ModConfigSpec.DoubleValue DUCK_FISHING_CHANGE;
    public final ModConfigSpec.BooleanValue DUCK_TAMED_NOT_FOLLOW;
    public final ModConfigSpec.BooleanValue DUCK_BABY_RANDOM_SIZE;

    public final ModConfigSpec.IntValue GOOSE_WEIGHT;
    public final ModConfigSpec.IntValue GOOSE_MIN_GROUP_SIZE;
    public final ModConfigSpec.IntValue GOOSE_MAX_GROUP_SIZE;
    public final ModConfigSpec.BooleanValue GOOSE_TAMED_NOT_FOLLOW;
    public final ModConfigSpec.BooleanValue GOOSE_BABY_RANDOM_SIZE;

    public final ModConfigSpec.BooleanValue ENABLE_FORCE_EAT;
    public final ModConfigSpec.IntValue FORCE_EAT_RANDOM_MIN_TICK;
    public final ModConfigSpec.IntValue FORCE_EAT_RANDOM_MAX_TICK;
    public final ModConfigSpec.IntValue MIN_EGG_LAY_TIME;
    public final ModConfigSpec.IntValue MAX_EGG_LAY_TIME;
    public final ModConfigSpec.DoubleValue FOOD_HEALING_VALUE;

    public final ModConfigSpec.ConfigValue<List<? extends String>>  INTIMIDATION_BLACKLIST;

    public final ModConfigSpec.DoubleValue WHISTLE_RADIUS;
    public final ModConfigSpec.DoubleValue WHISTLE_FOCUS_RANGE;
    public final ModConfigSpec.IntValue DUCK_WHISTLE_COOLDOWN_TICKS;
    public final ModConfigSpec.IntValue GOOSE_WHISTLE_COOLDOWN_TICKS;
    public final ModConfigSpec.IntValue WHISTLE_RECENT_ATTACK_WINDOW_TICKS;

    {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();

        builder.comment("Untitled Duck Mod").push("duck");
        DUCK_WEIGHT = builder.comment("The spawn weight of the duck mob." +
                        "The higher it is, the higher are the spawn rates. See https://minecraft.fandom.com/wiki/Spawn#Animals for an explanation.")
                .worldRestart()
                .defineInRange("duck_spawn_weight", 6, 0, Integer.MAX_VALUE);
        DUCK_MIN_GROUP_SIZE = builder.comment("The minimum number of ducks that should be spawned at once in a group.")
                .worldRestart()
                .defineInRange("duck_min_group_size", 2, 0, Integer.MAX_VALUE);
        DUCK_MAX_GROUP_SIZE = builder
                .comment("The maximum number of ducks that should be spawned at once in a group.")
                .worldRestart()
                .defineInRange("duck_max_group_size", 4, 0, Integer.MAX_VALUE);
        DUCK_FISHING_CHANGE = builder
                .comment("Chance of ducks successfully fishing.")
                .worldRestart()
                .defineInRange("duck_fishing_change", 0.5D, 0.0D, 1);
        DUCK_TAMED_NOT_FOLLOW = builder
                .comment("No more following behavior when tamed.")
                .worldRestart()
                .define("duck_tamed_not_follow", false);
        DUCK_BABY_RANDOM_SIZE = builder
                .comment("Baby model random size (0.25-0.7).")
                .worldRestart()
                .define("duck_baby_random_size", true);
        builder.pop();

        builder.push("goose");
        GOOSE_WEIGHT = builder.comment("The spawn weight of the goose mob." +
                        "The higher it is, the higher are the spawn rates. See https://minecraft.fandom.com/wiki/Spawn#Animals for an explanation.")
                .worldRestart()
                .defineInRange("goose_spawn_weight", 4, 0 , Integer.MAX_VALUE);
        GOOSE_MIN_GROUP_SIZE = builder.comment("The minimum number of geese that should be spawned at once in a group.")
                .worldRestart()
                .defineInRange("goose_min_group_size", 2, 0, Integer.MAX_VALUE);
        GOOSE_MAX_GROUP_SIZE = builder.comment("The maximum number of geese that should be spawned at once in a group.")
                .worldRestart()
                .defineInRange("goose_max_group_size", 4, 0, Integer.MAX_VALUE);
        GOOSE_TAMED_NOT_FOLLOW = builder
                .comment("No more following behavior when tamed.")
                .worldRestart()
                .define("goose_tamed_not_follow", false);
        GOOSE_BABY_RANDOM_SIZE = builder
                .comment("Baby model random size (0.25-0.7).")
                .worldRestart()
                .define("goose_baby_random_size", true);
        builder.pop();

        builder.push("common");
        ENABLE_FORCE_EAT = builder.comment("Enable/disable automatic force-eating for duck/goose")
                .worldRestart()
                .define("enable_force_eat", false);
        FORCE_EAT_RANDOM_MIN_TICK = builder.comment("Min tick before duck/goose auto-eat held food")
                .worldRestart()
                .defineInRange("force_eat_random_min_tick", 500, 0, Integer.MAX_VALUE);
        FORCE_EAT_RANDOM_MAX_TICK = builder.comment("Max tick before duck/goose auto-eat held food")
                .worldRestart()
                .defineInRange("force_eat_random_max_tick", 1000, 0, Integer.MAX_VALUE);
        MIN_EGG_LAY_TIME = builder.comment("Min egg lay time (Ticks)")
                .worldRestart()
                .defineInRange("min_egg_lay_time", 6000, 0, Integer.MAX_VALUE);
        MAX_EGG_LAY_TIME = builder.comment("Max egg lay time (Ticks)")
                .worldRestart()
                .defineInRange("max_egg_lay_time", 12000, 0, Integer.MAX_VALUE);
        FOOD_HEALING_VALUE = builder.comment("Food can heal the health value of duck & goose")
                .worldRestart()
                .defineInRange("food_healing_value", 0.5D, 0D, 100D);
        builder.pop();

        builder.push("intimidation");
        INTIMIDATION_BLACKLIST = builder.comment("Intimidate effects don't work on mobs in the list")
                .worldRestart()
                .defineList("intimidation_blacklist", Lists.newArrayList("modid:test"), s -> s instanceof String);
        builder.pop();

        builder.push("whistle");
        WHISTLE_RADIUS = builder.comment("The radius around the player in which ducks and geese can hear the whistle.")
                .worldRestart()
                .defineInRange("whistle_radius", 24.0D, 0.0D, Double.MAX_VALUE);
        WHISTLE_FOCUS_RANGE = builder.comment("The maximum distance at which geese can be given an attack target.")
                .worldRestart()
                .defineInRange("whistle_focus_range", 28.0D, 0.0D, Double.MAX_VALUE);
        DUCK_WHISTLE_COOLDOWN_TICKS = builder.comment("The cooldown between duck whistle uses, in ticks.")
                .worldRestart()
                .defineInRange("duck_whistle_cooldown_ticks", 50, 0, Integer.MAX_VALUE);
        GOOSE_WHISTLE_COOLDOWN_TICKS = builder.comment("The cooldown between goose whistle uses, in ticks.")
                .worldRestart()
                .defineInRange("goose_whistle_cooldown_ticks", 50, 0, Integer.MAX_VALUE);
        WHISTLE_RECENT_ATTACK_WINDOW_TICKS = builder.comment("How many ticks after attacking a mob the whistle can still target it.")
                .worldRestart()
                .defineInRange("whistle_recent_attack_window_ticks", 200, 0, Integer.MAX_VALUE);
        builder.pop();

        //? if >= 26.3 {
        COMMON_SPEC = builder.build();
        //?} else {
        SERVER_SPEC = builder.build();
        //?}
    }

    public int duckWeight() {
        return DUCK_WEIGHT.get();
    }

    public int duckMinGroupSize() {
        return DUCK_MIN_GROUP_SIZE.get();
    }

    public int duckMaxGroupSize() {
        return DUCK_MAX_GROUP_SIZE.get();
    }

    public double duckFishingChange() {
        return DUCK_FISHING_CHANGE.get();
    }

    public boolean duckTamedNotFollow() {
        return DUCK_TAMED_NOT_FOLLOW.get();
    }

    public boolean duckBabyRandomSize() {
        return DUCK_BABY_RANDOM_SIZE.get();
    }

    public int gooseWeight() {
        return GOOSE_WEIGHT.get();
    }

    public int gooseMinGroupSize() {
        return GOOSE_MIN_GROUP_SIZE.get();
    }

    public int gooseMaxGroupSize() {
        return GOOSE_MAX_GROUP_SIZE.get();
    }

    public boolean gooseTamedNotFollow() {
        return GOOSE_TAMED_NOT_FOLLOW.get();
    }

    public boolean gooseBabyRandomSize() {
        return GOOSE_BABY_RANDOM_SIZE.get();
    }

    public boolean enableForceEat() {
        return ENABLE_FORCE_EAT.get();
    }

    public int forceEatRandomMinTick() {
        return FORCE_EAT_RANDOM_MIN_TICK.get();
    }

    public int forceEatRandomMaxTick() {
        return FORCE_EAT_RANDOM_MAX_TICK.get();
    }

    public int minEggLayTime() {
        return MIN_EGG_LAY_TIME.get();
    }

    public int maxEggLayTime() {
        return MAX_EGG_LAY_TIME.get();
    }

    public float foodHealingValue() {
        try {
            return FOOD_HEALING_VALUE.get().floatValue();
        } catch (Exception e) {
            return 0.5F;
        }
    }

    public List<? extends String> intimidationBlacklist() {
        return INTIMIDATION_BLACKLIST.get();
    }

    public double whistleRadius() {
        return WHISTLE_RADIUS.get();
    }

    public double whistleFocusRange() {
        return WHISTLE_FOCUS_RANGE.get();
    }

    public int duckWhistleCooldownTicks() {
        return DUCK_WHISTLE_COOLDOWN_TICKS.get();
    }

    public int gooseWhistleCooldownTicks() {
        return GOOSE_WHISTLE_COOLDOWN_TICKS.get();
    }

    public int whistleRecentAttackWindowTicks() {
        return WHISTLE_RECENT_ATTACK_WINDOW_TICKS.get();
    }

    public void setup() {
        //? if >= 26.3 {
        ModLoadingContext.get().getActiveContainer().registerConfig(ModConfig.Type.LOCAL, COMMON_SPEC, "untitledduckmod-common.toml");
        //?} else {
        ModLoadingContext.get().getActiveContainer().registerConfig(ModConfig.Type.SERVER, SERVER_SPEC);
        //?}
    }
}
*///?}
