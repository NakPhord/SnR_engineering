package np_mods.snr_engineering.server;

import net.fabricmc.api.ModInitializer;
import np_mods.snr_engineering.util.rune.RuneTable;

public class SnREngineering implements ModInitializer {
    public static final String MOD_ID = "snr_engineering";

    @Override
    public void onInitialize() {
        ModItems.initialize();
    }
}
