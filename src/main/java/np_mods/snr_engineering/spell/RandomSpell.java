package np_mods.snr_engineering.spell;

import np_mods.snr_engineering.spell.component.owner.SpellOwner;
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
    public void cast(SpellOwner owner, SpellTarget source) {
        List<Spell> childSpellsCopy = new ArrayList<>(childSpells);
        childSpells = new ArrayList<>();

        double rand = Math.random();
        System.out.println(rand);
        double currentProbabilitySum = 0.0;
        for (int i = 0; i < childSpellsProbabilities.size(); i++) {
            currentProbabilitySum += childSpellsProbabilities.get(i);
            if (rand < currentProbabilitySum) {
                childSpells.add(childSpellsCopy.get(i));
                break;
            }
        }

        super.cast(owner, source);

        childSpells = childSpellsCopy;
    }
}
