package np_mods.snr_engineering.item;

import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.minecraft.client.item.TooltipContext;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterial;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class VenusDenua extends SwordItem implements SpellCastable{

    public VenusDenua(ToolMaterial toolMaterial) {
        super(toolMaterial, 15, 1.6f, new FabricItemSettings());
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack itemStack = user.getStackInHand(hand);
        if (world.isClient)
            return TypedActionResult.pass(itemStack);

        castSpell(user, hand);

        return TypedActionResult.success(itemStack);
    }

    @Override
    public void appendTooltip(ItemStack stack, @Nullable World world, List<Text> tooltip, TooltipContext context) {
        MutableText text = Text.translatable("item_desc.snr_engineering.spell_castable");
        text.setStyle(text.getStyle().withColor(0x8f54a1));
        tooltip.add(text);
        super.appendTooltip(stack, world, tooltip, context);
    }
}
