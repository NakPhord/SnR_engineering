package np_mods.snr_engineering.client.gui.rune_edit.widget;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.client.gui.GuiUtils;
import np_mods.snr_engineering.spell.component.parameter.cases.NumberParameter;
import np_mods.snr_engineering.spell.component.parameter.SpellParameter;

public class NumberParameterWidget extends ParameterWidget{

    private static final Identifier box = new Identifier(SnREngineering.MOD_ID, "textures/gui/runepage/number/number_parameter_box.png");
    private static final Identifier measure_line = new Identifier(SnREngineering.MOD_ID, "textures/gui/runepage/number/number_parameter_measure_line.png");
    private static final Identifier pointer = new Identifier(SnREngineering.MOD_ID, "textures/gui/runepage/number/number_parameter_pointer.png");

    private final NumberParameter parameter;
    private String valueString;

    private final double minValue, maxValue;

    private final int
            boxWidth, boxHeight, boxX, boxY,
            lineWidth, lineHeight, lineX, lineY,
            pointerWidth, pointerHeight, pointerX, pointerY,
            nameWidth, nameHeight, nameX, nameY,
            valueWidth, valueHeight, valueX, valueY;

    private final boolean integerStep;

    private boolean
            pointerMoving = false,
            valueInput = false;

    public NumberParameterWidget(SpellParameter parameter, int x, int y, double pixelCoeff) {
        super(x, y, pixelCoeff, 77, 24);
        this.parameter = (NumberParameter) parameter;

        boxWidth = (int) (pixelCoeff * 16);
        boxHeight = (int) (pixelCoeff * 10);
        boxX = (int) (getX() + 8 * pixelCoeff);
        boxY = (int) (getY() + 1 * pixelCoeff);

        lineWidth = (int) (pixelCoeff * 41);
        lineHeight = (int) (pixelCoeff * 8);
        lineX = (int) (getX() + 28 * pixelCoeff);
        lineY = (int) (getY() + 2 * pixelCoeff);

        pointerWidth = (int) (pixelCoeff * 5);
        pointerHeight = (int) (pixelCoeff * 10);
        pointerX = (int) (getX() + 26 * pixelCoeff);
        pointerY = (int) (getY() + 1 * pixelCoeff);

        nameWidth = (int) (pixelCoeff * 61);
        nameHeight = (int) (pixelCoeff * 7);
        nameX = (int) Math.round(getX() + 8 * pixelCoeff);
        nameY = (int) Math.round(getY() + 13 * pixelCoeff);

        valueWidth = (int) (pixelCoeff * 11);
        valueHeight = (int) (pixelCoeff * 6);
        valueX = (int) Math.round(getX() + 10 * pixelCoeff);
        valueY = (int) Math.round(getY() + 3 * pixelCoeff);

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
        super.render(context, mouseX, mouseY, delta);
        context.drawTexture(box, boxX, boxY, 0, 0, boxWidth, boxHeight, boxWidth, boxHeight);

        context.drawTexture(measure_line, lineX, lineY, 0, 0, lineWidth, lineHeight, lineWidth, lineHeight);

        double value = parameter.getValue();

        double pointerOffset = (value - minValue) / (maxValue - minValue) * (lineWidth - pixelCoeff);
        context.drawTexture(pointer, (int) (pointerX + pointerOffset), pointerY, 0, 0, pointerWidth, pointerHeight, pointerWidth, pointerHeight);

        GuiUtils.drawTextInBox(context, textRenderer, parameter.getName(), nameX, nameY, nameWidth, nameHeight, 0x591800, new GuiUtils.TextSettings());

        GuiUtils.drawTextInBox(context, textRenderer, Text.literal(valueString), valueX, valueY, valueWidth, valueHeight, 0x591800, new GuiUtils.TextSettings());
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        valueInput = false;
        if (this.active && this.visible && this.isValidClickButton(button) && this.clicked(mouseX, mouseY)) {
            this.playDownSound(MinecraftClient.getInstance().getSoundManager());
            double pointerShift = 4 * pixelCoeff;
            if (mouseX >= lineX - pointerShift && mouseX <= lineX + lineWidth + pointerShift && mouseY >= lineY && mouseY <= lineY + lineHeight) {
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
