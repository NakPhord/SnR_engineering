package np_mods.snr_engineering.spell.component.move;

import net.minecraft.text.Text;
import np_mods.snr_engineering.spell.component.parameter.cases.NumberParameter;
import org.joml.Vector2i;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RandomTwoPathsMove extends DefaultMove{
    private final NumberParameter chance = new NumberParameter(Text.translatable("rune.parameter.move_chance"), 50, 0, 100, 1);

    public RandomTwoPathsMove(Vector2i first, Vector2i second) {
        super(List.of(first, second));
    }

    public Map<Vector2i, Double> getDirectionsAndProbabilities() {
        HashMap<Vector2i, Double> map = new HashMap<>();
        map.put(moveDirections.get(0), chance.getValue() / 100);
        map.put(moveDirections.get(1), 1 - chance.getValue() / 100);
        return map;
    }
}
