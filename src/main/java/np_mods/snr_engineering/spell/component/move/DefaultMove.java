package np_mods.snr_engineering.spell.component.move;

import np_mods.snr_engineering.spell.component.RuneRepresentable;
import org.joml.Vector2i;

import java.util.ArrayList;
import java.util.List;

public class DefaultMove extends RuneRepresentable implements Cloneable{
    protected List<Vector2i> moveDirections;

    public DefaultMove(List<Vector2i> moveDirections) {
        this.moveDirections = moveDirections;
    }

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
