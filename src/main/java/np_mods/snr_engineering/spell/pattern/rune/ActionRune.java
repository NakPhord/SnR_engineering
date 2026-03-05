package np_mods.snr_engineering.spell.pattern.rune;

import np_mods.snr_engineering.spell.CompiledSpell;
import np_mods.snr_engineering.spell.component.action.SpellAction;
import np_mods.snr_engineering.spell.pattern.SpellPattern;
import org.joml.Vector2i;

public class ActionRune extends Rune {

    public ActionRune(SpellAction action) {
        super(action.clone());
    }

    @Override
    public void proceedRune(SpellPattern pattern, CompiledSpell state, Vector2i currentCell, Vector2i direction) {
        SpellAction action = ((SpellAction) component).clone();
        CompiledSpell newState = new CompiledSpell();
        action.setSuccessSpell(newState.spell);
        state.addAction(action);

        pattern.proceedTile(newState, currentCell, direction);

        state.removeUnfinishedChildren();
    }

}
