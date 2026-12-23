package np_mods.snr_engineering.spell.component.target.cases;

import net.minecraft.entity.Entity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.spell.component.target.SpellTarget;
import np_mods.snr_engineering.spell.component.target.SpellTargetType;

import java.util.Objects;
import java.util.UUID;


public class EntityTarget extends SpellTarget {

    private UUID entityUUID;
    private Entity entity;

    public EntityTarget (Entity entity) {
        if (entity != null) {
            this.entityUUID = entity.getUuid();
        }
        this.entity = entity;
    }

    public Entity getEntity() {
        if (entity == null || entity.isRemoved()) {
            for (ServerWorld world : SnREngineering.SERVER_INSTANCE.getWorlds()) {
                entity = world.getEntity(entityUUID);
                if (entity != null) {
                    break;
                }
            }
        }
        return entity;
    }

    @Override
    protected void setDefaultDirection() {
        direction = getEntity().getRotationVecClient();
    }

    @Override
    public BlockPos getBlockPos() {
        return getEntity().getBlockPos();
    }

    @Override
    public Vec3d getCastPos() {
        return getEntity().getEyePos();
    }

    @Override
    public Vec3d getRealPos() {
        return getEntity().getPos();
    }

    @Override
    public World getWorld() {
        return getEntity().getWorld();
    }

    @Override
    public SpellTargetType getType() {
        return new SpellTargetType(SpellTargetType.ENTITY);
    }

    @Override
    public boolean notExist() {
        return getEntity() == null;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof EntityTarget that)) return false;
        return Objects.equals(entityUUID, that.entityUUID);
    }

    @Override
    public int hashCode() {
        return Objects.hash(entityUUID);
    }

    @Override
    public NbtCompound makeStateCompound() {
        NbtCompound compound = super.makeStateCompound();
        compound.putUuid("uuid", entityUUID);
        return compound;
    }

    @Override
    public void loadStateFrom(NbtCompound compound) {
        entityUUID = compound.getUuid("uuid");
        super.loadStateFrom(compound);
    }
}
