package np_mods.snr_engineering.server.spell.area;

import net.minecraft.util.math.Vec3d;
import np_mods.snr_engineering.server.spell.target.SpellTarget;
import np_mods.snr_engineering.server.spell.target.SpellTargetType;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ProjectileArea extends SpellArea{

    int duration;

    @Override
    public int getDuration() {
        return duration;
    }

    @Override
    public Set<SpellTarget> getTargets(SpellTarget origin, Vec3d direction, SpellTargetType type) {
        return new HashSet<>();
    }
}
