package np_mods.snr_engineering.spell.component.direction.cases;

import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;
import np_mods.snr_engineering.spell.processing.CastData;
import np_mods.snr_engineering.spell.component.direction.DirectionModifier;
import np_mods.snr_engineering.spell.component.parameter.cases.NumberParameter;
import np_mods.snr_engineering.spell.component.target.SpellTarget;
import np_mods.snr_engineering.spell.component.target.SpellTargetType;

public class MoveDownDirection extends DirectionModifier {

    private final NumberParameter degree = new NumberParameter(Text.translatable("rune.parameter.degree"), 45, 1, 180, 1);
    @Override
    public Vec3d apply(Vec3d direction, SpellTarget sourceTarget, SpellTargetType type) {
        double x = direction.x;
        double y = direction.y;
        double z = direction.z;
        double xz_plane = Math.sqrt(1 - y * y);
        double max_angle = (Math.PI / 2) - Math.atan2(y, xz_plane);

        double angle = degree.getValue() / 180 * Math.PI;
        if (angle > max_angle) return new Vec3d(0, -1, 0);

        double sin = Math.sin(angle);
        double cos = Math.cos(angle);

        double new_xz_plane = xz_plane * cos + y * sin;
        double new_y = xz_plane * -sin + y * cos;

        double xz_coeff = (xz_plane == 0) ? 0 : (new_xz_plane / xz_plane);
        return new Vec3d(x * xz_coeff, new_y, z * xz_coeff).normalize();
    }

    @Override
    public double getManaCost(CastData data) {
        return 0;
    }
}
