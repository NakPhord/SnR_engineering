package np_mods.snr_engineering.spell.pattern.rune.misc;

import np_mods.snr_engineering.spell.CompiledSpell;
import np_mods.snr_engineering.spell.component.direction.DirectionModifier;
import np_mods.snr_engineering.spell.pattern.SpellPattern;
import np_mods.snr_engineering.spell.pattern.rune.Rune;
import org.joml.Vector2i;

public class DirectionModifierRune extends Rune<DirectionModifier> {

    public DirectionModifierRune(DirectionModifier modifier) {
        super(modifier.clone());
    }

    @Override
    public void proceedRune(SpellPattern pattern, CompiledSpell state, Vector2i currentCell, Vector2i direction) {
        state.addDirectionModifier(component.clone());
        pattern.proceedTile(state, currentCell, direction);
    }
}
