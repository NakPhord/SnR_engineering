package np_mods.snr_engineering.spell.component.priority;

import net.minecraft.util.math.Vec3d;
import np_mods.snr_engineering.spell.component.RuneRepresentable;
import np_mods.snr_engineering.spell.component.mana.ManaConsumable;
import np_mods.snr_engineering.spell.component.target.SpellTarget;

public abstract class TargetPriority extends RuneRepresentable implements Cloneable, ManaConsumable {

    public abstract int compare(SpellTarget o1, SpellTarget o2, Vec3d sourcePosition);

    @Override
    public TargetPriority clone() {
        return (TargetPriority) super.clone();
    }
}
