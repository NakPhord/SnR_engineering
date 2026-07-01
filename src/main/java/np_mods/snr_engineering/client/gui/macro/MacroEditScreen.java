package np_mods.snr_engineering.client.gui.macro;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.client.gui.macro.widget.ColorPickWidget;
import np_mods.snr_engineering.client.gui.macro.widget.ImageCreationWidget;
import np_mods.snr_engineering.client.gui.macro.widget.NameInputWidget;
import np_mods.snr_engineering.client.gui.macro.widget.SaveButtonWidget;

public class MacroEditScreen extends Screen {
    private static final Identifier BACKGROUND = new Identifier(SnREngineering.MOD_ID, "textures/gui/macro_edit_back.png");

    private final MacroState state;
    private final Screen parentScreen;

    private int windowHeight, windowWidth, windowX, windowY;

    public MacroEditScreen(Screen parentScreen, MacroState state) {
        super(Text.empty());
        this.parentScreen = parentScreen;
        this.state = state;
    }

    @Override
    protected void init() {
        int pixelWidth = 55;
        int pixelHeight = 60;

        windowWidth = ((width / 4) / 55) * 55;
        double pixelCoeff = (double) windowWidth / pixelWidth;
        windowHeight = (int) (pixelCoeff * pixelHeight);

        windowX = (width - windowWidth) / 2;
        windowY = (height - windowHeight) / 2;

        int xImage = windowX + (int) (6 * pixelCoeff);
        int yImage = windowY + (int) (23 * pixelCoeff);
        int sizeImage = (int) (32 * pixelCoeff);
        addDrawableChild(new ImageCreationWidget(state, xImage, yImage, sizeImage));

        int xColorPick = windowX + (int) (40 * pixelCoeff);
        int yColorPick1 = windowY + (int) (23 * pixelCoeff);
        int yColorPick2 = windowY + (int) (34 * pixelCoeff);
        int yColorPick3 = windowY + (int) (45 * pixelCoeff);
        int activeSizeColorPick = (int) (10 * pixelCoeff);
        int passiveSizeColorPick = (int) (8 * pixelCoeff);

        addDrawableChild(new ColorPickWidget(state, xColorPick, yColorPick1, passiveSizeColorPick, activeSizeColorPick, MacroState.Color.BACKGROUND));
        addDrawableChild(new ColorPickWidget(state, xColorPick, yColorPick2, passiveSizeColorPick, activeSizeColorPick, MacroState.Color.ACTIVE_1));
        addDrawableChild(new ColorPickWidget(state, xColorPick, yColorPick3, passiveSizeColorPick, activeSizeColorPick, MacroState.Color.ACTIVE_2));

        int textX = windowX + (int) (6 * pixelCoeff);
        int textY = windowY + (int) (6 * pixelCoeff);
        int textWidth = (int) (44 * pixelCoeff);
        int textHeight = (int) (9 * pixelCoeff);

        addDrawableChild(new NameInputWidget(state, textRenderer, textX, textY, textWidth, textHeight));

        int saveX = windowX + windowWidth + (int) (2 * pixelCoeff);
        int saveY = windowY;
        int saveWidth = (int) (18 * pixelCoeff);
        int saveHeight = (int) (19 * pixelCoeff);
        addDrawableChild(new SaveButtonWidget(this, saveX, saveY, saveWidth, saveHeight));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context);

        context.drawTexture(BACKGROUND, windowX, windowY, 0, 0, windowWidth, windowHeight, windowWidth, windowHeight);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public void close() {
        state.saveMacroRune();
        if (parentScreen != null) {
            assert client != null;
            client.setScreen(parentScreen);
        } else {
            super.close();
        }
    }
}
