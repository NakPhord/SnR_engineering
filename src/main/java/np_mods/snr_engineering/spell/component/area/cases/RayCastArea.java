package np_mods.snr_engineering.spell.component.area.cases;

import net.minecraft.text.Text;
import np_mods.snr_engineering.spell.CastData;
import np_mods.snr_engineering.spell.component.area.SpellArea;
import np_mods.snr_engineering.spell.component.parameter.cases.NumberParameter;
import np_mods.snr_engineering.spell.component.target.SpellTarget;
import np_mods.snr_engineering.util.Utils;

import java.util.Set;

public class RayCastArea extends SpellArea{

    private final NumberParameter range = new NumberParameter(Text.translatable("rune.parameter.range"), 10, 1, 50, 1);

    @Override
    public int getDuration() {
        return INSTANT;
    }

    @Override
    protected Set<SpellTarget> getRawTargets(SpellTarget origin, int tick) {
        SpellTarget target = Utils.raycastTarget(
                origin,
                targetType,
                start,
                Utils.copyVec3d(direction).multiply(range.getValue())
        );
        if (target != null)
            return Set.of(target);
        return Set.of();
    }

    @Override
    protected double getSelfManaCost(CastData data) {
        return 0.05 * range.getValue();
    }
}
