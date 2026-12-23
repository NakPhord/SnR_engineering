package np_mods.snr_engineering.spell.component.direction.cases;

import net.minecraft.util.math.Vec3d;
import np_mods.snr_engineering.spell.processing.CastData;
import np_mods.snr_engineering.spell.component.direction.DirectionModifier;
import np_mods.snr_engineering.spell.component.target.SpellTarget;
import np_mods.snr_engineering.spell.component.target.SpellTargetType;

public class RandomDirection extends DirectionModifier {

    @Override
    public Vec3d apply(Vec3d direction, SpellTarget sourceTarget, SpellTargetType type) {
        return new Vec3d(Math.random() - 0.5, Math.random() - 0.5, Math.random() - 0.5).normalize();
    }

    @Override
    public double getManaCost(CastData data) {
        return 0;
    }
}
