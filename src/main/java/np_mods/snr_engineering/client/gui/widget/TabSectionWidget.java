package np_mods.snr_engineering.client.gui.widget;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.client.gui.GridScreen;
import np_mods.snr_engineering.server.SnREngineering;

public class TabSectionWidget extends ClickableWidget {

    private final Identifier identifier = new Identifier(SnREngineering.MOD_ID, "textures/gui/tab_icons.png");

    private GridScreen parentScreen;

    private int tab_id, x, y;

    private float u, v;

    public TabSectionWidget(GridScreen screen, int tab_id, int x, int y, int width, int height, float u, float v) {
        super(x, y, width, height, Text.empty());
        parentScreen = screen;
        this.tab_id = tab_id;
        this.x = x;
        this.y = y;
        this.u = u;
        this.v = v;
    }

    @Override
    protected void renderButton(DrawContext context, int mouseX, int mouseY, float delta) {
        context.drawTexture(identifier, x, y, u, v, width, height, width, height * GridScreen.getTabsAmount());
    }

    @Override
    protected void appendClickableNarrations(NarrationMessageBuilder builder) {

    }

    @Override
    public void onClick(double mouseX, double mouseY) {
        super.onClick(mouseX, mouseY);
        parentScreen.changeTab(tab_id);
    }
}
