package np_mods.snr_engineering.util;

import net.minecraft.nbt.NbtCompound;

public interface NbtSerializer<T> {

    NbtCompound makeCompound(T object);

    T makeObject(NbtCompound compound);
}
