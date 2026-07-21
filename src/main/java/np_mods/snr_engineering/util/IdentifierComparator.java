package np_mods.snr_engineering.util;

import net.minecraft.util.Identifier;

import java.util.Comparator;
import java.util.HashMap;

public class IdentifierComparator implements Comparator<Identifier> {

    HashMap<Identifier, Integer> indices = new HashMap<>();

    public void add(Identifier identifier) {
        indices.put(identifier, indices.size());
    }

    @Override
    public int compare(Identifier o1, Identifier o2) {
        if (!indices.containsKey(o1) || !indices.containsKey(o2))
            throw new RuntimeException("Invalid identifiers to compare: " + o1 + " " + o2);

        return indices.get(o1) - indices.get(o2);
    }
}
