package np_mods.snr_engineering.item;

import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.registry.CardinalComponents;

import java.util.HashSet;
import java.util.Set;

public class RuneItem extends Item {
    private final Set<Identifier> runesIds;

    public RuneItem(Set<Identifier> runesIds) {
        super(new FabricItemSettings().maxCount(1));
        this.runesIds = runesIds;
    }
    public RuneItem(String... ids) {
        super(new FabricItemSettings().maxCount(1));
        runesIds = new HashSet<>();
        for (String id : ids) {
            runesIds.add(new Identifier(SnREngineering.MOD_ID, id));
        }
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack itemStack = user.getStackInHand(hand);
        if (world.isClient)
            return TypedActionResult.pass(itemStack);

        CardinalComponents.OPENED_RUNES.get(user).addRunes(runesIds, (ServerPlayerEntity) user);
        itemStack.decrement(1);

        return TypedActionResult.success(null);
    }
}
