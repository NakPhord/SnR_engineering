package np_mods.snr_engineering.data.component;

import dev.onyxstudios.cca.api.v3.component.sync.AutoSyncedComponent;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NbtCompound;
import np_mods.snr_engineering.registry.CardinalComponents;
import np_mods.snr_engineering.spell.component.element.Element;

public class ManaComponent implements AutoSyncedComponent {

    private double mana = 0;
    private final String name;
    private final Element element;

    public ManaComponent(Element element) {
        this.name = "mana." + element.getId();
        this.element = element;
    }

    public double getMana() {
        return mana;
    }

    public void setMana(double mana, Entity player) {
        this.mana = mana;
        CardinalComponents.MANA.get(element).sync(player);
    }

    @Override
    public void readFromNbt(NbtCompound nbtCompound) {
        mana = Double.isNaN(nbtCompound.getDouble(name)) ? 0 : nbtCompound.getDouble(name);
    }

    @Override
    public void writeToNbt(NbtCompound nbtCompound) {
        nbtCompound.putDouble(name, mana);
    }
}
