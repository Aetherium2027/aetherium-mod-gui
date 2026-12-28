package com.aetherium.guimod.network;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

/** One-byte open-menu request sent by the Paper ControlGUI plugin. */
public record AetheriumUiPayload(byte action) implements CustomPacketPayload {
    public static final Type<AetheriumUiPayload> ID =
            new Type<>(ResourceLocation.fromNamespaceAndPath("aetherium", "ui"));
    public static final StreamCodec<RegistryFriendlyByteBuf, AetheriumUiPayload> CODEC =
            StreamCodec.composite(ByteBufCodecs.BYTE, AetheriumUiPayload::action, AetheriumUiPayload::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return ID;
    }
}
