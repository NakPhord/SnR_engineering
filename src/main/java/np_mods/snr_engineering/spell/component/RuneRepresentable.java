package np_mods.snr_engineering.spell.component;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.spell.component.parameter.SpellParameter;
import np_mods.snr_engineering.util.NbtStateSerializable;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public class RuneRepresentable implements Cloneable, NbtStateSerializable {

    private static final Identifier DEFAULT_IDENTIFIER = new Identifier(SnREngineering.MOD_ID, "default");
    private Identifier identifier = DEFAULT_IDENTIFIER;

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

    public void setIdentifier(Identifier identifier) {
        if (this.identifier.equals(DEFAULT_IDENTIFIER)) {
            this.identifier = identifier;
        }
    }
    public Identifier getIdentifier() {
        return identifier;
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

    @Override
    public NbtCompound makeStateCompound() {
        return new NbtCompound();
    }

    @Override
    public void loadStateFrom(NbtCompound compound) {

    }
}
