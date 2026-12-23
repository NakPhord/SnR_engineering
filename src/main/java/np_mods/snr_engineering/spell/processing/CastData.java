package np_mods.snr_engineering.spell.processing;

import net.minecraft.util.Identifier;
import np_mods.snr_engineering.spell.component.owner.SpellOwner;
import np_mods.snr_engineering.spell.component.target.SpellTarget;

import java.util.HashMap;
import java.util.Map;

public class CastData implements Cloneable{
    private final SpellOwner owner;
    private SpellTarget target;
    private final Map<Identifier, Integer> componentsUses = new HashMap<>();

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

    public void incrementComponentUses(Identifier id) {
        int value = componentsUses.getOrDefault(id, 0);
        value++;
        componentsUses.put(id, value);
    }
    public Integer getComponentUses(Identifier id) {
        return componentsUses.getOrDefault(id, 0);
    }

    public Map<Identifier, Integer> getComponentsUsesMap() {
        return componentsUses;
    }
    public void setComponentsUsesMap(Map<Identifier, Integer> map) {
        componentsUses.clear();
        componentsUses.putAll(map);
    }

    @Override
    public CastData clone() {
        try {
            CastData clone = (CastData) super.clone();
            if (target != null) clone.target = target.clone();
            return clone;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}
