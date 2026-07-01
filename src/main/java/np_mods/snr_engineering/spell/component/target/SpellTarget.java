package np_mods.snr_engineering.spell.component.target;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import np_mods.snr_engineering.util.Utils;

public abstract class SpellTarget implements Cloneable{

    protected Vec3d direction = null;

    public SpellTarget(){}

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

    public abstract boolean isExist();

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
}
