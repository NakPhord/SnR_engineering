package np_mods.snr_engineering.registry;

import dev.onyxstudios.cca.api.v3.component.ComponentKey;
import dev.onyxstudios.cca.api.v3.component.ComponentRegistry;
import dev.onyxstudios.cca.api.v3.entity.EntityComponentFactoryRegistry;
import dev.onyxstudios.cca.api.v3.entity.EntityComponentInitializer;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.data.OpenedRunesComponent;

public class CardinalComponents implements EntityComponentInitializer {
    public static final ComponentKey<OpenedRunesComponent> OPENED_RUNES = ComponentRegistry.getOrCreate(Identifier.of(SnREngineering.MOD_ID, "opened_runes"), OpenedRunesComponent.class);

    @Override
    public void registerEntityComponentFactories(EntityComponentFactoryRegistry registry) {
        registry.registerForPlayers(OPENED_RUNES, it -> new OpenedRunesComponent());
    }
}
