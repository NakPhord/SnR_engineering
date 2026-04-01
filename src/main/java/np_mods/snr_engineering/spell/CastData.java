package np_mods.snr_engineering.spell;

import np_mods.snr_engineering.spell.component.owner.SpellOwner;

public class CastData {
    private final SpellOwner owner;

    public CastData(SpellOwner owner) {
        this.owner = owner;
    }

    public SpellOwner getOwner() {
        return owner;
    }
}
