package np_mods.snr_engineering.data.component;

import dev.onyxstudios.cca.api.v3.component.sync.AutoSyncedComponent;
import dev.onyxstudios.cca.api.v3.entity.PlayerComponent;
import net.minecraft.nbt.NbtCompound;

public class IntComponent implements PlayerComponent, AutoSyncedComponent {

    private final String name;
    private int value = 0;

    public IntComponent(String name) {
        this.name = name;
    }

    public int getValue() {
        return value;
    }
    public void setValue(int value) {
        this.value = value;
    }

    public void increment() {
        value++;
    }
    public void decrement() {
        value--;
    }

    @Override
    public void readFromNbt(NbtCompound nbtCompound) {
        value = nbtCompound.getInt(name);
    }

    @Override
    public void writeToNbt(NbtCompound nbtCompound) {
        nbtCompound.putInt(name, value);
    }
}
