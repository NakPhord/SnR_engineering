package np_mods.snr_engineering.registry;

import net.fabricmc.fabric.api.object.builder.v1.trade.TradeOfferHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.village.TradeOffer;
import net.minecraft.village.VillagerProfession;
import vazkii.patchouli.common.item.PatchouliItems;

public class ModTrades {

    public static void initialize() {
        ItemStack bookStack = new ItemStack(PatchouliItems.BOOK);
        NbtCompound compound = new NbtCompound();
        compound.putString("patchouli:book", "snr_engineering:magic_basics");
        bookStack.setNbt(compound);

        TradeOfferHelper.registerVillagerOffers(VillagerProfession.LIBRARIAN, 1, factories -> factories.add((entity, random) -> new TradeOffer(
                new ItemStack(Items.EMERALD, 10),
                bookStack,
                3,
                8,
                0.1f
        )));
    }
}
