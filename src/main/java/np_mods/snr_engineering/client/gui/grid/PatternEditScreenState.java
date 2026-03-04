package np_mods.snr_engineering.client.gui.grid;

import net.minecraft.util.Identifier;
import np_mods.snr_engineering.util.rune.RuneData;
import np_mods.snr_engineering.util.rune.Runes;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

public class PatternEditScreenState {
    private final HashMap<Identifier, List<Identifier>> runesInTab = new HashMap<>();
    private final ArrayList<Identifier> tabOrder = new ArrayList<>();

    private Identifier selectedRune, selectedTab;

    public PatternEditScreenState(Set<Identifier> runesId) {
        for (Identifier runeId : runesId) {
            RuneData rune = Runes.getRuneData(runeId);
            Identifier tab = rune.getTab();

            if (runesInTab.containsKey(tab))
                runesInTab.get(tab).add(rune.getIdentifier());
            else
                runesInTab.put(tab, new ArrayList<>(List.of(rune.getIdentifier())));
        }

        for (Identifier orderedTab : Runes.getTabOrder()) {
            if (runesInTab.containsKey(orderedTab)) {
                tabOrder.add(orderedTab);

                List<Identifier> unorderedRunes = runesInTab.get(orderedTab);
                List<Identifier> orderedRunes = new ArrayList<>();
                for (Identifier orderedRune : Runes.getRunesOrderInTab(orderedTab)) {
                    if (unorderedRunes.contains(orderedRune))
                        orderedRunes.add(orderedRune);
                }
                runesInTab.put(orderedTab, orderedRunes);
            }
        }

        if (tabOrder.isEmpty()) throw new RuntimeException("Player has no runes, which should be impossible!");

        selectedTab = tabOrder.get(0);
        selectedRune = null;
    }

    public List<Identifier> runesInSelectedTab() {
        return runesInTab.get(selectedTab);
    }
    public void changeSelectedTab(int index) {
        selectedTab = tabOrder.get(index);
    }
    public int getTabsAmount() {
        return tabOrder.size();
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

    public Identifier getFirstRuneInTab(int tabNumber) {
        if (tabNumber >= tabOrder.size() || tabNumber < 0)
            return Runes.EMPTY_DATA.getIdentifier();
        return runesInTab.get(tabOrder.get(tabNumber)).get(0);
    }
}
