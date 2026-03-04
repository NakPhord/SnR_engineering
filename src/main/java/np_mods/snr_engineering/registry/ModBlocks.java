package np_mods.snr_engineering.registry;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.block.RuneTableBlock;

public class ModBlocks {

    public static final Block
            RUNE_TABLE = register(
                    new RuneTableBlock(AbstractBlock.Settings.create().hardness(5)),
            "rune_table",
            true);

    public static Block register(Block block, String name, boolean shouldRegisterItem) {
        Identifier id = new Identifier(SnREngineering.MOD_ID, name);

        if (shouldRegisterItem) {
            BlockItem blockItem = new BlockItem(block, new Item.Settings());
            Registry.register(Registries.ITEM, id, blockItem);
        }

        return Registry.register(Registries.BLOCK, id, block);
    }

    public static void initialize() {
        ItemGroupEvents.modifyEntriesEvent(ModItems.SNR_GROUP_KEY).register(
                itemGroup -> itemGroup.add(ModBlocks.RUNE_TABLE.asItem()));
    }

}
