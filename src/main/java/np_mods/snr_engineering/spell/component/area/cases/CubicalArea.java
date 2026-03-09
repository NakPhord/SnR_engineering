package np_mods.snr_engineering.spell.component.area.cases;

import net.minecraft.text.Text;
import net.minecraft.util.math.Box;
import np_mods.snr_engineering.spell.component.area.SpellArea;
import np_mods.snr_engineering.spell.component.parameter.ParameterIdentifier;
import np_mods.snr_engineering.spell.component.parameter.cases.BooleanParameter;
import np_mods.snr_engineering.spell.component.parameter.cases.NumberParameter;
import np_mods.snr_engineering.spell.component.target.*;
import np_mods.snr_engineering.util.Utils;

import java.util.Set;

public class CubicalArea extends SpellArea {

    private final ParameterIdentifier<NumberParameter> range = new ParameterIdentifier<>("Range");
    private final ParameterIdentifier<BooleanParameter> affectOnOrigin = new ParameterIdentifier<>("Affect on origin");

    public CubicalArea () {
        super(10);
        addParameter(range, new NumberParameter(Text.translatable("rune.parameter.range"), 11, 1, 100, 1));
        addParameter(affectOnOrigin, new BooleanParameter(Text.translatable("rune.parameter.affect_on_origin"), false));
    }

    @Override
    public int getDuration() {
        return INSTANT;
    }

    protected Set<SpellTarget> getRawTargets(SpellTarget origin, int tick) {
        double range = getParameterValue(this.range) - 1;
        Set<SpellTarget> targetList = Utils.getTargetsInBox(targetType, Box.of(start, range, range, range), world);

        if (!getParameterValue(affectOnOrigin))
            targetList.remove(origin);

        return targetList;
    }
}
