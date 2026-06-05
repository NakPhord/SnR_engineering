package np_mods.snr_engineering.client.gui.pattern_edit.widget.tab;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.client.gui.GuiUtils;
import np_mods.snr_engineering.client.gui.pattern_edit.PatternEditScreenState;

public class TabWidget extends ClickableWidget {
    private static final Identifier section = new Identifier(SnREngineering.MOD_ID, "textures/gui/tabsections/section.png");
    private static final int WIDTH = 28, HEIGHT = 22, X_OFFSET = 6,Y_OFFSET = 3, RUNE_SIZE = 16;

    private final PatternEditScreenState state;
    private final int tabIndex;
    private final Identifier runeToIcon;
    private final int x, y, trueWidth, trueHeight, runeX, runeY, trueRuneSize;

    public TabWidget(PatternEditScreenState state, int tabIndex, int x, int y, double pixelCoeff) {
        super(x, y, (int) (WIDTH * pixelCoeff), (int) (HEIGHT * pixelCoeff), Text.empty());
        this.state = state;
        this.tabIndex = tabIndex;
        runeToIcon = state.getFirstRuneInTab(tabIndex);
        this.x = x;
        this.y = y;
        trueWidth = (int) Math.round(WIDTH * pixelCoeff);
        trueHeight = (int) Math.round(HEIGHT * pixelCoeff);
        runeX = x + (int) Math.round(X_OFFSET * pixelCoeff);
        runeY = y + (int) Math.round(Y_OFFSET * pixelCoeff);
        trueRuneSize = (int) Math.round(RUNE_SIZE * pixelCoeff);
    }

    @Override
    protected void renderButton(DrawContext context, int mouseX, int mouseY, float delta) {
        context.drawTexture(section, x, y, 0, 0, trueWidth, trueHeight, trueWidth, trueHeight);
        GuiUtils.drawRune(runeToIcon, context, runeX, runeY, trueRuneSize);
    }

    @Override
    public void onClick(double mouseX, double mouseY) {
        state.setSelectedTab(tabIndex);
        super.onClick(mouseX, mouseY);
    }

    @Override
    protected void appendClickableNarrations(NarrationMessageBuilder builder) {}
}
