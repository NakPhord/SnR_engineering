package np_mods.snr_engineering.spell.component.mana;

import np_mods.snr_engineering.spell.component.element.Element;
import np_mods.snr_engineering.spell.component.element.cases.NoElement;
import np_mods.snr_engineering.spell.component.owner.SpellOwner;

public interface ManaConsumable {

    double getManaCost();

    default void spentMana(Element element, SpellOwner owner) {
        if (element instanceof NoElement) {
            if (!owner.changeMana(getManaCost())) {
                throw new RuntimeException("Mana is ended");
            }
            return;
        }

        if (!owner.changeElementalMana(element, getManaCost())) {
            throw new RuntimeException("Mana is ended");
        }
    }
}
