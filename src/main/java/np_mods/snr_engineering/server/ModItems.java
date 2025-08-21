package np_mods.snr_engineering.server;

import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.server.item.VenusDenua;

public class ModItems {
    public static final TestMaterial testMaterial = new TestMaterial();

    public static final Item VENUS_DENUA = register(
            new VenusDenua(testMaterial, 15, 1.6f, new FabricItemSettings()),
            "venus_denua"
    );

    public static void initialize() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT)
                .register((itemGroup) -> itemGroup.add(ModItems.VENUS_DENUA));
    }

    public static Item register(Item item, String id) {
        Identifier itemID = new Identifier(SnREngineering.MOD_ID, id);

        Item registeredItem = Registry.register(Registries.ITEM, itemID, item);

        return registeredItem;
    }
}
