package np_mods.snr_engineering.spell.component.element;

import np_mods.snr_engineering.spell.component.element.cases.AirElement;
import np_mods.snr_engineering.spell.component.element.cases.EarthElement;
import np_mods.snr_engineering.spell.component.element.cases.FireElement;
import np_mods.snr_engineering.spell.component.element.cases.WaterElement;

public class Elements {
    public static final Element
            NO_ELEMENT = new Element(),
            FIRE = new FireElement(),
            WATER = new WaterElement(),
            AIR = new AirElement(),
            EARTH = new EarthElement();

    static {
        FIRE.addWeakness(WATER);
        WATER.addWeakness(AIR);
        AIR.addWeakness(EARTH);
        EARTH.addWeakness(FIRE);
    }
}
