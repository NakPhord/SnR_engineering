package np_mods.snr_engineering.spell.component.target;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import np_mods.snr_engineering.spell.serializer.Vec3dSerializer;
import np_mods.snr_engineering.util.NbtStateSerializable;
import np_mods.snr_engineering.util.Utils;

public abstract class SpellTarget implements Cloneable, NbtStateSerializable {
    protected static final Vec3dSerializer vec3dSerializer = new Vec3dSerializer();

    protected Vec3d direction = null;

    protected SpellTarget() {}

    public Vec3d getDirection() {
        if (direction == null)
            setDefaultDirection();
        return Utils.copyVec3d(direction);
    }

    public void setDirection(Vec3d direction) {
        this.direction = Utils.copyVec3d(direction);
    }
    protected abstract void setDefaultDirection();

    public abstract BlockPos getBlockPos();
    public abstract Vec3d getCastPos();
    public abstract Vec3d getRealPos();
    public abstract World getWorld();

    public abstract SpellTargetType getType();

    public abstract boolean notExist();

    @Override
    public SpellTarget clone() {
        try {
            SpellTarget clone = (SpellTarget) super.clone();
            clone.direction = Utils.copyVec3d(direction);
            return clone;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }

    @Override
    public NbtCompound makeStateCompound() {
        NbtCompound compound = new NbtCompound();
        compound.put("direction", vec3dSerializer.makeCompound(direction));
        return compound;
    }

    @Override
    public void loadStateFrom(NbtCompound compound) {
        direction = vec3dSerializer.makeObject(compound.getCompound("direction"));
    }
}
