package np_mods.snr_engineering.spell.pattern.rune;

import np_mods.snr_engineering.spell.CompiledSpell;
import np_mods.snr_engineering.spell.component.target.SpellTargetType;
import np_mods.snr_engineering.spell.pattern.SpellPattern;
import org.joml.Vector2i;

public class TargetTypeRune extends Rune {


    public TargetTypeRune (SpellTargetType targetType) {
        super(targetType.clone());
    }

    @Override
    public void proceedRune(SpellPattern pattern, CompiledSpell state, Vector2i currentCell, Vector2i direction) {
        state.targetType.merge((SpellTargetType) component);
        pattern.proceedTile(state, currentCell, direction);
    }
}
