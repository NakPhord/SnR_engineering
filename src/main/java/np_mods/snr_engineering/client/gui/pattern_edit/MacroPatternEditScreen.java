package np_mods.snr_engineering.client.gui.pattern_edit;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.client.gui.macro.MacroEditScreen;
import np_mods.snr_engineering.client.gui.macro.MacroState;
import np_mods.snr_engineering.registry.CardinalComponents;
import np_mods.snr_engineering.spell.pattern.SpellPattern;
import np_mods.snr_engineering.registry.internal.RuneTypes;

import java.util.HashSet;
import java.util.Set;

public class MacroPatternEditScreen extends PatternEditScreen {
    private static MacroState state;
    private Screen parentScreen = null;

    public MacroPatternEditScreen(ClientPlayerEntity player, SpellPattern pattern) {
        super(player, pattern);
        state = new MacroState();
    }
    public MacroPatternEditScreen(Screen parentScreen, ClientPlayerEntity player, long id) {
        super(player, (SpellPattern) RuneTypes.getRuneData(new Identifier(SnREngineering.MOD_ID, String.valueOf(id))).getRune().getComponent());
        this.parentScreen = parentScreen;
        state = new MacroState(id);
    }

    @Override
    protected Set<Identifier> getAvailableRunes(ClientPlayerEntity player) {
        Set<Identifier> identifiers = CardinalComponents.OPENED_RUNES.get(player).getOpenedRunes();
        Set<Identifier> availableIdentifiers = new HashSet<>();
        identifiers.stream().filter(i -> !RuneTypes.getRuneData(i).getTab().equals(RuneTypes.MACRO_TAB_IDENTIFIER)).forEach(availableIdentifiers::add);
        return availableIdentifiers;
    }

    @Override
    public void close() {
        assert client != null;
        state.setPattern(pattern);
        client.setScreen(new MacroEditScreen(parentScreen, state));
    }
}

