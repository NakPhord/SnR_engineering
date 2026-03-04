package np_mods.snr_engineering.spell.component.target;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import np_mods.snr_engineering.util.Utils;

public abstract class SpellTarget implements Cloneable{

    protected Vec3d direction;

    public SpellTarget(){
        direction = new Vec3d(0, 0, 0);
    }

    public Vec3d getDirection() {
        return Utils.copyVec3d(direction);
    }
    public void setDirection(Vec3d direction) {
        this.direction = direction;
    }
    public abstract void setDefaultDirection();
    public void addDirection(Vec3d anotherDirection) {
        direction = direction.add(anotherDirection);
    }
    public void normalizeDirection() {
        direction.normalize();
    }

    public abstract BlockPos getBlockPos();
    public abstract Vec3d getPos();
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
