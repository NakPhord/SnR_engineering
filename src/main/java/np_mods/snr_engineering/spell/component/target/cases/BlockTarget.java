package np_mods.snr_engineering.spell.component.target.cases;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import np_mods.snr_engineering.spell.component.target.SpellTarget;
import np_mods.snr_engineering.spell.component.target.SpellTargetType;

import java.util.Objects;

public class BlockTarget extends SpellTarget {

    BlockPos blockPos;
    World world;

    public BlockTarget (BlockPos blockPos, World world) {
        this.blockPos = blockPos;
        this.world = world;
    }

    @Override
    protected void setDefaultDirection() {
    }

    public BlockPos getBlockPos() {
        return blockPos;
    }

    public Vec3d getPos() {
        return blockPos.toCenterPos();
    }

    public World getWorld() {
        return world;
    }

    @Override
    public SpellTargetType getType() {
        return new SpellTargetType(SpellTargetType.BLOCK);
    }

    @Override
    public boolean isExist() {
        return (getPos().y >= -64) && (getPos().y <= 319);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this)
            return true;
        return (obj instanceof BlockTarget
                && ((BlockTarget) obj).blockPos.equals(this.blockPos)
                && ((BlockTarget) obj).world.equals(this.world));
    }

    @Override
    public int hashCode() {
        return Objects.hash(blockPos, world);
    }
}
