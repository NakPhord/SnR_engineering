package np_mods.snr_engineering.data;

import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.network.ModPackets;
import np_mods.snr_engineering.util.Utils;
import np_mods.snr_engineering.util.nbt.NbtHelper;
import np_mods.snr_engineering.util.rune.Runes;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class OpenedRunesData {

    public static void unlockRunes(EntityDataSaver player, Set<Identifier> runesIdentifiers) {
        NbtCompound nbt = player.getPersistentData();

        NbtHelper helper = new NbtHelper(nbt, "openedRunes");

        Set<Long> newRawIds = runesIdentifiers.stream().map(Utils::longFromIdentifier).collect(Collectors.toSet());
        helper.get();
        Set<Long> storedRawIds = helper.readLongSet();
        storedRawIds.addAll(newRawIds);

        helper.clear();
        helper.writeLongSet(storedRawIds);
        helper.put();

        sync((ServerPlayerEntity) player);
    }

    public static void resetRunes(EntityDataSaver player) {
        NbtCompound nbt = player.getPersistentData();

        NbtHelper helper = new NbtHelper(nbt, "openedRunes");

        Set<Long> rawIds = new HashSet<>(List.of(
                Utils.longFromIdentifier(new Identifier(SnREngineering.MOD_ID, "start")),
                Utils.longFromIdentifier(new Identifier(SnREngineering.MOD_ID, "empty"))
        ));

        helper.clear();
        helper.writeLongSet(rawIds);
        helper.put();

        sync((ServerPlayerEntity) player);
    }

    public static void sync(ServerPlayerEntity player) {
        NbtCompound nbt = ((EntityDataSaver) player).getPersistentData();

        NbtHelper helper = new NbtHelper(nbt, "openedRunes");
        if (helper.hasntKey()) {
            resetRunes((EntityDataSaver) player);
            return;
        }
        helper.get();
        Set<Long> rawIds = helper.readLongSet();

        long[] arr = new long[rawIds.size()];
        int i = 0;
        for (Long l : rawIds) {
            arr[i] = l;
            i++;
        }

        PacketByteBuf buf = PacketByteBufs.create();
        buf.writeLongArray(arr);
        ServerPlayNetworking.send(player, ModPackets.RUNES_SYNC_ID, buf);
    }

    public static Set<Identifier> getOpenedRunes(EntityDataSaver player) {
        NbtCompound nbt = player.getPersistentData();

        NbtHelper helper = new NbtHelper(nbt, "openedRunes");
        helper.get();
        Set<Long> rawIds = helper.readLongSet();

        return rawIds.stream().map(r -> Runes.getRuneData(r).getIdentifier()).collect(Collectors.toSet());
    }
}
