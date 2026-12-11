package net.untitledduckmod.common.packet;

//? if >= 1.21.1 {
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
//?}

public record MouthData(int holderType, int entityId) {
    //? if >= 1.21.1 {
    public static final StreamCodec<RegistryFriendlyByteBuf, MouthData> CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, MouthData::holderType,
            ByteBufCodecs.VAR_INT, MouthData::entityId,
            MouthData::new
    );
    //?}
}
