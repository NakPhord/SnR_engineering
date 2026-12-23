package np_mods.snr_engineering.registry.internal;

import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.spell.component.target.SpellTarget;
import np_mods.snr_engineering.spell.component.target.cases.*;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class SpellTargetTypes {
    private static final Map<Identifier, Supplier<SpellTarget>> idToTarget= new HashMap<>();
    private static final Map<Class<? extends SpellTarget>, Identifier> targetToId = new HashMap<>();

    static {
        register("block", () -> new BlockTarget(BlockPos.ORIGIN, null));
        register("entity", () -> new EntityTarget(null));
        register("living_entity", () -> new LivingEntityTarget(null));
        register("player", () -> new PlayerTarget(null));
        register("item", () -> new ItemTarget(null));
    }

    private static void register(String id, Supplier<SpellTarget> supplier) {
        register(new Identifier(SnREngineering.MOD_ID, id), supplier);
    }

    public static void register(Identifier identifier, Supplier<SpellTarget> supplier) {
        idToTarget.put(identifier, supplier);
        targetToId.put(supplier.get().getClass(), identifier);
    }

    public static SpellTarget getSpellTarget(Identifier identifier) {
        return idToTarget.get(identifier).get();
    }

    public static Identifier getIdentifier(Class<? extends SpellTarget> clazz) {
        return targetToId.get(clazz);
    }
}
