package np_mods.snr_engineering.spell.pattern.rune.misc;

import np_mods.snr_engineering.spell.CompiledSpell;
import np_mods.snr_engineering.spell.component.target.SpellTargetType;
import np_mods.snr_engineering.spell.pattern.SpellPattern;
import np_mods.snr_engineering.spell.pattern.rune.Rune;
import org.joml.Vector2i;

public class TargetTypeRune extends Rune<SpellTargetType> {


    public TargetTypeRune (SpellTargetType targetType) {
        super(targetType.clone());
    }

    @Override
    public void proceedRune(SpellPattern pattern, CompiledSpell state, Vector2i currentCell, Vector2i direction) {
        state.mergeTargetType(component);
        pattern.proceedTile(state, currentCell, direction);
    }
}
