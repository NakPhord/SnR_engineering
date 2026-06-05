package np_mods.snr_engineering.client.gui.macro.widget;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.client.gui.macro.MacroEditScreen;

public class SaveButtonWidget extends ClickableWidget {
    private static final Identifier save = new Identifier(SnREngineering.MOD_ID, "textures/gui/save.png");
    private final MacroEditScreen parentScreen;

    public SaveButtonWidget(MacroEditScreen parentScreen, int x, int y, int width, int height) {
        super(x, y, width, height, Text.empty());
        this.parentScreen = parentScreen;
    }

    @Override
    protected void renderButton(DrawContext context, int mouseX, int mouseY, float delta) {
        context.drawTexture(save, getX(), getY(), 0, 0, getWidth(), getHeight(), getWidth(), getHeight());
    }

    @Override
    public void onClick(double mouseX, double mouseY) {
        parentScreen.close();
        super.onClick(mouseX, mouseY);
    }

    @Override
    protected void appendClickableNarrations(NarrationMessageBuilder builder) {

    }
}
