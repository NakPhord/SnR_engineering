package np_mods.snr_engineering.server;

import net.fabricmc.api.ModInitializer;

public class SnREngineering implements ModInitializer {
    public static final String MOD_ID = "snr_engineering";

    @Override
    public void onInitialize() {
        ModItems.initialize();
    }
}
