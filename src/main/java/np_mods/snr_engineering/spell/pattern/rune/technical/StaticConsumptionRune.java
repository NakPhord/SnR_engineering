package np_mods.snr_engineering.spell.pattern.rune.technical;

import np_mods.snr_engineering.spell.CompiledSpell;
import np_mods.snr_engineering.spell.component.RuneRepresentable;
import np_mods.snr_engineering.spell.pattern.SpellPattern;
import np_mods.snr_engineering.spell.pattern.rune.Rune;
import org.joml.Vector2i;

public class StaticConsumptionRune extends Rune<RuneRepresentable> {

    public StaticConsumptionRune() {
        super(EMPTY_COMPONENT);
    }

    @Override
    public void proceedRune(SpellPattern pattern, CompiledSpell state, Vector2i currentCell, Vector2i direction) {
        state.changeToStatic();
        pattern.proceedTile(state, currentCell, direction);
    }
}
