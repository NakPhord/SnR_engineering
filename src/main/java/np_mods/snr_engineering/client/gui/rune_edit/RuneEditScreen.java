package np_mods.snr_engineering.client.gui.rune_edit;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.client.gui.GuiUtils;
import np_mods.snr_engineering.client.gui.pattern_edit.PatternEditScreen;
import np_mods.snr_engineering.client.gui.rune_edit.widget.ParameterWidget;
import np_mods.snr_engineering.spell.component.parameter.SpellParameter;
import np_mods.snr_engineering.spell.pattern.rune.RuneData;


public class RuneEditScreen extends Screen {

    private static final Identifier top = new Identifier(SnREngineering.MOD_ID, "textures/gui/runepage/top.png");
    private static final Identifier middle = new Identifier(SnREngineering.MOD_ID, "textures/gui/runepage/middle.png");
    private static final Identifier bottom = new Identifier(SnREngineering.MOD_ID, "textures/gui/runepage/bottom.png");

    private final PatternEditScreen parent;
    private final RuneData runeData;

    private double pixelCoeff = 0;

    private int windowHeight, windowWidth, windowX, windowY;

    public RuneEditScreen(PatternEditScreen parent, RuneData runeData) {
        super(Text.empty());
        this.parent = parent;
        this.runeData = runeData;
    }

    @Override
    protected void init() {
        super.init();

        int pixelHeight = 35;
        int pixelWidth = 77;

        for (SpellParameter parameter : runeData.getRune().getComponent().getParameters()) {
            ParameterWidget widget = ParameterWidget.widgetFromParameter(parameter, 0, 0, 0);
            if (widget == null) continue;
            pixelHeight += widget.getPixelHeight();
        }

        windowWidth = width / 4;
        pixelCoeff = (double) windowWidth / pixelWidth;
        windowHeight = (int) (pixelCoeff * pixelHeight);

        windowX = (width - windowWidth) / 2;
        windowY = (height - windowHeight) / 2;

        int currentPixelHeight = 27;

        for (SpellParameter parameter : runeData.getRune().getComponent().getParameters()) {
            ParameterWidget widget = ParameterWidget.widgetFromParameter(parameter, windowX, windowY + (int) (currentPixelHeight * pixelCoeff), pixelCoeff);
            if (widget == null) continue;

            widget.setTextRenderer(textRenderer);
            addDrawableChild(widget);
            currentPixelHeight += widget.getPixelHeight();
        }
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context);

        int topHeight = (int) (pixelCoeff * 27);
        int bottomHeight = (int) (pixelCoeff * 8);
        int middleHeight = windowHeight - topHeight - bottomHeight;

        context.drawTexture(top, windowX, windowY, 0, 0, windowWidth, topHeight, windowWidth, topHeight);
        context.drawTexture(middle, windowX, windowY + topHeight, 0, 0, windowWidth, middleHeight, windowWidth, middleHeight);
        context.drawTexture(bottom, windowX, windowY + middleHeight + topHeight, 0, 0, windowWidth, bottomHeight, windowWidth, bottomHeight);

        GuiUtils.drawRune(runeData, context,
                (int) (windowX + 5 * pixelCoeff),
                (int) (windowY + 5 * pixelCoeff),
                (int) (pixelCoeff * 16)
        );

        GuiUtils.drawTextInBox(
                context,
                textRenderer,
                runeData.getName(),
                (int) (windowX + 28 * pixelCoeff),
                (int) (windowY + 9 * pixelCoeff),
                (int) (42 * pixelCoeff),
                (int) (11 * pixelCoeff),
                0x591800,
                new GuiUtils.TextSettings()
        );

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public void close() {
        if (client != null) {
            client.setScreen(parent);
        }
    }
}