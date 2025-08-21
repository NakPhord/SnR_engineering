package np_mods.snr_engineering.client.gui.widget;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.widget.AlwaysSelectedEntryListWidget;

public class RuneListWidget extends AlwaysSelectedEntryListWidget {

    public RuneListWidget(int width, int height, int top, int bottom, int itemHeight) {
        super(MinecraftClient.getInstance(), width, height, top, bottom, itemHeight);
    }

    public void clearRunes() {
        clearEntries();
    }

    public void addRune(String data_id) {
        addEntry(new RuneListElementWidget(data_id, left, itemHeight));
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (mouseX > left && mouseX < left + 6 * itemHeight) {
            int entry = (int) Math.floor((mouseY - top + getScrollAmount()) / itemHeight);
            setSelected(getEntry(entry));
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }
}
