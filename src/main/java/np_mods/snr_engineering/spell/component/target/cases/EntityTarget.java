package np_mods.snr_engineering.spell.component.target.cases;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import np_mods.snr_engineering.spell.component.target.SpellTarget;
import np_mods.snr_engineering.spell.component.target.SpellTargetType;

import java.util.Objects;


public class EntityTarget extends SpellTarget {

    Entity entity;

    public EntityTarget (Entity entity) {
        this.entity = entity;
    }

    public Entity getEntity() {
        return entity;
    }

    @Override
    protected void setDefaultDirection() {
        direction = entity.getRotationVecClient();
    }

    @Override
    public BlockPos getBlockPos() {
        return entity.getBlockPos();
    }

    @Override
    public Vec3d getCastPos() {
        return entity.getEyePos();
    }

    @Override
    public Vec3d getRealPos() {
        return entity.getPos();
    }

    @Override
    public World getWorld() {
        return entity.getWorld();
    }

    @Override
    public SpellTargetType getType() {
        return new SpellTargetType(SpellTargetType.ENTITY);
    }

    @Override
    public boolean isExist() {
        return entity.getRemovalReason() == null && entity.isAlive();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof EntityTarget that)) return false;
        return Objects.equals(entity, that.entity);
    }

    @Override
    public int hashCode() {
        return Objects.hash(entity);
    }
}
