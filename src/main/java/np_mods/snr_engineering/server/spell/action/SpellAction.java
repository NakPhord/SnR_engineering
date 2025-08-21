package np_mods.snr_engineering.server.spell.action;

import net.minecraft.util.math.Vec3d;
import np_mods.snr_engineering.server.spell.target.SpellTarget;

public interface SpellAction {

    void applyEffect(SpellTarget target, Vec3d direction);
}
