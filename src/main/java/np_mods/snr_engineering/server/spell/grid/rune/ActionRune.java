package np_mods.snr_engineering.server.spell.grid.rune;

import np_mods.snr_engineering.server.spell.action.SpellAction;

public class ActionRune implements Rune{

    private SpellAction action;

    public ActionRune (SpellAction action) {
        this.action = action;
    }

    public SpellAction getAction() {
        return action;
    }

    @Override
    public RuneType getType() {
        return RuneType.ACTION;
    }
}
