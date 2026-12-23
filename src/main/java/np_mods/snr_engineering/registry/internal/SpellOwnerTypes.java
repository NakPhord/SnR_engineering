package np_mods.snr_engineering.registry.internal;

import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.spell.component.owner.SpellOwner;
import np_mods.snr_engineering.spell.component.owner.cases.PlayerOwner;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class SpellOwnerTypes {
    private static final Map<Identifier, Supplier<SpellOwner>> idToOwner = new HashMap<>();
    private static final Map<Class<? extends SpellOwner>, Identifier> ownerToId = new HashMap<>();

    static {
        register("player", () -> new PlayerOwner(null));
    }

    private static void register(String id, Supplier<SpellOwner> supplier) {
        register(new Identifier(SnREngineering.MOD_ID, id), supplier);
    }

    public static void register(Identifier identifier, Supplier<SpellOwner> supplier) {
        idToOwner.put(identifier, supplier);
        ownerToId.put(supplier.get().getClass(), identifier);
    }

    public static SpellOwner getSpellOwner(Identifier identifier) {
        return idToOwner.get(identifier).get();
    }

    public static Identifier getIdentifier(Class<? extends SpellOwner> clazz) {
        return ownerToId.get(clazz);
    }
}
