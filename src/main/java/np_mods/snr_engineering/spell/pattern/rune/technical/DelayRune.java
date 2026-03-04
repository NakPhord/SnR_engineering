package np_mods.snr_engineering.spell.pattern.rune.technical;

import np_mods.snr_engineering.spell.SpellState;
import np_mods.snr_engineering.spell.component.misc.Delay;
import np_mods.snr_engineering.spell.pattern.SpellPattern;
import np_mods.snr_engineering.spell.pattern.rune.Rune;
import org.joml.Vector2i;

public class DelayRune extends Rune {

    public DelayRune() {
        super(new Delay());
    }

    @Override
    public void proceedRune(SpellPattern pattern, SpellState state, Vector2i currentCell, Vector2i direction) {
        state.addDelay(((Delay) component).getDelay());
        pattern.proceedTile(state, currentCell, direction);
    }
}
