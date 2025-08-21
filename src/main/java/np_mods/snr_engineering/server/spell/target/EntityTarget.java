package np_mods.snr_engineering.server.spell.target;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import java.util.Objects;


public class EntityTarget implements SpellTarget{

    Entity entity;
    SpellTargetType type;

    public EntityTarget (Entity entity, SpellTargetType type) {
        this.entity = entity;
        this.type = type;
    }

    public Entity getEntity() {
        return entity;
    }

    @Override
    public BlockPos getBlockPos() {
        return entity.getBlockPos();
    }

    public Vec3d getPos() {
        return entity.getEyePos();
    }

    public World getWorld() {
        return entity.getWorld();
    }

    public SpellTargetType getType() {
        return type;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof EntityTarget that)) return false;
        return Objects.equals(entity, that.entity) && type == that.type;
    }

    @Override
    public int hashCode() {
        return Objects.hash(entity, type);
    }
}
