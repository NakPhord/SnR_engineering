package np_mods.snr_engineering.network.S2C;

import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.PacketByteBuf;
import np_mods.snr_engineering.data.EntityDataSaver;
import np_mods.snr_engineering.util.nbt.NbtHelper;

import java.util.HashSet;
import java.util.Set;

public class RunesSyncS2CPacket {

    public static void receive(MinecraftClient client, ClientPlayNetworkHandler handler,
                               PacketByteBuf buf, PacketSender responseSender) {
        try {
            long[] arr = buf.readLongArray();
            Set<Long> rawIds = new HashSet<>();
            for (long l : arr) {
                rawIds.add(l);
            }

            assert client.player != null;
            NbtCompound nbt = ((EntityDataSaver) client.player).getPersistentData();
            NbtHelper helper = new NbtHelper(nbt, "openedRunes");
            helper.writeLongSet(rawIds);
            helper.put();
        } catch (Exception e) {
            System.out.println("Trying to sync runes, without runes to sync");
        }
    }
}
