package np_mods.snr_engineering.registry;

import net.fabricmc.fabric.api.loot.v2.LootTableEvents;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.LootTables;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.provider.number.BinomialLootNumberProvider;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;

import java.util.List;

public class ModLootTables {

    public static void initialize() {
        LootTableEvents.MODIFY.register((resourceManager, lootManager, id, tableBuilder, source) -> {
            if (source.isBuiltin() && LootTables.ABANDONED_MINESHAFT_CHEST.equals(id)) {
                LootPool.Builder poolBuilder = LootPool.builder().
                        rolls(BinomialLootNumberProvider.create(1, 0.3F)).
                        with(ItemEntry.builder(ModItems.INLAY_TEMPLATE));
                tableBuilder.pool(poolBuilder);
            }
            if (source.isBuiltin() && LootTables.NETHER_BRIDGE_CHEST.equals(id)) {
                LootPool.Builder poolBuilder = LootPool.builder().
                        rolls(BinomialLootNumberProvider.create(1, 0.3F)).
                        with(ItemEntry.builder(ModItems.WATER_MANASTONE));
                tableBuilder.pool(poolBuilder);
            }
            if (source.isBuiltin() && List.of(LootTables.UNDERWATER_RUIN_BIG_CHEST, LootTables.UNDERWATER_RUIN_SMALL_CHEST).contains(id)) {
                LootPool.Builder poolBuilder = LootPool.builder().
                        rolls(BinomialLootNumberProvider.create(1, 0.3F)).
                        with(ItemEntry.builder(ModItems.AIR_MANASTONE));
                tableBuilder.pool(poolBuilder);
            }
            if (source.isBuiltin() && LootTables.BURIED_TREASURE_CHEST.equals(id)) {
                LootPool.Builder poolBuilder = LootPool.builder().
                        rolls(ConstantLootNumberProvider.create(1F)).
                        with(ItemEntry.builder(ModItems.EARTH_MANASTONE));
                tableBuilder.pool(poolBuilder);
            }
            if (source.isBuiltin() && List.of(LootTables.SIMPLE_DUNGEON_CHEST, LootTables.ANCIENT_CITY_CHEST).contains(id)) {
                LootPool.Builder poolBuilder = LootPool.builder().
                        rolls(BinomialLootNumberProvider.create(1, 0.3F)).
                        with(ItemEntry.builder(ModItems.FIRE_MANASTONE));
                tableBuilder.pool(poolBuilder);
            }
        });
    }
}
