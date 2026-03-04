package np_mods.snr_engineering.spell.component;

import np_mods.snr_engineering.spell.component.parameter.SpellParameter;

import java.util.ArrayList;
import java.util.HashMap;

public class RuneRepresentable implements Cloneable{

    protected ArrayList<SpellParameter> parameters = new ArrayList<>();
    private final HashMap<String, Integer> idToIndexes = new HashMap<>();

    public ArrayList<SpellParameter> getParameters() {
        return new ArrayList<>(parameters);
    }
    public void setParameters(ArrayList<SpellParameter> parameters) {
        this.parameters = new ArrayList<>();
        for (SpellParameter parameter : parameters)
            this.parameters.add(parameter.clone());
    }

    protected <T extends SpellParameter> void addParameter(String id, T parameter) {
        int paramIndex = parameters.size();
        parameters.add(paramIndex, parameter);
        idToIndexes.put(id, paramIndex);
    }
    protected <T extends SpellParameter, V> V getParameterValue(String id, Class<V> clazz) {
        int paramIndex = idToIndexes.get(id);
        SpellParameter parameter = parameters.get(paramIndex);
        return parameter.getValue();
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
