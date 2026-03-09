package np_mods.snr_engineering.spell.component.element;

import np_mods.snr_engineering.spell.component.RuneRepresentable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Element extends RuneRepresentable implements Cloneable{

    public static final Element
            NO_ELEMENT = new Element(),
            FIRE = new Element(),
            WATER = new Element(),
            AIR = new Element(),
            EARTH = new Element();

    static {
        FIRE.weaknesses.add(WATER);
        WATER.weaknesses.add(AIR);
        AIR.weaknesses.add(EARTH);
        EARTH.weaknesses.add(FIRE);
    }

    private final List<Element> weaknesses = new ArrayList<>();

    public List<Element> getWeaknesses() {
        return Collections.unmodifiableList(weaknesses);
    }

    @Override
    public Element clone() {
        return (Element) super.clone();
    }
}
