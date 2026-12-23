package np_mods.snr_engineering.client.gui.pattern_edit;

import net.minecraft.util.Identifier;
import np_mods.snr_engineering.spell.pattern.rune.RuneData;
import np_mods.snr_engineering.registry.internal.RuneTypes;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

public class PatternEditScreenState {
    private final HashMap<Identifier, List<Identifier>> runesInTabs = new HashMap<>();
    private final List<Identifier> tabs = new ArrayList<>();

    private Identifier selectedRune, selectedTab;

    public PatternEditScreenState(Set<Identifier> runesId) {
        for (Identifier runeId : runesId) {
            RuneData rune = RuneTypes.getRuneData(runeId);
            Identifier tab = rune.getTab();

            List<Identifier> runesInTab = runesInTabs.getOrDefault(tab, new ArrayList<>());
            runesInTab.add(rune.getIdentifier());
            runesInTabs.put(tab, runesInTab);
        }
        tabs.addAll(runesInTabs.keySet());

        tabs.sort(RuneTypes.getTabsOrder());
        runesInTabs.forEach((tab, runes) -> runes.sort(RuneTypes.getRunesOrderInTab(tab)));

        if (tabs.isEmpty()) throw new RuntimeException("Player has no runes, which should be impossible!");

        selectedTab = tabs.get(0);
        selectedRune = null;
    }

    public List<Identifier> getRunesInSelectedTab() {
        return runesInTabs.get(selectedTab);
    }
    public int getTabsAmount() {
        return tabs.size();
    }
    public Identifier getFirstRuneInTab(int tabIndex) {
        if (tabIndex >= tabs.size() || tabIndex < 0)
            return RuneTypes.EMPTY_DATA.getIdentifier();
        return runesInTabs.get(tabs.get(tabIndex)).get(0);
    }
    public void setSelectedTab(int tabIndex) {
        if (tabIndex < tabs.size() && tabIndex >= 0)
            selectedTab = tabs.get(tabIndex);
    }

    public Identifier getSelectedRune() {
        return selectedRune;
    }
    public void setSelectedRune(Identifier selectedRune) {
        this.selectedRune = selectedRune;
    }
    public void unselectRune() {
        selectedRune = null;
    }
}
