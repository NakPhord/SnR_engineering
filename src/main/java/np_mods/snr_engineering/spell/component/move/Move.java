package np_mods.snr_engineering.spell.component.move;

import np_mods.snr_engineering.spell.component.RuneRepresentable;
import org.joml.Vector2i;

import java.util.List;

public abstract class Move extends RuneRepresentable implements Cloneable{

    public abstract List<Vector2i> getDirections();

    @Override
    public Move clone() {
        return (Move) super.clone();
    }
}
