package np_mods.snr_engineering.item;

import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.minecraft.client.item.TooltipContext;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class ManaconductiveItem extends Item {

    public ManaconductiveItem() {
        super(new FabricItemSettings().maxCount(1));
    }

    @Override
    public void appendTooltip(ItemStack stack, @Nullable World world, List<Text> tooltip, TooltipContext context) {
        MutableText text = Text.translatable("item_desc.snr_engineering.manaconductive");
        text.setStyle(text.getStyle().withColor(0x8f54a1));
        tooltip.add(text);
        super.appendTooltip(stack, world, tooltip, context);
    }
}
