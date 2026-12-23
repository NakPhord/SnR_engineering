package np_mods.snr_engineering.spell.component.direction.cases;

import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;
import np_mods.snr_engineering.spell.processing.CastData;
import np_mods.snr_engineering.spell.component.direction.DirectionModifier;
import np_mods.snr_engineering.spell.component.parameter.cases.BooleanParameter;
import np_mods.snr_engineering.spell.component.target.SpellTarget;
import np_mods.snr_engineering.spell.component.target.SpellTargetType;

public class ToAxisDirection extends DirectionModifier {

    private final BooleanParameter ignoreY = new BooleanParameter(Text.translatable("rune.parameter.ignore_y"), false);

    @Override
    public Vec3d apply(Vec3d direction, SpellTarget sourceTarget, SpellTargetType type) {
        double x = Math.abs(direction.x);
        double y = Math.abs(direction.y);
        double z = Math.abs(direction.z);
        if (ignoreY.getValue()) {
            if (x > z)
                return new Vec3d(direction.x, 0, 0).normalize();
            return new Vec3d(0, 0, direction.z).normalize();
        }
        if (x > y && x > z)
            return new Vec3d(direction.x, 0, 0).normalize();
        if (z > y)
            return new Vec3d(0, 0, direction.z).normalize();
        return new Vec3d(0, direction.y, 0).normalize();

    }

    @Override
    public double getManaCost(CastData data) {
        return 1;
    }
}
