package np_mods.snr_engineering.util;

import net.minecraft.entity.*;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import np_mods.snr_engineering.spell.component.target.*;
import np_mods.snr_engineering.spell.component.target.cases.BlockTarget;
import np_mods.snr_engineering.spell.component.target.cases.EntityTarget;

import java.util.*;

public class Utils {
    public static Long longFromIdentifier(Identifier identifier) {
        String identifierString = identifier.getNamespace() + ":" + identifier.getPath();
        long result = 0;

        for (int i = 0, shift = 0; i < identifierString.length(); i++, shift = (shift + 8) % 64) {
            result ^= (((long) (identifierString.charAt(i) & 0xFF)) << shift);
        }

        return result;
    }

    public static Vec3d copyVec3d(Vec3d v) {
        return new Vec3d(v.x, v.y, v.z);
    }

    public static Vec3d vectorProduct(Vec3d first, Vec3d second) {
        double x1 = first.x;
        double y1 = first.y;
        double z1 = first.z;
        double x2 = second.x;
        double y2 = second.y;
        double z2 = second.z;
        return new Vec3d(y1 * z2 - y2 * z1, z1 * x2 - x1 * z2, x1 * y2 - x2 * y1);
    }

    public static List<SpellTarget> getClosestTargets(SpellTarget source, Box box, SpellTargetType type) {
        List<RelativeTarget> targets = new ArrayList<>();
        Vec3d sourcePos = source.getCastPos();

        for (SpellTarget target : getTargetsInBox(type, box, source.getWorld())) {
            targets.add(new RelativeTarget(target, target.getCastPos().squaredDistanceTo(sourcePos)));
        }
        targets.sort(Comparator.comparingDouble(t -> t.distance));

        return targets.stream().map(t -> t.target).filter(t -> !t.equals(source)).toList();
    }

    public static Set<SpellTarget> getTargetsInBox(SpellTargetType type, Box box, World world) {
        Set<SpellTarget> targetList = new HashSet<>();
        if (type.is(SpellTargetType.BLOCK_CONSEQUENCES)) {
            BlockPos blockPos1 = BlockPosFromVec3d(new Vec3d(box.minX, box.minY, box.minZ));
            BlockPos blockPos2 = BlockPosFromVec3d(new Vec3d(box.maxX, box.maxY, box.maxZ));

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
        }

        if (type.is(SpellTargetType.ENTITY_CONSEQUENCES)) {
            List<Entity> entityList = world.getOtherEntities(null, box);

            for (Entity entity : entityList) {
                SpellTarget target = type.getTargetFromEntity(entity);
                if (target != null)
                    targetList.add(target);
            }
        }

        return targetList;
    }

    public static SpellTarget raycastTarget(SpellTarget source, SpellTargetType type, Vec3d start, Vec3d direction, boolean side) {
        Vec3d end = start;
        end = end.add(direction);

        SpellTarget targetE = null, targetB = null;
        Entity entity;
        if (source instanceof EntityTarget)
            entity = ((EntityTarget) source).getEntity();
        else
            entity = new MarkerEntity(EntityType.MARKER, source.getWorld());

        Box box = entity
                .getBoundingBox()
                .stretch(entity.getRotationVecClient().multiply(end.length()))
                .expand(1.0D, 1.0D, 1.0D);
        EntityHitResult resultE = ProjectileUtil.raycast(
                entity,
                start,
                end,
                box,
                (e) -> !e.isSpectator(),
                end.length() * end.length()
        );
        if (resultE != null)
            targetE = type.getTargetFromEntity(resultE.getEntity());

        BlockHitResult resultB = source.getWorld().raycast(new RaycastContext(
                start,
                end,
                RaycastContext.ShapeType.OUTLINE,
                RaycastContext.FluidHandling.NONE,
                entity
        ));
        if (resultB != null && type.is(SpellTargetType.BLOCK_CONSEQUENCES))
            targetB =
                    side ?
                    new BlockTarget(resultB.getBlockPos().add(resultB.getSide().getVector()), source.getWorld()) :
                    new BlockTarget(resultB.getBlockPos(), source.getWorld());

        if (targetB == null)
            return targetE;
        if (targetE == null)
            return targetB;

        if (resultB.squaredDistanceTo(entity) > resultE.squaredDistanceTo(entity))
            return targetB;
        else
            return targetE;
    }

    public static BlockPos BlockPosFromVec3d(Vec3d vec) {
        int x = (int) Math.floor(vec.x);
        int y = (int) Math.floor(vec.y);
        int z = (int) Math.floor(vec.z);
        return new BlockPos(x, y, z);
    }

    private static class RelativeTarget {
        public SpellTarget target;
        public double distance;

        public RelativeTarget(SpellTarget target, double distance) {
            this.target = target;
            this.distance = distance;
        }
    }
}