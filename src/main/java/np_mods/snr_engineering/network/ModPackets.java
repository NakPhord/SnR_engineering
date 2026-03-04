package np_mods.snr_engineering.network;

import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;

public class ModPackets {
    public static final Identifier MANA_CHANGE_ID = new Identifier(SnREngineering.MOD_ID, "mana_change");
    public static final Identifier MANA_SYNC_ID = new Identifier(SnREngineering.MOD_ID, "mana_sync");
    public static final Identifier RUNES_SYNC_ID = new Identifier(SnREngineering.MOD_ID, "runes_sync");
    public static final Identifier ITEM_SYNC_ID = new Identifier(SnREngineering.MOD_ID, "item_sync");
    public static final Identifier OPEN_RUNE_GRID_ID = new Identifier(SnREngineering.MOD_ID, "open_rune_grid");
}
