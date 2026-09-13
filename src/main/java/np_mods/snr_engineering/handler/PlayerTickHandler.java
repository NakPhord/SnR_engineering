package np_mods.snr_engineering.handler;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import np_mods.snr_engineering.data.ManaData;
import np_mods.snr_engineering.registry.CardinalComponents;
import np_mods.snr_engineering.registry.ModAttributes;

public class PlayerTickHandler implements ServerTickEvents.StartTick {

    private static final int TICKS_IN_SECOND = 20;

    @Override
    public void onStartTick(MinecraftServer server) {
        if (server.getTicks() % TICKS_IN_SECOND != 0)
            return;

        for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {
            if (CardinalComponents.MANA_REGENERATION_DELAY.get(player).getValue() <= 0) {
                new ManaData(player).restoreMana(ModAttributes.getOrDefault(player, ModAttributes.GENERIC_MANA_REGENERATION, 0));
            } else {
                CardinalComponents.MANA_REGENERATION_DELAY.get(player).decrement();
            }
        }
    }
}
