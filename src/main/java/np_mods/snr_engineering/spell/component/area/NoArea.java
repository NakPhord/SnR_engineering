package np_mods.snr_engineering.spell.component.area;

import np_mods.snr_engineering.spell.processing.CastData;
import np_mods.snr_engineering.spell.component.target.SpellTarget;

import java.util.HashSet;
import java.util.Set;

public class NoArea extends SpellArea{

    public NoArea() {
    }

    @Override
    public int getDuration() {
        return INSTANT;
    }

    @Override
    public Set<SpellTarget> getRawTargets(SpellTarget origin, int tick, AreaContext context) {
        Set<SpellTarget> targetList = new HashSet<>();
        targetList.add(origin.clone());
        return targetList;
    }

    @Override
    protected double getSelfManaCost(CastData data) {
        return 0;
    }
}
