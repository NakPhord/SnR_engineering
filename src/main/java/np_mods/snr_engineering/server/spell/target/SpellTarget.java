package np_mods.snr_engineering.server.spell.target;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import java.util.List;

public interface SpellTarget {

    BlockPos getBlockPos();
    Vec3d getPos();
    World getWorld();

    SpellTargetType getType();
}
