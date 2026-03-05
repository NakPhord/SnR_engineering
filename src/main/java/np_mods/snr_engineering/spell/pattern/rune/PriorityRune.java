package np_mods.snr_engineering.spell.pattern.rune;

import np_mods.snr_engineering.spell.CompiledSpell;
import np_mods.snr_engineering.spell.component.priority.TargetPriority;
import np_mods.snr_engineering.spell.pattern.SpellPattern;
import org.joml.Vector2i;

public class PriorityRune extends Rune{

    public PriorityRune(TargetPriority priority) {
        super(priority.clone());
    }

    @Override
    public void proceedRune(SpellPattern pattern, CompiledSpell state, Vector2i currentCell, Vector2i direction) {
        state.targetPriorities.add((TargetPriority) component.clone());
        pattern.proceedTile(state, currentCell, direction);
    }
}
