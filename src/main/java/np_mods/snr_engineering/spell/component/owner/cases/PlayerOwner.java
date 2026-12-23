package np_mods.snr_engineering.spell.component.owner.cases;

import np_mods.snr_engineering.data.ManaData;
import np_mods.snr_engineering.registry.ModAttributes;
import np_mods.snr_engineering.spell.component.element.Element;
import np_mods.snr_engineering.spell.component.owner.SpellOwner;
import np_mods.snr_engineering.spell.component.target.cases.PlayerTarget;

public class PlayerOwner extends SpellOwner<PlayerTarget> {

    public PlayerOwner(PlayerTarget player) {
        this.target = player;
    }

    @Override
    public boolean changeMana(double amount) {
        return new ManaData(target.getEntity()).trySpendRegularMana(amount);
    }

    @Override
    public boolean changeElementalMana(Element element, double amount) {
        return new ManaData(target.getEntity()).trySpendElementalMana(element, amount);
    }

    @Override
    public int getMaxPassiveSpells() {
        return (int) ModAttributes.getOrDefault(target.getEntity(), ModAttributes.GENERIC_MAX_PASSIVE_SPELLS, 0);
    }
}
