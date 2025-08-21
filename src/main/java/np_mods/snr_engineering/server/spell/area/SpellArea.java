package np_mods.snr_engineering.server.spell.area;

import net.minecraft.entity.Entity;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import np_mods.snr_engineering.server.spell.target.BlockTarget;
import np_mods.snr_engineering.server.spell.target.EntityTarget;
import np_mods.snr_engineering.server.spell.target.SpellTarget;
import np_mods.snr_engineering.server.spell.target.SpellTargetType;
import np_mods.snr_engineering.util.ModUtils;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public abstract class SpellArea {

    protected final int INSTANT = 0;

    public abstract int getDuration();

    public abstract Set<SpellTarget> getTargets(SpellTarget origin, Vec3d direction, SpellTargetType type);

    protected static Set<SpellTarget> getTargetsInBox(SpellTargetType type, Box box, World world) {
        Set<SpellTarget> targetList = new HashSet<>();
        switch (type) {
            case BLOCK:
                BlockPos blockPos1 = ModUtils.BlockPosFromVec3d(new Vec3d(box.minX, box.minY, box.minZ));
                BlockPos blockPos2 = ModUtils.BlockPosFromVec3d(new Vec3d(box.maxX, box.maxY, box.maxZ));

                int minEdgeX = Math.min(blockPos1.getX(), blockPos2.getX());
                int maxEdgeX = Math.max(blockPos1.getX(), blockPos2.getX());
                int minEdgeY = Math.min(blockPos1.getY(), blockPos2.getY());
                int maxEdgeY = Math.max(blockPos1.getY(), blockPos2.getY());
                int minEdgeZ = Math.min(blockPos1.getZ(), blockPos2.getZ());
                int maxEdgeZ = Math.max(blockPos1.getZ(), blockPos2.getZ());

                for (int x = minEdgeX; x <= maxEdgeX; x++) {
                    for (int y = minEdgeY; y <= maxEdgeY; y++) {
                        for (int z = minEdgeZ; z <= maxEdgeZ; z++) {
                            targetList.add(new BlockTarget(new BlockPos(x, y, z), world));
                        }
                    }
                }
                break;
            case PLAYER:
                List<PlayerEntity> playerList = world.getPlayers(TargetPredicate.DEFAULT, null, box);

                for (PlayerEntity player : playerList) {
                    targetList.add(new EntityTarget(player, SpellTargetType.PLAYER));
                }
                break;
            case ENTITY:
                List<Entity> entityList = world.getOtherEntities(null, box);

                for (Entity entity : entityList) {
                    targetList.add(new EntityTarget(entity, SpellTargetType.ENTITY));
                }
        }
        return targetList;
    }
}
