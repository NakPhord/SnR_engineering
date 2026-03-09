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

public class SquareArea extends SpellArea {

    private final ParameterIdentifier<NumberParameter> range = new ParameterIdentifier<>("Range");
    private final ParameterIdentifier<BooleanParameter> affectOnOrigin = new ParameterIdentifier<>("Affect on origin");

    public SquareArea() {
        super(10);
        addParameter(range, new NumberParameter(Text.translatable("rune.parameter.range"), 11, 1, 100, 1));
        addParameter(affectOnOrigin, new BooleanParameter(Text.translatable("rune.parameter.affect_on_origin"), false));
    }

    @Override
    public int getDuration() {
        return INSTANT;
    }

    @Override
    protected Set<SpellTarget> getRawTargets(SpellTarget origin, int tick) {
        Vec3d rand_vec = new Vec3d(1, 0, 0);
        if (direction.y == 0 && direction.z == 0)
            rand_vec = new Vec3d(0, 0, 1);
        Vec3d guideVec1 = Utils.vectorProduct(direction, rand_vec).normalize().multiply(0.5);
        Vec3d guideVec2 = Utils.vectorProduct(direction, guideVec1).normalize().multiply(0.5);

        Set<SpellTarget> targetList = new HashSet<>();
        double range = getParameterValue(this.range) - 1;

        for (double i = -range; i < range; i++) {
            for (double j = -range; j < range; j++) {
                Vec3d segmentCenter = start.add(guideVec1.multiply(i)).add(guideVec2.multiply(j));
                targetList.addAll(Utils.getTargetsInBox(targetType, Box.of(segmentCenter, 0.1, 0.1, 0.1), world));
            }
        }

        if (!getParameterValue(affectOnOrigin))
            targetList.remove(origin);

        return targetList;
    }
}
