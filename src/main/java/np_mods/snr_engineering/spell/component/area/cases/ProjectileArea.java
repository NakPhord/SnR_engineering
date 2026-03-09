package np_mods.snr_engineering.spell.component.area.cases;

import net.minecraft.text.Text;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import np_mods.snr_engineering.spell.component.area.SpellArea;
import np_mods.snr_engineering.spell.component.parameter.ParameterIdentifier;
import np_mods.snr_engineering.spell.component.parameter.cases.BooleanParameter;
import np_mods.snr_engineering.spell.component.parameter.cases.NumberParameter;
import np_mods.snr_engineering.spell.component.target.SpellTarget;
import np_mods.snr_engineering.util.Utils;

import java.util.HashSet;
import java.util.Set;

public class ProjectileArea extends SpellArea {

    private final ParameterIdentifier<NumberParameter>
            speed = new ParameterIdentifier<>("Speed"),
            width = new ParameterIdentifier<>("Width"),
            duration = new ParameterIdentifier<>("Duration");
    private final ParameterIdentifier<BooleanParameter> affectOnOrigin = new ParameterIdentifier<>("Affect on origin");

    public ProjectileArea() {
        super(3);
        addParameter(speed, new NumberParameter(Text.translatable("rune.parameter.speed"), 0.5, 0, 5, 0.1));
        addParameter(width, new NumberParameter(Text.translatable("rune.parameter.width"), 2, 1, 11, 1));
        addParameter(duration, new NumberParameter(Text.translatable("rune.parameter.duration"), 50, 0, 1000, 1));
        addParameter(affectOnOrigin, new BooleanParameter(Text.translatable("rune.parameter.affect_on_origin"), false));
    }

    @Override
    public int getDuration() {
        return getParameterValue(duration).intValue();
    }

    @Override
    protected Set<SpellTarget> getRawTargets(SpellTarget origin, int tick) {
        Vec3d offset = direction.normalize().multiply(getParameterValue(speed)).multiply(tick);

        double width = getParameterValue(this.width) - 1;
        Set<SpellTarget> targetList = new HashSet<>(Utils.getTargetsInBox(targetType, Box.of(start.add(offset), width, width, width), world));

        if (!getParameterValue(affectOnOrigin))
            targetList.remove(origin);

        return targetList;
    }
}
