package np_mods.snr_engineering.spell.component;

import np_mods.snr_engineering.spell.component.parameter.ParameterIdentifier;
import np_mods.snr_engineering.spell.component.parameter.SpellParameter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class RuneRepresentable implements Cloneable{

    private ArrayList<SpellParameter> parameters = new ArrayList<>();
    private final HashMap<ParameterIdentifier<? extends SpellParameter>, Integer> idToIndexes = new HashMap<>();

    protected <T extends SpellParameter> void addParameter(ParameterIdentifier<T> identifier, T parameter) {
        int paramIndex = parameters.size();
        parameters.add(paramIndex, parameter);
        idToIndexes.put(identifier, paramIndex);
    }

    protected <V, T extends SpellParameter<V>> V getParameterValue(ParameterIdentifier<T> identifier) {
        return ((SpellParameter<V>) parameters.get(idToIndexes.get(identifier))).getValue();
    }
    public List<SpellParameter> getParameters() {
        return parameters;
    }

    @Override
    public RuneRepresentable clone() {
        try {
            RuneRepresentable clone = (RuneRepresentable) super.clone();
            clone.parameters = new ArrayList<>();
            parameters.forEach(p -> clone.parameters.add(p.clone()));
            return clone;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}
