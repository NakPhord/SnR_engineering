package np_mods.snr_engineering.item;

import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterial;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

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
}
