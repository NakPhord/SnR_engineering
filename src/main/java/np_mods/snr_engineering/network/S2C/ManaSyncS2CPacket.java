package np_mods.snr_engineering.network.S2C;

import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.PacketByteBuf;
import np_mods.snr_engineering.data.EntityDataSaver;
import np_mods.snr_engineering.spell.component.element.Element;
import np_mods.snr_engineering.spell.component.element.Elements;

public class ManaSyncS2CPacket {

    public static void receive(MinecraftClient client, ClientPlayNetworkHandler handler,
                               PacketByteBuf buf, PacketSender responseSender) {
        try {
            assert client.player != null;
            NbtCompound nbt = ((EntityDataSaver) client.player).getPersistentData();
            nbt.putDouble("mana", buf.readDouble());
            for (Element element : Elements.getElements()) {
                nbt.putDouble("mana." + element.getId(), buf.readDouble());
            }
        } catch (Exception e) {
            System.out.println("Trying to sync mana, without amount to sync");
        }
    }
}
