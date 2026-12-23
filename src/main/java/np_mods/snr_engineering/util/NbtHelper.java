package np_mods.snr_engineering.util;

import net.minecraft.nbt.NbtCompound;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

public class NbtHelper {

    public static void writeLongSet(NbtCompound compound, String id, Set<Long> set) {
        compound.putLongArray(id, set.stream().toList());
    }

    public static Set<Long> readLongSet(NbtCompound compound, String id) {
        return Arrays.stream(compound.getLongArray(id)).boxed().collect(Collectors.toSet());
    }
}
