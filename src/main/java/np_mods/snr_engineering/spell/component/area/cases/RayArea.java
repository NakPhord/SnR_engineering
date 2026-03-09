package np_mods.snr_engineering.spell.component.area.cases;

import net.minecraft.text.Text;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import np_mods.snr_engineering.spell.component.area.SpellArea;
import np_mods.snr_engineering.spell.component.parameter.ParameterIdentifier;
import np_mods.snr_engineering.spell.component.parameter.cases.BooleanParameter;
import np_mods.snr_engineering.spell.component.parameter.cases.NumberParameter;
import np_mods.snr_engineering.spell.component.target.*;
import np_mods.snr_engineering.util.Utils;

import java.util.HashSet;
import java.util.Set;

public class RayArea extends SpellArea {

    private final ParameterIdentifier<NumberParameter>
            range = new ParameterIdentifier<>("Range"),
            width = new ParameterIdentifier<>("Width");
    private final ParameterIdentifier<BooleanParameter> affectOnOrigin = new ParameterIdentifier<>("Affect on origin");

    public RayArea () {
        super(5);
        addParameter(range, new NumberParameter(Text.translatable("rune.parameter.range"), 10, 1, 50, 1));
        addParameter(width, new NumberParameter(Text.translatable("rune.parameter.width"), 0.5, 0.1, 5, 0.1));
        addParameter(affectOnOrigin, new BooleanParameter(Text.translatable("rune.parameter.affect_on_origin"), false));
    }

    @Override
    public int getDuration() {
        return INSTANT;
    }

    @Override
    protected Set<SpellTarget> getRawTargets(SpellTarget origin, int tick) {
        Vec3d start = Utils.copyVec3d(super.start);
        Set<SpellTarget> targetList = new HashSet<>();

        double width = getParameterValue(this.width);
        int segments_amount = (int) Math.ceil(getParameterValue(range) / width);

        for (int i = 0; i < segments_amount; i++) {
            start = start.add(direction.normalize().multiply(width));
            targetList.addAll(Utils.getTargetsInBox(targetType, Box.of(start, width, width, width), world));
        }

        if (!getParameterValue(affectOnOrigin))
            targetList.remove(origin);

        return targetList;
    }
}
