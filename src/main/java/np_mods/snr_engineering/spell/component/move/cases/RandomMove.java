package np_mods.snr_engineering.spell.component.move.cases;

import net.minecraft.text.Text;
import np_mods.snr_engineering.spell.component.move.Move;
import np_mods.snr_engineering.spell.component.parameter.cases.NumberParameter;
import org.joml.Vector2i;

import java.util.List;

public class RandomMove extends Move implements Cloneable{
    private final NumberParameter chance = new NumberParameter(Text.translatable("rune.parameter.move_chance"), 50, 0, 100, 1);

    private Vector2i firstMoveDirection, secondMoveDirection;

    public RandomMove(Vector2i firstMoveDirection, Vector2i secondMoveDirection) {
        this.firstMoveDirection = firstMoveDirection;
        this.secondMoveDirection = secondMoveDirection;
    }

    @Override
    public List<Vector2i> getDirections() {
        if (Math.random() < chance.getValue() / 100)
            return List.of(firstMoveDirection);
        else
            return List.of(secondMoveDirection);
    }

    @Override
    public RandomMove clone() {
        RandomMove clone = (RandomMove) super.clone();
        clone.firstMoveDirection = firstMoveDirection;
        clone.secondMoveDirection = secondMoveDirection;
        return clone;
    }
}
