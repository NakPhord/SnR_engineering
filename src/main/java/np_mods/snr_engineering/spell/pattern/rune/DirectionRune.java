package np_mods.snr_engineering.spell.pattern.rune;

import np_mods.snr_engineering.spell.CompiledSpell;
import np_mods.snr_engineering.spell.component.RuneRepresentable;
import np_mods.snr_engineering.spell.pattern.SpellPattern;
import org.joml.Vector2i;

import java.util.ArrayList;
import java.util.List;

public class DirectionRune extends Rune<RuneRepresentable> implements Cloneable{

    private List<Vector2i> directions;

    public DirectionRune (List<Vector2i> directions) {
        super(EMPTY_COMPONENT);
        this.directions = directions;
    }

    @Override
    public void proceedRune(SpellPattern pattern, CompiledSpell state, Vector2i currentCell, Vector2i direction) {
        List<Vector2i> directionsCopy = new ArrayList<>(directions);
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

    @Override
    public DirectionRune clone() {
        DirectionRune clone = (DirectionRune) super.clone();
        clone.directions = directions;
        return clone;
    }
}
