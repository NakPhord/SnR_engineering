package np_mods.snr_engineering.spell.component.owner.cases;

import np_mods.snr_engineering.spell.component.owner.SpellOwner;
import np_mods.snr_engineering.spell.component.target.cases.PlayerTarget;
import np_mods.snr_engineering.spell.component.target.SpellTarget;
import np_mods.snr_engineering.data.EntityDataSaver;
import np_mods.snr_engineering.data.ManaData;

public class PlayerOwner implements SpellOwner {

    private final PlayerTarget player;

    public PlayerOwner(PlayerTarget player) {
        this.player = player;
    }

    @Override
    public boolean changeMana(double amount) {
        return ManaData.changeMana(((EntityDataSaver) player.getEntity()), amount) == 0;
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
}
