package np_mods.snr_engineering.client.gui.rune_edit.widget;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.client.gui.GuiUtils;
import np_mods.snr_engineering.spell.component.parameter.cases.NumberParameter;
import np_mods.snr_engineering.spell.component.parameter.SpellParameter;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public class NumberParameterWidget extends ParameterWidget{

    private static final Identifier BOX = new Identifier(SnREngineering.MOD_ID, "textures/gui/runepage/number/box.png");
    private static final Identifier MEASURE_LINE = new Identifier(SnREngineering.MOD_ID, "textures/gui/runepage/number/measure_line.png");
    private static final Identifier POINTER = new Identifier(SnREngineering.MOD_ID, "textures/gui/runepage/number/pointer.png");

    private final NumberParameter parameter;
    private String valueString;

    private final double minValue, maxValue;

    private static final int
            WIDTH = 99, HEIGHT = 26,
            BOX_X = 18, BOX_Y = 12, BOX_WIDTH = 20, BOX_HEIGHT = 12,
            LINE_X = 41, LINE_Y = 12, LINE_WIDTH = 45, LINE_HEIGHT = 12,
            POINTER_X = 41, POINTER_Y = 13, POINTER_WIDTH = 5, POINTER_HEIGHT = 10,
            NAME_X = 14, NAME_Y = 2, NAME_WIDTH = 74, NAME_HEIGHT = 7,
            VALUE_X = 20, VALUE_Y = 14, VALUE_WIDTH = 16, VALUE_HEIGHT = 8;


    private final int
            boxX, boxY,boxWidth, boxHeight,
            lineX, lineY,lineWidth, lineHeight,
            pointerX, pointerY,pointerWidth, pointerHeight,
            nameX, nameY, nameWidth, nameHeight,
            valueX, valueY, valueWidth, valueHeight;

    private final boolean integerStep;

    private boolean
            pointerMoving = false,
            valueInput = false;

    public NumberParameterWidget(SpellParameter parameter, int x, int y, int pixelCoeff, float scaleFactor) {
        super(x, y, WIDTH, HEIGHT, pixelCoeff, scaleFactor);
        this.parameter = (NumberParameter) parameter;

        boxX = x + BOX_X * pixelCoeff;
        boxY = y + BOX_Y * pixelCoeff;
        boxWidth = BOX_WIDTH * pixelCoeff;
        boxHeight = BOX_HEIGHT * pixelCoeff;

        lineX = x + LINE_X * pixelCoeff;
        lineY = y + LINE_Y * pixelCoeff;
        lineWidth = LINE_WIDTH * pixelCoeff;
        lineHeight = LINE_HEIGHT * pixelCoeff;

        pointerX = x + POINTER_X * pixelCoeff;
        pointerY = y + POINTER_Y * pixelCoeff;
        pointerWidth = POINTER_WIDTH * pixelCoeff;
        pointerHeight = POINTER_HEIGHT * pixelCoeff;

        nameX = x + NAME_X * pixelCoeff;
        nameY = y + NAME_Y * pixelCoeff;
        nameWidth = NAME_WIDTH * pixelCoeff;
        nameHeight = NAME_HEIGHT * pixelCoeff;

        valueX = x + VALUE_X * pixelCoeff;
        valueY = y + VALUE_Y * pixelCoeff;
        valueWidth = VALUE_WIDTH * pixelCoeff;
        valueHeight = VALUE_HEIGHT * pixelCoeff;

        minValue = this.parameter.getMinValue();
        maxValue = this.parameter.getMaxValue();

        integerStep = String.format("%.1f", this.parameter.getStep()).endsWith(",0");
        updateValueString();
    }

    private void updateValueString() {
        valueString = doubleToString(parameter.getValue());
    }

    private String doubleToString(double value) {
        String str = String.format("%.1f", value).replace(',', '.');
        if (integerStep)
            str = str.substring(0, str.length() - 2);
        return str;
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        Matrix4f mul_matrix = new Matrix4f(
                new Vector4f(scaleFactor, 0, 0, 0),
                new Vector4f(0, scaleFactor, 0, 0),
                new Vector4f(0, 0, 1F, 0),
                new Vector4f(0, 0, 0, 1F)
        );
        MatrixStack stack = context.getMatrices();
        stack.push();
        stack.peek().getPositionMatrix().mul(mul_matrix);

        context.drawTexture(BOX, boxX, boxY, 0, 0, boxWidth, boxHeight, boxWidth, boxHeight);

        context.drawTexture(MEASURE_LINE, lineX, lineY, 0, 0, lineWidth, lineHeight, lineWidth, lineHeight);

        double value = parameter.getValue();

        double pointerOffset = (value - minValue) / (maxValue - minValue) * (lineWidth - 5 * pixelCoeff);
        context.drawTexture(POINTER, (int) (pointerX + pointerOffset), pointerY, 0, 0, pointerWidth, pointerHeight, pointerWidth, pointerHeight);

        GuiUtils.drawTextInBox(context, textRenderer, parameter.getName(), nameX, nameY, nameWidth, nameHeight, 0xCF8933, new GuiUtils.TextSettings());

        GuiUtils.drawTextInBox(context, textRenderer, Text.literal(valueString), valueX, valueY, valueWidth, valueHeight, 0xCF8933, new GuiUtils.TextSettings());

        stack.pop();
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        valueInput = false;
        if (this.active && this.visible && this.isValidClickButton(button) && this.clicked(mouseX, mouseY)) {
            mouseX /= scaleFactor;
            mouseY /= scaleFactor;
            this.playDownSound(MinecraftClient.getInstance().getSoundManager());
            if (mouseX >= lineX && mouseX <= lineX + lineWidth && mouseY >= lineY && mouseY <= lineY + lineHeight) {
                pointerMoving = true;
            }
            if (mouseX >= boxX && mouseX <= boxX + boxWidth && mouseY >= boxY && mouseY <= boxY + boxHeight) {
                valueInput = true;
                valueString = "";
            }
            return true;
        }
        return false;
    }

    @Override
    public void onRelease(double mouseX, double mouseY) {
        super.onRelease(mouseX, mouseY);
        pointerMoving = false;
    }

    @Override
    protected void onDrag(double mouseX, double mouseY, double deltaX, double deltaY) {
        mouseX /= scaleFactor;
        mouseY /= scaleFactor;
        deltaX /= scaleFactor;
        deltaY /= scaleFactor;
        if (pointerMoving) {
            double x = mouseX + deltaX;
            if (x < lineX) {
                parameter.setValue(minValue);
            }
            else if (x > lineX + lineWidth) {
                parameter.setValue(maxValue);
            }
            else {
                parameter.setValue((x - lineX) / lineWidth * (maxValue - minValue) + minValue);
            }
            updateValueString();
        }
        super.onDrag(mouseX, mouseY, deltaX, deltaY);
    }

    @Override
    public boolean charTyped(char chr, int modifiers) {
        if (valueInput) {
            String test = valueString + chr;
            try {
                double value = Double.parseDouble(test);
                valueString = test;
                parameter.setValue(value);
                if (doubleToString(value).equals(valueString)) {
                    updateValueString();
                }
            } catch (Exception ignored) {}
        }
        return super.charTyped(chr, modifiers);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (valueInput) {
            if (keyCode == 259) {
                if (!valueString.isEmpty()) {
                    valueString = valueString.substring(0, valueString.length() - 1);
                }
            }
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }
}
