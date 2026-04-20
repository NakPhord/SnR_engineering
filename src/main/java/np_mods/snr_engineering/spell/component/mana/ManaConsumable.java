package np_mods.snr_engineering.spell.component.mana;

import np_mods.snr_engineering.exception.OutOfManaException;
import np_mods.snr_engineering.spell.CastData;
import np_mods.snr_engineering.spell.component.element.Element;
import np_mods.snr_engineering.spell.component.element.cases.NoElement;

public interface ManaConsumable {

    double getManaCost(CastData data);

    default void spentMana(Element element, CastData data) {
        double manaCost = getManaCost(data);
        if (element instanceof NoElement) {
            if (!data.getOwner().changeMana(manaCost)) {
                throw new OutOfManaException("Mana is ended");
            }
            return;
        }

        if (!data.getOwner().changeElementalMana(element, manaCost)) {
            throw new OutOfManaException("Mana is ended");
        }
    }
}
