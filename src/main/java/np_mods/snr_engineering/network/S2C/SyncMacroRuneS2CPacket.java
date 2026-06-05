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
import np_mods.snr_engineering.spell.pattern.SpellPattern;
import np_mods.snr_engineering.spell.pattern.rune.Runes;

public class SyncMacroRuneS2CPacket {

    public static void receive(MinecraftClient client, ClientPlayNetworkHandler handler,
                               PacketByteBuf buf, PacketSender responseSender) {
        long id = buf.readLong();
        String name = buf.readString();
        NbtCompound nbt = buf.readNbt();
        Runes.registryMacroRune(id, name, SpellPattern.getSpellPatternFromNBT(nbt));

        int iconWidth = buf.readInt();
        int iconHeight = buf.readInt();
        NativeImage icon = new NativeImage(NativeImage.Format.RGBA, iconWidth, iconHeight, true);
        for (int x = 0; x < iconWidth; x++) {
            for (int y = 0; y < iconHeight; y++) {
                icon.setColor(x, y, buf.readInt());
            }
        }

        Identifier identifier = new Identifier(SnREngineering.MOD_ID, id + "/icon");
        NativeImageBackedTexture dynamicTexture = new NativeImageBackedTexture(icon);
        MinecraftClient.getInstance().getTextureManager().registerTexture(identifier, dynamicTexture);
    }
}
