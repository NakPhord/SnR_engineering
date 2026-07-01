package np_mods.snr_engineering.client.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.client.gui.GuiUtils;
import np_mods.snr_engineering.data.ManaData;

import java.util.List;

public class ModHud {

    private static final Identifier MANA_BAR = new Identifier(SnREngineering.MOD_ID, "textures/hud/mana_bar.png");
    private static final Identifier MANA_LINE = new Identifier(SnREngineering.MOD_ID, "textures/hud/mana_line.png");

    private static final int BAR_PIXEL_WIDTH = 83, BAR_PIXEL_HEIGHT = 20;

    private static boolean showManaAmount = false;

    public static void setShowManaAmount(boolean showManaAmount) {
        ModHud.showManaAmount = showManaAmount;
    }

    public void onHudRender(DrawContext drawContext, TextRenderer textRenderer) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null)
            return;

        int offset = (int) (MinecraftClient.getInstance().getWindow().getScaledHeight() * 0.04);

        int barHeight = (offset / 10 + 1) * BAR_PIXEL_HEIGHT;
        double pixelCoeff = (double) barHeight / BAR_PIXEL_HEIGHT;
        int barWidth =  (int) (pixelCoeff * BAR_PIXEL_WIDTH);

        int rectX = offset + (int) (pixelCoeff * 22);
        int rectY = offset + (int) (pixelCoeff * 5);

        int maxRectWidth = (int) (pixelCoeff * 58);
        int rectHeight = (int) (pixelCoeff * 7);

        ManaData data = new ManaData(client.player);
        int rectWidth = (int) Math.round(maxRectWidth * data.getAllManaPercentage());

        drawContext.drawTexture(MANA_LINE, rectX, rectY, 0, 0, rectWidth, rectHeight, maxRectWidth, rectHeight);

        List<ManaData.ManaTypeInfo> manaTypeInfos = data.getNotZeroManaTypes();
        double percentageSum = 0;
        int startEdge = rectX;
        for (ManaData.ManaTypeInfo manaTypeInfo : manaTypeInfos) {
            percentageSum += manaTypeInfo.percentage();
            int endEdge = rectX + (int) Math.round(percentageSum * maxRectWidth);
            drawContext.fill(startEdge, rectY, endEdge, rectY + rectHeight, manaTypeInfo.element().getColor());
            startEdge = endEdge;
        }

        drawContext.drawTexture(MANA_BAR, offset, offset, 0, 0, barWidth, barHeight, barWidth, barHeight);

        if (showManaAmount) {
            int additionalInfoOffset = (int) (pixelCoeff * 2);
            int elementIconSize = (int) (pixelCoeff * 7);

            int curAdditionalInfoOffset = offset + barHeight + additionalInfoOffset;

            for (ManaData.ManaTypeInfo manaTypeInfo : manaTypeInfos) {
                Identifier elementIcon = new Identifier(SnREngineering.MOD_ID, "textures/hud/element/" + manaTypeInfo.element().getId() + ".png");
                drawContext.drawTexture(elementIcon, offset, curAdditionalInfoOffset, 0, 0, elementIconSize, elementIconSize, elementIconSize, elementIconSize);
                GuiUtils.drawTextInBox(
                        drawContext,
                        textRenderer,
                        Text.literal(String.format("%.1f", manaTypeInfo.manaType().getMana())),
                        offset + elementIconSize + (int) (pixelCoeff * 2),
                        curAdditionalInfoOffset + (int) pixelCoeff,
                        barWidth,
                        elementIconSize - (int) (pixelCoeff * 2),
                        manaTypeInfo.element().getColorWithoutOpacity(),
                        new GuiUtils.TextSettings().shiftToLeft().addOutline(manaTypeInfo.element().getOutlineColor())
                );

                curAdditionalInfoOffset += elementIconSize + additionalInfoOffset;
            }
        }
    }
}
