package np_mods.snr_engineering.spell.component;

import np_mods.snr_engineering.spell.component.parameter.SpellParameter;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public class RuneRepresentable implements Cloneable {

    private <T> void addNotNull(List<T> list, T element) {
        if (element != null) list.add(element);
    }

    public List<SpellParameter> getParameters() {
        try {
            List<SpellParameter> params = new ArrayList<>();
            for (Field field : this.getClass().getDeclaredFields()) {
                field.setAccessible(true);
                Object object = field.get(this);
                if (object instanceof SpellParameter<?> parameter) {
                    addNotNull(params, parameter);
                }
                if (object instanceof SpellParameter<?>[] parameters) {
                    for (SpellParameter<?> parameter : parameters) {
                        addNotNull(params, parameter);
                    }
                }
            }
            return params;
        } catch (IllegalAccessException e) {
            return new ArrayList<>();
        }
    }

    @Override
    public RuneRepresentable clone() {
        try {
            RuneRepresentable clone = (RuneRepresentable) super.clone();

            for (Field field : this.getClass().getDeclaredFields()) {
                field.setAccessible(true);
                Object object = field.get(this);
                if (object instanceof SpellParameter<?> parameter) {
                    field.set(clone, parameter.clone());
                }
                if (object instanceof SpellParameter<?>[] parameters) {
                    SpellParameter<?>[] cloneParameters = new SpellParameter[parameters.length];
                    for (int i = 0; i < parameters.length; i++) {
                        if (parameters[i] != null) {
                            cloneParameters[i] = parameters[i].clone();
                        }
                    }
                    field.set(clone, cloneParameters);
                }
            }

            return clone;
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}
