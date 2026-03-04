package np_mods.snr_engineering.data;

import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.network.ServerPlayerEntity;
import np_mods.snr_engineering.network.ModPackets;

public class ManaData {

    private static final double MAX_MANA = 10000;

    public static double changeMana(EntityDataSaver player, double amount) {
        NbtCompound nbt = player.getPersistentData();

        double mana = nbt.getDouble("mana");

        mana += amount;

        if (mana > MAX_MANA)
            mana = MAX_MANA;

        if (mana < 0)
            mana = 0;

        nbt.putDouble("mana", mana);
        sync((ServerPlayerEntity) player);

        return mana;
    }

    public static void sync(ServerPlayerEntity player) {
        NbtCompound nbt = ((EntityDataSaver) player).getPersistentData();
        double mana = nbt.getDouble("mana");

        PacketByteBuf buf = PacketByteBufs.create();
        buf.writeDouble(mana);
        ServerPlayNetworking.send(player, ModPackets.MANA_SYNC_ID, buf);
    }

    public static double manaPercent(EntityDataSaver player) {
        NbtCompound nbt = player.getPersistentData();
        double mana = nbt.getDouble("mana");

        nbt.putDouble("mana", mana);

        return mana / MAX_MANA;
    }
}
