package np_mods.snr_engineering.spell.pattern.rune.move;

import np_mods.snr_engineering.spell.CompiledSpell;
import np_mods.snr_engineering.spell.component.move.DefaultMove;
import np_mods.snr_engineering.spell.pattern.SpellPattern;
import np_mods.snr_engineering.spell.pattern.rune.Rune;
import org.joml.Vector2i;

import java.util.ArrayList;
import java.util.List;

public class DefaultMoveRune extends Rune<DefaultMove> {

    public DefaultMoveRune(DefaultMove move) {
        super(move.clone());
    }

    @Override
    public void proceedRune(SpellPattern pattern, CompiledSpell state, Vector2i currentCell, Vector2i direction) {
        List<Vector2i> directionsCopy = new ArrayList<>(component.getDirections());
        directionsCopy.remove(new Vector2i(-direction.x, -direction.y));
        if (directionsCopy.size() == 1) {
            pattern.proceedTile(state, currentCell, directionsCopy.get(0));
        } else {
            for (Vector2i newDirection : directionsCopy) {
                CompiledSpell newState = new CompiledSpell(state);
                state.addChildSpell(newState.getSpell());
                pattern.proceedTile(newState, currentCell, newDirection);
            }

            state.removeUnfinishedChildren();
        }
    }
}
