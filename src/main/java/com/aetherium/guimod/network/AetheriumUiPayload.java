package com.aetherium.guimod.network;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

/** One-byte open-menu request sent by the Paper ControlGUI plugin. */
public record AetheriumUiPayload(byte action) implements CustomPayload {
    public static final Id<AetheriumUiPayload> ID =
            new Id<>(Identifier.of("aetherium", "ui"));
    public static final PacketCodec<RegistryByteBuf, AetheriumUiPayload> CODEC =
            PacketCodec.tuple(PacketCodecs.BYTE, AetheriumUiPayload::action, AetheriumUiPayload::new);

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
