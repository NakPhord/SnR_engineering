package np_mods.snr_engineering.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import np_mods.snr_engineering.client.gui.rune_edit.widget.BooleanParameterWidget;
import np_mods.snr_engineering.client.gui.rune_edit.widget.NumberParameterWidget;
import np_mods.snr_engineering.client.gui.rune_edit.widget.ParameterWidget;
import np_mods.snr_engineering.network.ModPackets;
import np_mods.snr_engineering.network.S2C.ItemSyncS2CPacket;
import np_mods.snr_engineering.network.S2C.ManaSyncS2CPacket;
import np_mods.snr_engineering.network.S2C.OpenRuneGridS2CPacket;
import np_mods.snr_engineering.network.S2C.RunesSyncS2CPacket;
import np_mods.snr_engineering.spell.component.parameter.cases.BooleanParameter;
import np_mods.snr_engineering.spell.component.parameter.cases.NumberParameter;

public class SnREngineeringClient implements ClientModInitializer {
    //private static KeyBinding keyBinding;

    @Override
    public void onInitializeClient() {
        /*keyBinding = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "controls.open_spell_grid",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_R,
                "SnR Engineering"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (keyBinding.wasPressed()) {
                if (client.player != null && client.player.getMainHandStack().getItem() instanceof SpellCastable) {
                    client.setScreen(new GridScreen(SpellPattern.getSpellPatternFromNBT(client.player.getMainHandStack())));
                }
            }
        });*/

        registerS2CPackets();
        registerParamsWidgets();
    }

    public static void registerS2CPackets() {
        ClientPlayNetworking.registerGlobalReceiver(ModPackets.RUNES_SYNC_ID, RunesSyncS2CPacket::receive);
        ClientPlayNetworking.registerGlobalReceiver(ModPackets.MANA_SYNC_ID, ManaSyncS2CPacket::receive);
        ClientPlayNetworking.registerGlobalReceiver(ModPackets.ITEM_SYNC_ID, ItemSyncS2CPacket::receive);
        ClientPlayNetworking.registerGlobalReceiver(ModPackets.OPEN_RUNE_GRID_ID, OpenRuneGridS2CPacket::receive);
    }

    public static void registerParamsWidgets() {
        ParameterWidget.registryWidget(BooleanParameter.class, BooleanParameterWidget.class);
        ParameterWidget.registryWidget(NumberParameter.class, NumberParameterWidget.class);
    }
}
