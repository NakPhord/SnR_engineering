package np_mods.snr_engineering.spell.pattern.rune.move;

import np_mods.snr_engineering.spell.CompiledRandomSpell;
import np_mods.snr_engineering.spell.CompiledSpell;
import np_mods.snr_engineering.spell.component.move.RandomTwoPathsMove;
import np_mods.snr_engineering.spell.pattern.SpellPattern;
import np_mods.snr_engineering.spell.pattern.rune.Rune;
import org.joml.Vector2i;

public class RandomMoveRune extends Rune<RandomTwoPathsMove> {

    public RandomMoveRune(RandomTwoPathsMove component) {
        super((RandomTwoPathsMove) component.clone());
    }

    @Override
    public void proceedRune(SpellPattern pattern, CompiledSpell state, Vector2i currentCell, Vector2i direction) {
        CompiledRandomSpell randomSpellState = new CompiledRandomSpell(state);
        //System.out.println(randomSpellState.getSpell());
        state.addChildSpell(randomSpellState.getSpell());
        for (Vector2i newDirection : component.getDirectionsAndProbabilities().keySet()) {
            CompiledSpell newState = new CompiledSpell(state);
            randomSpellState.addChildSpell(newState.getSpell(), component.getDirectionsAndProbabilities().get(newDirection));
            pattern.proceedTile(newState, currentCell, newDirection);
        }
    }
}
