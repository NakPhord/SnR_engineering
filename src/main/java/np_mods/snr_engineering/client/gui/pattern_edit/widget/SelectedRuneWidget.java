package np_mods.snr_engineering.client.gui.pattern_edit.widget;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.client.gui.GuiUtils;
import np_mods.snr_engineering.client.gui.pattern_edit.PatternEditScreenState;

public class SelectedRuneWidget extends ClickableWidget {

    private final PatternEditScreenState state;
    private final int size, border;

    public SelectedRuneWidget(PatternEditScreenState state, int size, int border) {
        super(0, 0, Integer.MAX_VALUE, Integer.MAX_VALUE, Text.empty());
        this.state = state;
        this.size = size;
        this.border = border;
    }

    @Override
    protected void renderButton(DrawContext context, int mouseX, int mouseY, float delta) {
        Identifier selectedRune = state.getSelectedRune();
        if (selectedRune == null || mouseX > border)
            return;
        GuiUtils.drawRune(selectedRune, context, mouseX - size / 2, mouseY - size / 2, size);
    }

    @Override
    public void onClick(double mouseX, double mouseY) {
        state.unselectRune();
        super.onClick(mouseX, mouseY);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double amount) {
        return super.mouseScrolled(mouseX, mouseY, amount);
    }

    @Override
    protected void appendClickableNarrations(NarrationMessageBuilder builder) {}
}
