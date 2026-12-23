package np_mods.snr_engineering.spell.component.direction;

import net.minecraft.util.math.Vec3d;
import np_mods.snr_engineering.spell.component.RuneRepresentable;
import np_mods.snr_engineering.spell.component.mana.ManaConsumable;
import np_mods.snr_engineering.spell.component.target.SpellTarget;
import np_mods.snr_engineering.spell.component.target.SpellTargetType;

public abstract class DirectionModifier extends RuneRepresentable implements Cloneable, ManaConsumable {

    public abstract Vec3d apply(Vec3d direction, SpellTarget sourceTarget, SpellTargetType type);

    @Override
    public DirectionModifier clone() {
        return (DirectionModifier) super.clone();
    }
}
