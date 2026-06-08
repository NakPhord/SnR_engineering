package np_mods.snr_engineering.spell.component.direction;

import net.minecraft.util.math.Vec3d;
import np_mods.snr_engineering.spell.component.RuneRepresentable;
import np_mods.snr_engineering.spell.component.mana.ManaConsumable;
import np_mods.snr_engineering.spell.component.target.SpellTarget;
import np_mods.snr_engineering.spell.component.target.SpellTargetType;

public abstract class DirectionModifier extends RuneRepresentable implements Cloneable, ManaConsumable {
    protected SpellTargetType type = new SpellTargetType();

    public void setType(SpellTargetType type) {
        this.type = type;
    }

    public abstract Vec3d apply(Vec3d direction, SpellTarget sourceTarget);

    @Override
    public DirectionModifier clone() {
        DirectionModifier clone = (DirectionModifier) super.clone();
        clone.type = type.clone();
        return clone;
    }
}
