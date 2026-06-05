package np_mods.snr_engineering.client.gui.pattern_edit;

import net.minecraft.util.Identifier;
import np_mods.snr_engineering.spell.pattern.rune.RuneData;
import np_mods.snr_engineering.spell.pattern.rune.Runes;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

public class PatternEditScreenState {
    private final HashMap<Identifier, List<Identifier>> runesInTabs = new HashMap<>();
    private final ArrayList<Identifier> tabs = new ArrayList<>();

    private Identifier selectedRune, selectedTab;

    public PatternEditScreenState(Set<Identifier> runesId) {
        for (Identifier runeId : runesId) {
            RuneData rune = Runes.getRuneData(runeId);
            Identifier tab = rune.getTab();

            if (runesInTabs.containsKey(tab))
                runesInTabs.get(tab).add(rune.getIdentifier());
            else
                runesInTabs.put(tab, new ArrayList<>(List.of(rune.getIdentifier())));
        }

        for (Identifier tab : Runes.getTabsOrder()) {
            if (runesInTabs.containsKey(tab)) {
                tabs.add(tab);

                List<Identifier> unorderedRunes = runesInTabs.get(tab);
                List<Identifier> runes = new ArrayList<>();
                for (Identifier rune : Runes.getRunesOrderInTab(tab)) {
                    if (unorderedRunes.contains(rune))
                        runes.add(rune);
                }
                runesInTabs.put(tab, runes);
            }
        }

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
            return Runes.EMPTY_DATA.getIdentifier();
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
