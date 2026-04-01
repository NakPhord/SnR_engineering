package np_mods.snr_engineering.spell.component.area.cases;

import net.minecraft.text.Text;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import np_mods.snr_engineering.spell.CastData;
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
    protected Set<SpellTarget> getRawTargets(SpellTarget origin, int tick) {
        Vec3d start = Utils.copyVec3d(super.start);
        Set<SpellTarget> targetList = new HashSet<>();

        double width = this.width.getValue();
        int segments_amount = (int) Math.ceil(range.getValue() / width);

        for (int i = 0; i < segments_amount; i++) {
            start = start.add(direction.normalize().multiply(width));
            targetList.addAll(Utils.getTargetsInBox(targetType, Box.of(start, width, width, width), world));
        }

        if (!affectOnOrigin.getValue())
            targetList.remove(origin);

        return targetList;
    }

    @Override
    public double getManaCost(CastData castData) {
        return 5;
    }
}
