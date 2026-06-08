package np_mods.snr_engineering.data.component;

import dev.onyxstudios.cca.api.v3.component.sync.AutoSyncedComponent;
import dev.onyxstudios.cca.api.v3.entity.PlayerComponent;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NbtCompound;
import np_mods.snr_engineering.registry.CardinalComponents;
import np_mods.snr_engineering.spell.component.element.Element;
import np_mods.snr_engineering.spell.component.element.Elements;

public class ShieldComponent implements PlayerComponent, AutoSyncedComponent {
    private static final double MAX_VALUE = 20;
    private static final String name = "mana_shield";

    private double value = 0.0;
    private Element element = Elements.NO_ELEMENT;

    public double getValue() {
        return value;
    }
    public Element getElement() {
        return element;
    }

    public void setShield(double value, Element element) {
        this.value = Math.max(Math.min(value, MAX_VALUE), 0);
        this.element = element;
    }
    public void addShield(double value, Element element, Entity player) {
        if (element != this.element) {
            setShield(value, element);
        } else {
            this.value = Math.max(Math.min(this.value + value, MAX_VALUE), 0);
        }
        CardinalComponents.MANA_SHIELD.sync(player);
    }

    @Override
    public void readFromNbt(NbtCompound nbtCompound) {
        value = Double.isNaN(nbtCompound.getDouble(name + ".value")) ? 0 : nbtCompound.getDouble(name + ".value");
        element = Elements.getElement(nbtCompound.getString(name + ".element"));
    }

    @Override
    public void writeToNbt(NbtCompound nbtCompound) {
        nbtCompound.putDouble(name + ".value", value);
        nbtCompound.putString(name + ".element", element.getId());
    }
}
