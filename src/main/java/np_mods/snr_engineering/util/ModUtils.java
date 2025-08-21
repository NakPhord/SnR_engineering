package np_mods.snr_engineering.util;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public class ModUtils {

    public static BlockPos BlockPosFromVec3d (Vec3d vec) {
        int x = (int) Math.floor(vec.x);
        int y = (int) Math.floor(vec.y);
        int z = (int) Math.floor(vec.z);
        return new BlockPos(x, y, z);
    }
}
