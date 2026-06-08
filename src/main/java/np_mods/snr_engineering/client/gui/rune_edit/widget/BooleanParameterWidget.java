package np_mods.snr_engineering.client.gui.rune_edit.widget;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.client.gui.GuiUtils;
import np_mods.snr_engineering.spell.component.parameter.cases.BooleanParameter;
import np_mods.snr_engineering.spell.component.parameter.SpellParameter;

public class BooleanParameterWidget extends ParameterWidget{
    private static final Identifier box = new Identifier(SnREngineering.MOD_ID, "textures/gui/runepage/boolean/boolean_parameter_box.png");
    private static final Identifier checkmark = new Identifier(SnREngineering.MOD_ID, "textures/gui/runepage/boolean/boolean_parameter_checkmark.png");

    private final BooleanParameter parameter;

    public BooleanParameterWidget(SpellParameter parameter, int x, int y, double pixelCoeff) {
        super(x, y, pixelCoeff, 77, 12);
        this.parameter = (BooleanParameter) parameter;
    }

    @Override
    protected void renderButton(DrawContext context, int mouseX, int mouseY, float delta) {
        super.renderButton(context, mouseX, mouseY, delta);
        int boxSize = (int) (pixelCoeff * 10);
        context.drawTexture(box, (int) (getX() + 8 * pixelCoeff), (int) (getY() + 1 * pixelCoeff), 0, 0, boxSize, boxSize, boxSize, boxSize);

        if (parameter.getValue()) {
            int checkmarkSize = (int) (pixelCoeff * 10);
            context.drawTexture(checkmark, (int) (getX() + 9 * pixelCoeff), (int) (getY() + 0 * pixelCoeff), 0, 0, checkmarkSize, checkmarkSize, checkmarkSize, checkmarkSize);
        }

        GuiUtils.drawTextInBox(context, textRenderer, parameter.getName(), (int) (getX() + 21 * pixelCoeff), (int) (getY() + 1 * pixelCoeff), (int) (49 * pixelCoeff), (int) (10 * pixelCoeff), 0x591800, new GuiUtils.TextSettings());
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
