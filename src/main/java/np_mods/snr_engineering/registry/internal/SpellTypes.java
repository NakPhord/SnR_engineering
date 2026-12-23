package np_mods.snr_engineering.registry.internal;


import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.spell.RandomSpell;
import np_mods.snr_engineering.spell.Spell;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class SpellTypes {
    private static final Map<Identifier, Supplier<Spell>> idToSpell = new HashMap<>();
    private static final Map<Class<? extends Spell>, Identifier> spellToId = new HashMap<>();

    static {
        register("default", Spell::new);
        register("random", RandomSpell::new);
    }

    private static void register(String id, Supplier<Spell> supplier) {
        register(new Identifier(SnREngineering.MOD_ID, id), supplier);
    }

    public static void register(Identifier identifier, Supplier<Spell> supplier) {
        idToSpell.put(identifier, supplier);
        spellToId.put(supplier.get().getClass(), identifier);
    }

    public static Spell getSpell(Identifier identifier) {
        return idToSpell.get(identifier).get();
    }

    public static Identifier getIdentifier(Class<? extends Spell> clazz) {
        return spellToId.get(clazz);
    }
}
