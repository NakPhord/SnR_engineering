package np_mods.snr_engineering.spell.serializer;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.math.Vec3d;
import np_mods.snr_engineering.util.NbtSerializer;

public class Vec3dSerializer implements NbtSerializer<Vec3d> {

    @Override
    public NbtCompound makeCompound(Vec3d object) {
        NbtCompound compound = new NbtCompound();
        if (object == null) {
            compound.putString("null", "null");
            return compound;
        }
        compound.putDouble("x", object.x);
        compound.putDouble("y", object.y);
        compound.putDouble("z", object.z);
        return compound;
    }

    @Override
    public Vec3d makeObject(NbtCompound compound) {
        if (compound.contains("null")) {
            return null;
        }
        return new Vec3d(
                compound.getDouble("x"),
                compound.getDouble("y"),
                compound.getDouble("z"));
    }
}
