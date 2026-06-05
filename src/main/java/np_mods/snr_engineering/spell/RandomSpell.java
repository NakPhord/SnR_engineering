package np_mods.snr_engineering.spell;

import np_mods.snr_engineering.spell.component.target.SpellTarget;

import java.util.ArrayList;
import java.util.List;

public class RandomSpell extends Spell{

    List<Double> childSpellsProbabilities = new ArrayList<>();

    @Override
    public boolean isComplete() {
        return true;
    }

    @Override
    public void midCast(CastData data, SpellTarget source) {
        List<Spell> childSpellsCopy = new ArrayList<>(childSpells);
        childSpells = new ArrayList<>();

        double rand = Math.random();
        double currentProbabilitySum = 0.0;
        for (int i = 0; i < childSpellsProbabilities.size(); i++) {
            currentProbabilitySum += childSpellsProbabilities.get(i);
            if (rand < currentProbabilitySum) {
                childSpells.add(childSpellsCopy.get(i));
                break;
            }
        }

        super.midCast(data, source);

        childSpells = childSpellsCopy;
    }
}
