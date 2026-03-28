package np_mods.snr_engineering.spell.component.move.cases;

import np_mods.snr_engineering.spell.component.move.Move;
import org.joml.Vector2i;

import java.util.ArrayList;
import java.util.List;

public class DefaultMove extends Move implements Cloneable{
    private List<Vector2i> moveDirections;

    public DefaultMove(List<Vector2i> moveDirections) {
        this.moveDirections = moveDirections;
    }

    @Override
    public List<Vector2i> getDirections() {
        return moveDirections;
    }

    @Override
    public DefaultMove clone() {
        DefaultMove clone = (DefaultMove) super.clone();
        clone.moveDirections = new ArrayList<>(moveDirections);
        return clone;
    }
}
