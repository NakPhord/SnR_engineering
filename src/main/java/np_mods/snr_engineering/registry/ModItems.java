package np_mods.snr_engineering.registry;

import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.item.SpellBook;
import np_mods.snr_engineering.item.VenusDenua;

public class ModItems {
    public static final TestMaterial testMaterial = new TestMaterial();

    public static final RegistryKey<ItemGroup> SNR_GROUP_KEY = RegistryKey.of(Registries.ITEM_GROUP.getKey(), new Identifier(SnREngineering.MOD_ID, "snr_engineering"));
    public static final ItemGroup SNR_GROUP = FabricItemGroup.builder()
            .icon(() -> new ItemStack(ModItems.VENUS_DENUA))
            .displayName(Text.translatable("itemGroup.snr_engineering"))
            .build();

    public static final Item VENUS_DENUA = register(
            new VenusDenua(testMaterial, 15, 1.6f, new FabricItemSettings()),
            "venus_denua"
    );
    public static final Item SPELL_BOOK = register(
            new SpellBook(new FabricItemSettings().maxCount(1)),
            "spell_book"
    );

    public static void initialize() {
        Registry.register(Registries.ITEM_GROUP, SNR_GROUP_KEY, SNR_GROUP);
        ItemGroupEvents.modifyEntriesEvent(SNR_GROUP_KEY).register(itemGroup -> {
            itemGroup.add(ModItems.VENUS_DENUA);
            itemGroup.add(ModItems.SPELL_BOOK);
        });
    }

    public static Item register(Item item, String id) {
        Identifier itemID = new Identifier(SnREngineering.MOD_ID, id);

        return Registry.register(Registries.ITEM, itemID, item);
    }
}
