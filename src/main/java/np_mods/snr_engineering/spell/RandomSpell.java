package np_mods.snr_engineering.spell;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtDouble;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;

import java.util.ArrayList;
import java.util.List;

public class RandomSpell extends Spell {

    List<Double> childSpellsProbabilities = new ArrayList<>();

    @Override
    public boolean isComplete() {
        return true;
    }

    @Override
    public List<Spell> getChildSpells() {
        double rand = Math.random();
        double currentProbabilitySum = 0.0;
        for (int i = 0; i < childSpellsProbabilities.size(); i++) {
            currentProbabilitySum += childSpellsProbabilities.get(i);
            if (rand < currentProbabilitySum) {
                return List.of(childSpells.get(i));
            }
        }
        return new ArrayList<>();
    }

    @Override
    public NbtCompound makeStateCompound() {
        NbtCompound compound = super.makeStateCompound();
        NbtList probabilitiesList = new NbtList();
        for (double probability : childSpellsProbabilities) {
            NbtCompound probabilityCompound = new NbtCompound();
            probabilityCompound.putDouble("probability", probability);
            probabilitiesList.add(probabilityCompound);
        }
        compound.put("probabilities", probabilitiesList);
        return compound;
    }

    @Override
    public void loadStateFrom(NbtCompound compound) {
        super.loadStateFrom(compound);
        NbtList probabilitiesList = compound.getList("probabilities", NbtElement.COMPOUND_TYPE);
        for (NbtElement element : probabilitiesList) {
            childSpellsProbabilities.add(((NbtDouble) element).doubleValue());
        }
    }
}
