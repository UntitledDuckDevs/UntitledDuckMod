package net.untitledduckmod.platform.forge;

//? forge {

/*import net.untitledduckmod.common.helper.Ids;
import com.mojang.serialization.Codec;
import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;
import net.minecraftforge.common.world.BiomeModifier;
import net.minecraftforge.common.world.ModifiableBiomeInfo;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ForgeBiomeModifier implements BiomeModifier {
    private static final String BIOME_MODIFIER_NAME = "untitled_spawns";
    public static final DeferredRegister<Codec<? extends BiomeModifier>> BIOME_MODIFIERS =
            DeferredRegister.create(ForgeRegistries.Keys.BIOME_MODIFIER_SERIALIZERS, Ids.MOD_ID);
    private static final RegistryObject<Codec<? extends BiomeModifier>> SERIALIZER =
            BIOME_MODIFIERS.register(BIOME_MODIFIER_NAME, ForgeBiomeModifier::makeCodec);

    @Override
    public void modify(Holder<Biome> biome, Phase phase, ModifiableBiomeInfo.BiomeInfo.Builder builder) {
        if (phase == Phase.ADD) {
            ForgeRegistryHelper.addBiomeSpawns(biome, builder);
        }
    }

    @Override
    public Codec<? extends BiomeModifier> codec() {
        return SERIALIZER.get();
    }

    public static Codec<ForgeBiomeModifier> makeCodec() {
        return Codec.unit(ForgeBiomeModifier::new);
    }
}
*///?}
