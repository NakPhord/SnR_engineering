package np_mods.snr_engineering.spell.component.mana;

import net.minecraft.entity.player.PlayerEntity;
import np_mods.snr_engineering.exception.OutOfManaException;
import np_mods.snr_engineering.registry.CardinalComponents;
import np_mods.snr_engineering.spell.processing.CastData;
import np_mods.snr_engineering.spell.component.element.Element;
import np_mods.snr_engineering.spell.component.element.cases.NoElement;
import np_mods.snr_engineering.spell.component.owner.cases.PlayerOwner;
import np_mods.snr_engineering.spell.component.target.cases.PlayerTarget;

public interface ManaConsumable {

    int MANA_REGENERATION_DELAY = 5;

    double getManaCost(CastData data);

    default void spentMana(Element element, CastData data) {
        double manaCost = getManaCost(data);
        if (element instanceof NoElement) {

            if (!data.getOwner().changeMana(manaCost)) {
                throw new OutOfManaException("Mana is ended");
            }
            if (data.getOwner() instanceof PlayerOwner playerOwner) {
                PlayerEntity entity = (PlayerEntity) ((PlayerTarget) playerOwner.getTarget()).getEntity();
                CardinalComponents.MANA_REGENERATION_DELAY.get(entity).setValue(MANA_REGENERATION_DELAY);
            }
            return;
        }

        if (!data.getOwner().changeElementalMana(element, manaCost)) {
            throw new OutOfManaException("Mana is ended");
        }
    }
}
