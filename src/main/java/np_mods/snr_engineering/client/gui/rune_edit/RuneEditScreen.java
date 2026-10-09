package np_mods.snr_engineering.client.gui.rune_edit;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.client.gui.GuiUtils;
import np_mods.snr_engineering.client.gui.pattern_edit.PatternEditScreen;
import np_mods.snr_engineering.client.gui.rune_edit.widget.ParameterWidget;
import np_mods.snr_engineering.spell.component.parameter.SpellParameter;
import np_mods.snr_engineering.spell.pattern.rune.RuneData;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public class RuneEditScreen extends Screen {

    private static final Identifier top = new Identifier(SnREngineering.MOD_ID, "textures/gui/runepage/top.png");
    private static final Identifier middle = new Identifier(SnREngineering.MOD_ID, "textures/gui/runepage/middle.png");
    private static final Identifier bottom = new Identifier(SnREngineering.MOD_ID, "textures/gui/runepage/bottom.png");

    private static final int
            WIDTH = 99, TOP_HEIGHT = 27, BOTTOM_HEIGHT = 24, BOTTOM_OVERLAP = 10,
            RUNE_X = 6, RUNE_Y = 4, RUNE_SIZE = 16,
            TEXT_X = 29, TEXT_Y = 14, TEXT_WIDTH = 47, TEXT_HEIGHT = 8;

    private final PatternEditScreen parent;
    private final RuneData runeData;

    private float scaleFactor;
    private int pixelCoeff;
    private int width, height, x, y;

    public RuneEditScreen(PatternEditScreen parent, RuneData runeData) {
        super(Text.empty());
        this.parent = parent;
        this.runeData = runeData;
    }

    @Override
    protected void init() {
        super.init();

        assert client != null;
        int screenWidth = client.getWindow().getWidth();
        int screenHeight = client.getWindow().getHeight();

        scaleFactor = (float) (1 / client.getWindow().getScaleFactor());

        int heightSum = TOP_HEIGHT + BOTTOM_HEIGHT - BOTTOM_OVERLAP;

        for (SpellParameter parameter : runeData.getRune().getComponent().getParameters()) {
            ParameterWidget widget = ParameterWidget.widgetFromParameter(parameter, 0, 0, 0, 0);
            if (widget == null) continue;
            heightSum += widget.getHeight();
        }

        pixelCoeff = Math.max(Math.min(screenWidth / WIDTH / 3, screenHeight / heightSum), 1);

        width = WIDTH * pixelCoeff;
        height = heightSum * pixelCoeff;
        x = (screenWidth - width) / 2;
        y = (screenHeight - height) / 2;

        int currentHeight = TOP_HEIGHT;
        for (SpellParameter parameter : runeData.getRune().getComponent().getParameters()) {
            ParameterWidget widget = ParameterWidget.widgetFromParameter(parameter, x, y + currentHeight * pixelCoeff, pixelCoeff, scaleFactor);
            if (widget == null) continue;

            widget.setTextRenderer(textRenderer);
            addDrawableChild(widget);
            currentHeight += widget.getHeight();
        }
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context);
        Matrix4f mul_matrix = new Matrix4f(
                new Vector4f(scaleFactor, 0, 0, 0),
                new Vector4f(0, scaleFactor, 0, 0),
                new Vector4f(0, 0, 1F, 0),
                new Vector4f(0, 0, 0, 1F)
        );
        MatrixStack stack = context.getMatrices();
        stack.push();
        stack.peek().getPositionMatrix().mul(mul_matrix);

        int topHeight = TOP_HEIGHT * pixelCoeff;
        int bottomHeight = BOTTOM_HEIGHT * pixelCoeff;
        int middleHeight = height - topHeight - bottomHeight;

        context.drawTexture(top, x, y, 0, 0, width, topHeight, width, topHeight);
        context.drawTexture(middle, x, y + topHeight, 0, 0, width, middleHeight, width, middleHeight);
        context.drawTexture(bottom, x, y + middleHeight + topHeight, 0, 0, width, bottomHeight, width, bottomHeight);

        GuiUtils.drawRune(
                runeData,
                context,
                x + RUNE_X * pixelCoeff,
                y + RUNE_Y * pixelCoeff,
                RUNE_SIZE * pixelCoeff
        );

        GuiUtils.drawTextInBox(
                context,
                textRenderer,
                runeData.getName(),
                x + TEXT_X * pixelCoeff,
                y + TEXT_Y * pixelCoeff,
                TEXT_WIDTH * pixelCoeff,
                TEXT_HEIGHT * pixelCoeff,
                0xCF8933,
                new GuiUtils.TextSettings()
        );

        stack.pop();
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public void close() {
        if (client != null) {
            client.setScreen(parent);
        }
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}