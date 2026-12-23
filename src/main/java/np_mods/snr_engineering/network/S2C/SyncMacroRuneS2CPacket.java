package np_mods.snr_engineering.network.S2C;

import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.spell.serializer.PatternSerializer;
import np_mods.snr_engineering.registry.internal.RuneTypes;

public class SyncMacroRuneS2CPacket {
    private static final PatternSerializer patternSerializer = new PatternSerializer();
    private static final int IMAGE_SIZE = 16;

    public static void receive(MinecraftClient client, ClientPlayNetworkHandler handler,
                               PacketByteBuf buf, PacketSender responseSender) {
        long id = buf.readLong();
        String name = buf.readString();
        NbtCompound nbt = buf.readNbt();
        assert nbt != null;
        RuneTypes.registryMacroRune(id, name,  patternSerializer.makeObject(nbt));

        NativeImage icon = new NativeImage(NativeImage.Format.RGBA, IMAGE_SIZE, IMAGE_SIZE, true);
        int[] colors = buf.readIntArray();
        int pixel = 0;
        for (int x = 0; x < IMAGE_SIZE; x++) {
            for (int y = 0; y < IMAGE_SIZE; y++) {
                icon.setColor(x, y, colors[pixel]);
                pixel++;
            }
        }

        Identifier identifier = new Identifier(SnREngineering.MOD_ID, id + "/icon");
        NativeImageBackedTexture dynamicTexture = new NativeImageBackedTexture(icon);
        MinecraftClient.getInstance().getTextureManager().registerTexture(identifier, dynamicTexture);
    }
}
