package np_mods.snr_engineering.spell.component.area.cases;

import net.minecraft.text.Text;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import np_mods.snr_engineering.spell.processing.CastData;
import np_mods.snr_engineering.spell.component.area.AreaContext;
import np_mods.snr_engineering.spell.component.area.SpellArea;
import np_mods.snr_engineering.spell.component.parameter.cases.BooleanParameter;
import np_mods.snr_engineering.spell.component.parameter.cases.NumberParameter;
import np_mods.snr_engineering.spell.component.target.*;
import np_mods.snr_engineering.util.Utils;

import java.util.HashSet;
import java.util.Set;

public class RayArea extends SpellArea {

    private final NumberParameter
            range = new NumberParameter(Text.translatable("rune.parameter.range"), 10, 1, 50, 1),
            width = new NumberParameter(Text.translatable("rune.parameter.width"), 0.5, 0.1, 5, 0.1);
    private final BooleanParameter affectOnOrigin = new BooleanParameter(Text.translatable("rune.parameter.affect_on_origin"), false);

    @Override
    public int getDuration() {
        return INSTANT;
    }

    @Override
    protected Set<SpellTarget> getRawTargets(SpellTarget origin, int tick, AreaContext context) {
        Vec3d start = Utils.copyVec3d(context.getStart());
        Set<SpellTarget> targetList = new HashSet<>();

        double width = this.width.getValue();
        int segmentsAmount = (int) Math.ceil(range.getValue() / width);

        for (int i = 0; i < segmentsAmount; i++) {
            start = start.add(context.getDirection().normalize().multiply(width));
            targetList.addAll(Utils.getTargetsInBox(targetType, Box.of(start, width, width, width), context.getWorld()));
        }

        if (!affectOnOrigin.getValue())
            targetList.remove(origin);

        return targetList;
    }

    @Override
    protected double getSelfManaCost(CastData data) {
        double effectiveWidth = Math.max(width.getValue(), 1);
        return 0.1 * Math.pow(effectiveWidth, 2) * range.getValue() + Math.pow(effectiveWidth, 3);
    }
}
