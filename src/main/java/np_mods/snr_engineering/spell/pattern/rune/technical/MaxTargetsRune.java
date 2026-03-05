package np_mods.snr_engineering.spell.pattern.rune.technical;

import np_mods.snr_engineering.spell.CompiledSpell;
import np_mods.snr_engineering.spell.component.misc.MaxTargetsAmount;
import np_mods.snr_engineering.spell.pattern.SpellPattern;
import np_mods.snr_engineering.spell.pattern.rune.Rune;
import org.joml.Vector2i;

public class MaxTargetsRune extends Rune {

    public MaxTargetsRune() {
        super(new MaxTargetsAmount());
    }

    @Override
    public void proceedRune(SpellPattern pattern, CompiledSpell state, Vector2i currentCell, Vector2i prevDirection) {
        MaxTargetsAmount c = ((MaxTargetsAmount) component);
        if (c.isPerTick())
            state.maxTargetsPerTick = c.getMaxTargetsAmount();
        else
            state.maxTargets = c.getMaxTargetsAmount();
        pattern.proceedTile(state, currentCell, prevDirection);
    }
}
