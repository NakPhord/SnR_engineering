package np_mods.snr_engineering.spell.component.area.cases;

import net.minecraft.text.Text;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import np_mods.snr_engineering.spell.CastData;
import np_mods.snr_engineering.spell.component.area.SpellArea;
import np_mods.snr_engineering.spell.component.parameter.cases.BooleanParameter;
import np_mods.snr_engineering.spell.component.parameter.cases.NumberParameter;
import np_mods.snr_engineering.spell.component.target.SpellTarget;
import np_mods.snr_engineering.util.Utils;

import java.util.HashSet;
import java.util.Set;

public class ProjectileArea extends SpellArea {

    private final NumberParameter
            speed = new NumberParameter(Text.translatable("rune.parameter.speed"), 0.5, 0, 5, 0.1),
            width = new NumberParameter(Text.translatable("rune.parameter.width"), 2, 1, 11, 1),
            duration = new NumberParameter(Text.translatable("rune.parameter.duration"), 50, 0, 1000, 1);
    private final BooleanParameter affectOnOrigin = new BooleanParameter(Text.translatable("rune.parameter.affect_on_origin"), false);

    @Override
    public int getDuration() {
        return duration.getValue().intValue();
    }

    @Override
    protected Set<SpellTarget> getRawTargets(SpellTarget origin, int tick) {
        Vec3d offset = direction.normalize().multiply(speed.getValue()).multiply(tick);

        double width = this.width.getValue() - 1;
        Set<SpellTarget> targetList = new HashSet<>(Utils.getTargetsInBox(targetType, Box.of(start.add(offset), width, width, width), world));

        if (!affectOnOrigin.getValue())
            targetList.remove(origin);

        return targetList;
    }

    @Override
    public double getManaCost(CastData castData) {
        return 10;
    }
}
