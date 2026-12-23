package np_mods.snr_engineering.spell.component.element;

import net.minecraft.entity.damage.DamageType;
import net.minecraft.registry.RegistryKey;
import np_mods.snr_engineering.spell.component.RuneRepresentable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Element extends RuneRepresentable implements Cloneable {

    private final List<Element> WEAKNESSES = new ArrayList<>();
    private final List<Element> RESISTANCES = new ArrayList<>();

    public void addWeakness(Element weakness) {
        WEAKNESSES.add(weakness);
        weakness.RESISTANCES.add(this);
    }

    public List<Element> getWeaknesses() {
        return Collections.unmodifiableList(WEAKNESSES);
    }
    public List<Element> getResistances() {
        return RESISTANCES;
    }

    public abstract RegistryKey<DamageType> getDamageType();

    public abstract String getId();

    public abstract int getColor();
    public abstract int getOutlineColor();
    public int getColorWithoutOpacity() {
        return (getColor() % 0xFF000000) + 0xFF000000;
    }

    @Override
    public Element clone() {
        return this;
    }
}
