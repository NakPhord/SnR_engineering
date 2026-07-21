package np_mods.snr_engineering.client.gui.rune_edit.widget;

import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.text.Text;
import np_mods.snr_engineering.spell.component.parameter.SpellParameter;

import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;

public class ParameterWidget extends ClickableWidget {
    private static final Map<Class<? extends SpellParameter>, Class<? extends ParameterWidget>> widgetMap = new HashMap<>();

    protected int x, y, width, height;
    protected int pixelCoeff;
    protected float scaleFactor;
    protected TextRenderer textRenderer;

    public ParameterWidget(int x, int y, int width, int height, int pixelCoeff, float scaleFactor) {
        super((int) (x * scaleFactor), (int) (y * scaleFactor), (int) (width * pixelCoeff * scaleFactor), (int) (height * pixelCoeff * scaleFactor), Text.empty());
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.pixelCoeff = pixelCoeff;
        this.scaleFactor = scaleFactor;
    }

    public void setTextRenderer(TextRenderer textRenderer) {
        this.textRenderer = textRenderer;
    }

    public int getHeight() {
        return height;
    }

    @Override
    protected void renderButton(DrawContext context, int mouseX, int mouseY, float delta) {

    }

    @Override
    protected void appendClickableNarrations(NarrationMessageBuilder builder) {

    }

    public static void registryWidget(Class<? extends SpellParameter> parameter, Class<? extends ParameterWidget> widget) {
        widgetMap.put(parameter, widget);
    }

    public static ParameterWidget widgetFromParameter(SpellParameter parameter, int x, int y, int pixelCoeff, float scaleFactor) {
        Class<? extends ParameterWidget> parameterWidgetClass = widgetMap.get(parameter.getClass());
        if (parameterWidgetClass == null)
            return null;
        try {
            return  parameterWidgetClass
                    .getConstructor(SpellParameter.class, int.class, int.class, int.class, float.class)
                    .newInstance(parameter, x, y, pixelCoeff, scaleFactor);
        } catch (NoSuchMethodException | InstantiationException | IllegalAccessException | InvocationTargetException e) {
            System.out.println("Exception! " + e + "\nCannot get WidgetParameter from " + parameter.getClass().getSimpleName());
            return null;
        }
    }
}
