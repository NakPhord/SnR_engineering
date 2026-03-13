package np_mods.snr_engineering.spell.component.mana;

import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.spell.component.owner.SpellOwner;

public interface ManaConsumable {

    double getManaCost();

    default void spentMana(SpellOwner owner) {
        if(owner.changeMana(-getManaCost())) {
            SnREngineering.TASK_HANDLER.deleteOwnerTasks(owner);
            throw new RuntimeException("Mana is ended");
        }
    }
}
