package np_mods.snr_engineering.util;

import net.minecraft.nbt.NbtCompound;

public interface NbtStateSerializable {

    NbtCompound makeStateCompound();

    void loadStateFrom(NbtCompound compound);
}
