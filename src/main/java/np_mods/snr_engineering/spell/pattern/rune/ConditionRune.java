package np_mods.snr_engineering.spell.pattern.rune;

import np_mods.snr_engineering.spell.CompiledSpell;
import np_mods.snr_engineering.spell.component.condition.SpellCondition;
import np_mods.snr_engineering.spell.pattern.SpellPattern;
import org.joml.Vector2i;

public class ConditionRune extends Rune<SpellCondition> {

    public ConditionRune(SpellCondition condition) {
        super(condition.clone());
    }

    @Override
    public void proceedRune(SpellPattern pattern, CompiledSpell state, Vector2i currentCell, Vector2i direction) {
        state.addCondition(component);
        pattern.proceedTile(state, currentCell, direction);
    }
}
