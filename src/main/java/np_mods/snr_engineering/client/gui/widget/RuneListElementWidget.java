package np_mods.snr_engineering.client.gui.widget;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.AlwaysSelectedEntryListWidget;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.client.gui.GridScreen;
import np_mods.snr_engineering.server.SnREngineering;
import np_mods.snr_engineering.util.rune.RuneData;
import np_mods.snr_engineering.util.rune.RuneTable;

public class RuneListElementWidget extends AlwaysSelectedEntryListWidget.Entry {

    private static final Identifier identifierRune = new Identifier(SnREngineering.MOD_ID, "textures/gui/runes.png");
    private static final Identifier identifierTextBox = new Identifier(SnREngineering.MOD_ID, "textures/gui/rune_list_text.png");
    private RuneData data;
    private int parentX, height;

    public RuneListElementWidget(String data_id, int parentX, int height) {
        this.data = RuneTable.getRuneData(data_id);
        this.parentX = parentX;
        this.height = height;
    }

    public RuneData getData() {
        return data;
    }

    @Override
    public Text getNarration() {
        return Text.empty();
    }

    @Override
    public void render(DrawContext context, int index, int y, int x, int entryWidth, int entryHeight, int mouseX, int mouseY, boolean hovered, float tickDelta) {
        context.drawTexture(identifierRune, parentX, y, height * data.getxImageOffset(), height * data.getyImageOffset(), height, height, height * 32, height * 32);
        context.drawTexture(identifierTextBox, parentX + height, y, 5 * height, height * data.getyImageOffset(), 5 * height, height, 5 * height, height * GridScreen.getTabsAmount());
    }
}
