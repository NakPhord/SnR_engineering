package np_mods.snr_engineering.spell.component.action;

import np_mods.snr_engineering.spell.Spell;
import np_mods.snr_engineering.spell.component.RuneRepresentable;
import np_mods.snr_engineering.spell.component.mana.ManaConsumable;
import np_mods.snr_engineering.spell.component.owner.SpellOwner;
import np_mods.snr_engineering.spell.component.target.SpellTarget;

import java.util.Set;

public abstract class SpellAction extends RuneRepresentable implements Cloneable, ManaConsumable {

    private Spell successSpell = null;

    public void setSuccessSpell(Spell successSpell) {
        this.successSpell = successSpell;
    }

    public void execute(SpellOwner owner, Set<SpellTarget> targets) {
        Set<SpellTarget> successTargets = getSuccessTargets(owner, targets);
        applyEffect(owner, successTargets);
        if (successSpell != null)
            successSpell.massiveCast(owner, successTargets);
    }

    protected abstract void applyEffect(SpellOwner owner, Set<SpellTarget> targets);
    protected abstract Set<SpellTarget> getSuccessTargets(SpellOwner owner, Set<SpellTarget> targets);

    @Override
    public SpellAction clone() {
        return (SpellAction) super.clone();
    }

    public double getStaticManaCost() {
        return getManaCost() + successSpell.getManaCost();
    }
}
