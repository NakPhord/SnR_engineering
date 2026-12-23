package np_mods.snr_engineering.spell.component.area;

import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import np_mods.snr_engineering.spell.component.direction.DirectionModifier;
import np_mods.snr_engineering.spell.component.target.SpellTarget;

public class AreaContext {
    private final Vec3d direction;
    private final Vec3d start;
    private final World world;
    private int targetsAmount = 0;

    public AreaContext(SpellArea area, SpellTarget source) {
        world = source.getWorld();
        start = source.getCastPos();

        Vec3d direction = source.getDirection();
        for (DirectionModifier modifier : area.getDirectionModifiers())
            direction = modifier.apply(direction, source, area.targetType);
        this.direction = direction;
    }

    public AreaContext(Vec3d direction, Vec3d start, World world) {
        this.direction = direction;
        this.start = start;
        this.world = world;
    }

    public Vec3d getDirection() {
        return direction;
    }

    public Vec3d getStart() {
        return start;
    }

    public World getWorld() {
        return world;
    }

    public int getTargetsAmount() {
        return targetsAmount;
    }

    public void setTargetsAmount(int targetsAmount) {
        this.targetsAmount = targetsAmount;
    }
}
