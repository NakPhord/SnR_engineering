package np_mods.snr_engineering.spell.component.owner.cases;

import np_mods.snr_engineering.data.ManaData;
import np_mods.snr_engineering.registry.ModAttributes;
import np_mods.snr_engineering.spell.component.element.Element;
import np_mods.snr_engineering.spell.component.owner.SpellOwner;
import np_mods.snr_engineering.spell.component.target.cases.PlayerTarget;
import np_mods.snr_engineering.spell.component.target.SpellTarget;

public class PlayerOwner implements SpellOwner {

    private final PlayerTarget player;

    public PlayerOwner(PlayerTarget player) {
        this.player = player;
    }

    @Override
    public boolean changeMana(double amount) {
        return new ManaData(player.getEntity()).trySpendRegularMana(amount);
    }

    @Override
    public boolean changeElementalMana(Element element, double amount) {
        return new ManaData(player.getEntity()).trySpendElementalMana(element, amount);
    }

    @Override
    public int getMaxPassiveSpells() {
        return (int) ModAttributes.getOrDefault(player.getEntity(), ModAttributes.GENERIC_MAX_PASSIVE_SPELLS, 0);
    }

    @Override
    public SpellTarget getTarget() {
        return player;
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof PlayerOwner))
            return false;
        return player.equals(((PlayerOwner) obj).player);
    }

    @Override
    public int hashCode() {
        return player.hashCode();
    }
}
