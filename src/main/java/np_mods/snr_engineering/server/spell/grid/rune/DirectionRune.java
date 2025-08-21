package np_mods.snr_engineering.server.spell.grid.rune;

import org.joml.Vector2i;

import java.util.List;

public class DirectionRune implements Rune{

    private List<Vector2i> directions;
    private boolean activated;

    public DirectionRune (List<Vector2i> directions) {
        this.directions = directions;
        activated = false;
    }

    public void activate() {
        activated = true;
    }

    public boolean isActivated() {
        return activated;
    }

    public List<Vector2i> getDirections() {
        return directions;
    }

    @Override
    public RuneType getType() {
        return RuneType.DIRECTION;
    }

    public DirectionRune clone(DirectionRune rune) {
        return new DirectionRune(rune.directions);
    }
}
