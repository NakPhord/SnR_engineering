package np_mods.snr_engineering.spell.component.action;

import net.minecraft.util.math.Vec3d;
import np_mods.snr_engineering.spell.CastData;
import np_mods.snr_engineering.spell.Spell;
import np_mods.snr_engineering.spell.component.RuneRepresentable;
import np_mods.snr_engineering.spell.component.element.Element;
import np_mods.snr_engineering.spell.component.mana.ManaConsumable;
import np_mods.snr_engineering.spell.component.owner.SpellOwner;
import np_mods.snr_engineering.spell.component.target.SpellTarget;

import java.util.Set;

public abstract class SpellAction extends RuneRepresentable implements Cloneable, ManaConsumable {

    private Spell successSpell = null;

    public void setSuccessSpell(Spell successSpell) {
        this.successSpell = successSpell;
    }

    public void execute(CastData castData, Element element, Vec3d direction, Set<SpellTarget> targets) {
        Set<SpellTarget> successTargets = getSuccessTargets(castData.getOwner(), targets);
        applyEffect(castData.getOwner(), element, direction, successTargets);
        if (successSpell != null)
            successSpell.preCast(castData, successTargets);
    }

    protected abstract void applyEffect(SpellOwner owner, Element element, Vec3d direction, Set<SpellTarget> targets);
    protected abstract Set<SpellTarget> getSuccessTargets(SpellOwner owner, Set<SpellTarget> targets);

    @Override
    public SpellAction clone() {
        return (SpellAction) super.clone();
    }

    public double getStaticManaCost(CastData castData) {
        return getManaCost(castData) + successSpell.getManaCost(castData);
    }
}
