package np_mods.snr_engineering.event;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import np_mods.snr_engineering.data.EntityDataSaver;
import np_mods.snr_engineering.data.mana.ManaData;
import np_mods.snr_engineering.data.OpenedRunesData;

public class PlayerTickHandler implements ServerTickEvents.StartTick {

    private static final int TICKS_IN_SECOND = 20;

    @Override
    public void onStartTick(MinecraftServer server) {
        if (server.getTicks() % TICKS_IN_SECOND != 0)
            return;

        for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {
            new ManaData((EntityDataSaver) player).restoreMana(100);
            OpenedRunesData.sync(player);
        }
    }
}
