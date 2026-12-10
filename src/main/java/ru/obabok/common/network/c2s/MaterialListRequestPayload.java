package ru.obabok.common.network.c2s;


import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import ru.obabok.common.References;

public record MaterialListRequestPayload(long jobId) implements CustomPacketPayload {
    public static final ResourceLocation material_list_request = ResourceLocation.fromNamespaceAndPath(References.MOD_ID, "material_list_request");
    public static final CustomPacketPayload.Type<MaterialListRequestPayload> ID = new CustomPacketPayload.Type<>(material_list_request);

    public static final StreamCodec<RegistryFriendlyByteBuf, MaterialListRequestPayload> CODEC =
            StreamCodec.of((buf, payload) -> buf.writeLong(payload.jobId()),
                    buf -> new MaterialListRequestPayload(buf.readLong()));


    @Override
    public @NotNull Type<? extends CustomPacketPayload> type() {
        return ID;
    }
}
