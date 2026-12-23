package np_mods.snr_engineering.spell.component.priority.cases;

import net.minecraft.util.math.Vec3d;
import np_mods.snr_engineering.spell.processing.CastData;
import np_mods.snr_engineering.spell.component.priority.TargetPriority;
import np_mods.snr_engineering.spell.component.target.SpellTarget;

public class FarthestPriority extends TargetPriority {

    @Override
    public int compare(SpellTarget o1, SpellTarget o2, Vec3d sourcePosition) {
        return Double.compare(
                sourcePosition.subtract(o2.getCastPos()).length(),
                sourcePosition.subtract(o1.getCastPos()).length()
        );
    }

    @Override
    public double getManaCost(CastData data) {
        return 0;
    }
}
