package np_mods.snr_engineering.spell.component.element;

import np_mods.snr_engineering.spell.component.RuneRepresentable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Element extends RuneRepresentable implements Cloneable{

    private final List<Element> weaknesses = new ArrayList<>();

    public void addWeakness(Element weakness) {
        weaknesses.add(weakness);
    }

    public List<Element> getWeaknesses() {
        return Collections.unmodifiableList(weaknesses);
    }

    public abstract String getId();

    public abstract int getColor();

    @Override
    public Element clone() {
        return this;
    }
}
