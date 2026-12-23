package np_mods.snr_engineering.spell.component.area.cases;

import np_mods.snr_engineering.spell.processing.CastData;
import np_mods.snr_engineering.spell.component.area.AreaContext;
import np_mods.snr_engineering.spell.component.area.SpellArea;
import np_mods.snr_engineering.spell.component.target.SpellTarget;

import java.util.HashSet;
import java.util.Set;

public class SelfArea extends SpellArea {

    @Override
    public int getDuration() {
        return INSTANT;
    }

    @Override
    protected Set<SpellTarget> getRawTargets(SpellTarget origin, int tick, AreaContext context) {
        Set<SpellTarget> targetList = new HashSet<>();
        if (targetType.is(origin.getType().getValue()))
            targetList.add(origin.clone());
        return targetList;
    }

    @Override
    protected double getSelfManaCost(CastData data) {
        return 0;
    }
}
