package np_mods.snr_engineering.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import np_mods.snr_engineering.client.gui.rune_edit.widget.BooleanParameterWidget;
import np_mods.snr_engineering.client.gui.rune_edit.widget.NumberParameterWidget;
import np_mods.snr_engineering.client.gui.rune_edit.widget.ParameterWidget;
import np_mods.snr_engineering.network.ModPackets;
import np_mods.snr_engineering.network.S2C.*;
import np_mods.snr_engineering.spell.component.parameter.cases.BooleanParameter;
import np_mods.snr_engineering.spell.component.parameter.cases.NumberParameter;

public class SnREngineeringClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        registerS2CPackets();
        registerParamsWidgets();
    }

    private static void registerS2CPackets() {
        ClientPlayNetworking.registerGlobalReceiver(ModPackets.SYNC_MACRO, SyncMacroRuneS2CPacket::receive);
        ClientPlayNetworking.registerGlobalReceiver(ModPackets.OPEN_PATTERN_EDIT_SCREEN, OpenPatternEditScreenS2CPacket::receive);
        ClientPlayNetworking.registerGlobalReceiver(ModPackets.OPEN_MACRO_EDIT_SCREEN, OpenMacroEditScreenS2CPacket::receive);
    }

    private static void registerParamsWidgets() {
        ParameterWidget.registryWidget(BooleanParameter.class, BooleanParameterWidget.class);
        ParameterWidget.registryWidget(NumberParameter.class, NumberParameterWidget.class);
    }
}
