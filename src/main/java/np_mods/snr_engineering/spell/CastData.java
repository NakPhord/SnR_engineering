package np_mods.snr_engineering.spell;

import np_mods.snr_engineering.spell.component.owner.SpellOwner;
import np_mods.snr_engineering.spell.component.target.SpellTarget;

import java.util.HashMap;

public class CastData implements Cloneable{
    private SpellOwner owner;
    private SpellTarget target;
    private final HashMap<Class, Integer> componentsUses = new HashMap<>();

    public CastData(SpellOwner owner) {
        this.owner = owner;
    }

    public void setTarget(SpellTarget target) {
        this.target = target;
    }
    public SpellTarget getTarget() {
        return target;
    }
    public SpellOwner getOwner() {
        return owner;
    }

    public void incrementComponentUses(Class clazz) {
        int value = componentsUses.getOrDefault(clazz, 0);
        value++;
        componentsUses.put(clazz, value);
    }
    public Integer getComponentUses(Class clazz) {
        return componentsUses.getOrDefault(clazz, 0);
    }

    @Override
    public CastData clone() {
        try {
            CastData clone = (CastData) super.clone();
            clone.owner = owner;
            if (target != null) clone.target = target.clone();
            return clone;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}
