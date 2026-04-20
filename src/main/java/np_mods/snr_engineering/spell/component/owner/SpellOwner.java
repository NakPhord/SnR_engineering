package np_mods.snr_engineering.spell.component.owner;

import np_mods.snr_engineering.spell.component.element.Element;
import np_mods.snr_engineering.spell.component.target.SpellTarget;

public interface SpellOwner {

    SpellTarget getTarget();

    boolean changeMana(double amount);
    boolean changeElementalMana(Element element, double amount);

    int getMaxPassiveSpells();
}
