package np_mods.snr_engineering.spell.component.direction.cases;

import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;
import np_mods.snr_engineering.spell.component.direction.DirectionModifier;
import np_mods.snr_engineering.spell.component.parameter.ParameterIdentifier;
import np_mods.snr_engineering.spell.component.parameter.cases.NumberParameter;
import np_mods.snr_engineering.spell.component.target.SpellTarget;

public class RotateLeftDirection extends DirectionModifier {

    private final ParameterIdentifier<NumberParameter> degree = new ParameterIdentifier<>("Degree");

    public RotateLeftDirection() {
        addParameter(degree, new NumberParameter(Text.translatable("rune.parameter.degree"), 45, 1, 180, 1));
    }

    @Override
    public Vec3d apply(Vec3d direction, SpellTarget sourceTarget) {
        double angle = getParameterValue(degree) / 180 * Math.PI;
        double sin = Math.sin(angle);
        double cos = Math.cos(angle);
        double x = direction.x;
        double y = direction.y;
        double z = direction.z;
        return new Vec3d(cos * x + sin * z, y, - sin * x + cos * z);
    }
}
