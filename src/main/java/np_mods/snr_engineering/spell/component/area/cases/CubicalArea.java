package np_mods.snr_engineering.spell.component.area.cases;

import net.minecraft.text.Text;
import net.minecraft.util.math.Box;
import np_mods.snr_engineering.spell.processing.CastData;
import np_mods.snr_engineering.spell.component.area.AreaContext;
import np_mods.snr_engineering.spell.component.area.SpellArea;
import np_mods.snr_engineering.spell.component.parameter.cases.BooleanParameter;
import np_mods.snr_engineering.spell.component.parameter.cases.NumberParameter;
import np_mods.snr_engineering.spell.component.target.*;
import np_mods.snr_engineering.util.Utils;

import java.util.Set;

public class CubicalArea extends SpellArea {

    private final NumberParameter range = new NumberParameter(Text.translatable("rune.parameter.range"), 3, 1, 21, 1);
    private final BooleanParameter affectOnOrigin = new BooleanParameter(Text.translatable("rune.parameter.affect_on_origin"), true);

    @Override
    public int getDuration() {
        return INSTANT;
    }

    protected Set<SpellTarget> getRawTargets(SpellTarget origin, int tick, AreaContext context) {
        double range = this.range.getValue() - 1;
        Set<SpellTarget> targetList = Utils.getTargetsInBox(targetType, Box.of(context.getStart(), range, range, range), context.getWorld());

        if (!affectOnOrigin.getValue())
            targetList.remove(origin);

        return targetList;
    }

    @Override
    protected double getSelfManaCost(CastData data) {
        return Math.pow(range.getValue(), 3) * 0.1;
    }
}
