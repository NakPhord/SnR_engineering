package np_mods.snr_engineering.spell.component.mana;

import np_mods.snr_engineering.spell.component.owner.SpellOwner;

public interface ManaConsumable {

    double getManaCost();

    default boolean spentMana(SpellOwner owner) {
        return owner.changeMana(-getManaCost());
    }
}
