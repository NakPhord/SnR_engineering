package np_mods.snr_engineering.server.spell.area;

import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import np_mods.snr_engineering.server.spell.target.*;

import java.util.HashSet;
import java.util.Set;

public class RayArea extends SpellArea{

    double length;
    double width;

    private boolean affectOnOrigin;

    public RayArea () {
        this.length = 20;
        this.width = 0.5;
        this.affectOnOrigin = false;
    }

    @Override
    public int getDuration() {
        return INSTANT;
    }

    @Override
    public Set<SpellTarget> getTargets(SpellTarget origin, Vec3d direction, SpellTargetType type) {
        Set<SpellTarget> targetList = new HashSet<>();

        double size = width;
        int segments_amount = (int) Math.ceil(length);
        Vec3d point = origin.getPos();

        for (int i = 0; i < segments_amount; i++) {
            point = point.add(direction.normalize());
            targetList.addAll(getTargetsInBox(type, Box.of(point, size, size, size), origin.getWorld()));
        }

        if (!affectOnOrigin)
            targetList.remove(origin);

        return targetList;
    }
}
