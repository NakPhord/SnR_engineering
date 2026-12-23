package np_mods.snr_engineering.spell.component.owner;

import np_mods.snr_engineering.spell.component.element.Element;
import np_mods.snr_engineering.spell.component.owner.cases.PlayerOwner;
import np_mods.snr_engineering.spell.component.target.SpellTarget;

public abstract class SpellOwner<T extends SpellTarget> {

    protected T target;

    public abstract boolean changeMana(double amount);
    public abstract boolean changeElementalMana(Element element, double amount);

    public abstract int getMaxPassiveSpells();

    public SpellTarget getTarget() {
        return target;
    }
    public void setTarget(T spellTarget) {
        target = spellTarget;
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof PlayerOwner))
            return false;
        return target.equals(((PlayerOwner) obj).target);
    }

    @Override
    public int hashCode() {
        return target.hashCode();
    }
}
