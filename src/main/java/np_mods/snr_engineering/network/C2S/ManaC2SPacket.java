package np_mods.snr_engineering.network.C2S;

import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayNetworkHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import np_mods.snr_engineering.data.EntityDataSaver;
import np_mods.snr_engineering.data.ManaData;

public class ManaC2SPacket {

    public static void receive(MinecraftServer server, ServerPlayerEntity player, ServerPlayNetworkHandler handler,
                               PacketByteBuf buf, PacketSender responseSender) {
        try {
            ManaData.changeMana(((EntityDataSaver) player), buf.readDouble());
        } catch (Exception e) {
            System.out.println("Trying to change mana, without amount to change");
        }
    }
}
