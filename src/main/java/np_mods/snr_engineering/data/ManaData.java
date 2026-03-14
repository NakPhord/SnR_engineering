package np_mods.snr_engineering.data;

import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.network.ServerPlayerEntity;
import np_mods.snr_engineering.network.ModPackets;
import np_mods.snr_engineering.registry.ModAttributes;

public class ManaData {

    private static double getMaxMana(EntityDataSaver player) {
        EntityAttributeInstance attribute = ((LivingEntity) player).getAttributeInstance(ModAttributes.GENERIC_MAX_MANA);
        return attribute == null ? 1 : attribute.getBaseValue();
    }

    public static double changeMana(EntityDataSaver player, double amount) {
        NbtCompound nbt = player.getPersistentData();

        double mana = nbt.getDouble("mana");

        mana += amount;

        double maxMana = getMaxMana(player);
        if (mana > maxMana)
            mana = maxMana;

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

        return mana / getMaxMana(player);
    }
}
