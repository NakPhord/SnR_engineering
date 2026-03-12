package np_mods.snr_engineering.spell.component;

import np_mods.snr_engineering.spell.component.parameter.SpellParameter;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public class RuneRepresentable implements Cloneable {

    public List<SpellParameter> getParameters() {
        try {
            List<SpellParameter> params = new ArrayList<>();
            for (Field field : this.getClass().getDeclaredFields()) {
                field.setAccessible(true);
                Object param = field.get(this);
                if (param instanceof SpellParameter<?>) {
                    params.add((SpellParameter<?>) param);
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
                Object param = field.get(this);
                if (param instanceof SpellParameter<?>) {
                    field.set(clone, ((SpellParameter<?>) param).clone());
                    SpellParameter cloneParam = ((SpellParameter) field.get(clone));
                    cloneParam.setValue(((SpellParameter<?>) param).getValue());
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
