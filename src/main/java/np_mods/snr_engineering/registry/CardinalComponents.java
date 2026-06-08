package np_mods.snr_engineering.registry;

import dev.onyxstudios.cca.api.v3.component.ComponentKey;
import dev.onyxstudios.cca.api.v3.component.ComponentRegistry;
import dev.onyxstudios.cca.api.v3.entity.EntityComponentFactoryRegistry;
import dev.onyxstudios.cca.api.v3.entity.EntityComponentInitializer;
import net.minecraft.entity.Entity;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.data.component.IntComponent;
import np_mods.snr_engineering.data.component.ManaComponent;
import np_mods.snr_engineering.data.component.OpenedRunesComponent;
import np_mods.snr_engineering.data.component.ShieldComponent;
import np_mods.snr_engineering.spell.component.element.Element;
import np_mods.snr_engineering.spell.component.element.Elements;

import java.util.HashMap;
import java.util.Map;

public class CardinalComponents implements EntityComponentInitializer {
    public static final ComponentKey<OpenedRunesComponent> OPENED_RUNES = ComponentRegistry.getOrCreate(Identifier.of(SnREngineering.MOD_ID, "opened_runes"), OpenedRunesComponent.class);

    public static final ComponentKey<IntComponent> MANA_REGENERATION_DELAY = ComponentRegistry.getOrCreate(Identifier.of(SnREngineering.MOD_ID, "mana_delay"), IntComponent.class);
    public static final ComponentKey<ShieldComponent> MANA_SHIELD = ComponentRegistry.getOrCreate(Identifier.of(SnREngineering.MOD_ID, "mana_shield"), ShieldComponent.class);

    public static final Map<Element, ComponentKey<ManaComponent>> MANA = new HashMap<>();

    public static void initialize() {
        MANA.put(Elements.NO_ELEMENT, ComponentRegistry.getOrCreate(Identifier.of(SnREngineering.MOD_ID, Elements.NO_ELEMENT.getId()), ManaComponent.class));
        for (Element e : Elements.getElements()) {
            MANA.put(e, ComponentRegistry.getOrCreate(Identifier.of(SnREngineering.MOD_ID, e.getId()), ManaComponent.class));
        }
    }

    public static double getMana(Entity entity, Element element) {
        return MANA.get(element).get(entity).getMana();
    }
    public static void setMana(Entity entity, Element element, double mana) {
        MANA.get(element).get(entity).setMana(mana, entity);
    }

    @Override
    public void registerEntityComponentFactories(EntityComponentFactoryRegistry registry) {
        registry.registerForPlayers(OPENED_RUNES, it -> new OpenedRunesComponent());
        registry.registerForPlayers(MANA_REGENERATION_DELAY, it -> new IntComponent("mana_delay"));
        registry.registerForPlayers(MANA_SHIELD, it -> new ShieldComponent());
        for (Element e : MANA.keySet()) {
            registry.registerFor(Entity.class, MANA.get(e), it -> new ManaComponent(e));
        }
    }
}
