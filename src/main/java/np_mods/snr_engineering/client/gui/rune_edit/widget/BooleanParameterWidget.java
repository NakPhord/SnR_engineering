package np_mods.snr_engineering.client.gui.rune_edit.widget;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.client.gui.GuiUtils;
import np_mods.snr_engineering.spell.component.parameter.cases.BooleanParameter;
import np_mods.snr_engineering.spell.component.parameter.SpellParameter;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public class BooleanParameterWidget extends ParameterWidget{
    private static final Identifier box = new Identifier(SnREngineering.MOD_ID, "textures/gui/runepage/boolean/box.png");
    private static final Identifier checkmark = new Identifier(SnREngineering.MOD_ID, "textures/gui/runepage/boolean/checkmark.png");

    private static final int
            WIDTH = 99, HEIGHT = 15,
            BOX_X = 18, BOX_Y = 2, BOX_SIZE = 11,
            CHECKMARK_X = 19, CHECKMARK_Y = 3, CHECKMARK_SIZE = 9,
            TEXT_X = 31, TEXT_Y = 3, TEXT_WIDTH = 57, TEXT_HEIGHT = 9;

    private final BooleanParameter parameter;

    public BooleanParameterWidget(SpellParameter parameter, int x, int y, int pixelCoeff, float scaleFactor) {
        super(x, y, WIDTH, HEIGHT, pixelCoeff, scaleFactor);
        this.parameter = (BooleanParameter) parameter;
    }

    @Override
    protected void renderButton(DrawContext context, int mouseX, int mouseY, float delta) {
        Matrix4f mul_matrix = new Matrix4f(
                new Vector4f(scaleFactor, 0, 0, 0),
                new Vector4f(0, scaleFactor, 0, 0),
                new Vector4f(0, 0, 1F, 0),
                new Vector4f(0, 0, 0, 1F)
        );
        MatrixStack stack = context.getMatrices();
        stack.push();
        stack.peek().getPositionMatrix().mul(mul_matrix);

        int boxSize = BOX_SIZE * pixelCoeff;
        context.drawTexture(box, x + BOX_X * pixelCoeff, y + BOX_Y * pixelCoeff, 0, 0, boxSize, boxSize, boxSize, boxSize);

        if (parameter.getValue()) {
            int checkmarkSize = CHECKMARK_SIZE * pixelCoeff;
            context.drawTexture(checkmark, x + CHECKMARK_X * pixelCoeff, y + CHECKMARK_Y * pixelCoeff, 0, 0, checkmarkSize, checkmarkSize, checkmarkSize, checkmarkSize);
        }

        GuiUtils.drawTextInBox(context, textRenderer, parameter.getName(), x + TEXT_X * pixelCoeff, y + TEXT_Y * pixelCoeff, TEXT_WIDTH * pixelCoeff, TEXT_HEIGHT * pixelCoeff, 0xCF8933, new GuiUtils.TextSettings());

        stack.pop();
        super.renderButton(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public void onClick(double mouseX, double mouseY) {
        parameter.setValue(!parameter.getValue());
        super.onClick(mouseX, mouseY);
    }
}
