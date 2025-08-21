package np_mods.snr_engineering.server.spell.area;

import net.minecraft.util.math.Vec3d;
import np_mods.snr_engineering.server.spell.target.SpellTarget;
import np_mods.snr_engineering.server.spell.target.SpellTargetType;

import java.util.HashSet;
import java.util.Set;

public class SelfArea extends SpellArea{

    @Override
    public int getDuration() {
        return INSTANT;
    }

    @Override
    public Set<SpellTarget> getTargets(SpellTarget origin, Vec3d direction, SpellTargetType type) {
        Set<SpellTarget> targetList = new HashSet<>();
        targetList.add(origin);
        return targetList;
    }
}
