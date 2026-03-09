package np_mods.snr_engineering.spell.pattern.rune.system;

import np_mods.snr_engineering.spell.component.RuneRepresentable;
import np_mods.snr_engineering.spell.pattern.SpellPattern;
import np_mods.snr_engineering.spell.CompiledSpell;
import np_mods.snr_engineering.spell.pattern.rune.Rune;
import org.joml.Vector2i;

public class EmptyRune extends Rune<RuneRepresentable> {

    public EmptyRune() {
        super(EMPTY_COMPONENT);
    }

    @Override
    public void proceedRune(SpellPattern pattern, CompiledSpell state, Vector2i currentCell, Vector2i direction) {
        pattern.proceedTile(state, currentCell, direction);
    }
}
