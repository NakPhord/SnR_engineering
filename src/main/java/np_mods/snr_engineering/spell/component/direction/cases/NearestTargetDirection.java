package np_mods.snr_engineering.spell.component.direction.cases;

import net.minecraft.text.Text;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import np_mods.snr_engineering.spell.component.direction.DirectionModifier;
import np_mods.snr_engineering.spell.component.parameter.ParameterIdentifier;
import np_mods.snr_engineering.spell.component.parameter.cases.NumberParameter;
import np_mods.snr_engineering.spell.component.target.SpellTarget;
import np_mods.snr_engineering.util.Utils;

import java.util.List;

public class NearestTargetDirection extends DirectionModifier {

    private final ParameterIdentifier<NumberParameter> range = new ParameterIdentifier<>("Range");

    public NearestTargetDirection() {
        addParameter(range, new NumberParameter(Text.translatable("rune.parameter.range"), 10, 1, 50, 1));
    }

    @Override
    public Vec3d apply(Vec3d direction, SpellTarget sourceTarget) {
        double range = getParameterValue(this.range);

        Vec3d pos = sourceTarget.getPos();
        Vec3d shift = new Vec3d(range, range, range);

        Vec3d min = Utils.copyVec3d(pos).subtract(shift);
        Vec3d max = Utils.copyVec3d(pos).add(shift);

        List<SpellTarget> targets = Utils.getClosestTargets(sourceTarget, new Box(min, max), type);
        if (targets.isEmpty())
            return new Vec3d(0, 0, 0);

        return targets.get(0).getPos().subtract(sourceTarget.getPos());
    }
}
