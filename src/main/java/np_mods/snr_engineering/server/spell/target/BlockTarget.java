package np_mods.snr_engineering.server.spell.target;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import java.util.Objects;

public class BlockTarget implements SpellTarget{

    BlockPos blockPos;
    World world;

    public BlockTarget (BlockPos blockPos, World world) {
        this.blockPos = blockPos;
        this.world = world;
    }

    @Override
    public BlockPos getBlockPos() {
        return blockPos;
    }

    @Override
    public Vec3d getPos() {
        return blockPos.toCenterPos();
    }

    @Override
    public World getWorld() {
        return world;
    }

    @Override
    public SpellTargetType getType() {
        return SpellTargetType.BLOCK;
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
