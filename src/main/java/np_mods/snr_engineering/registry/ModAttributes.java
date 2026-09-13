package np_mods.snr_engineering.registry;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.ClampedEntityAttribute;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.mixin.AttributeMixin;
import np_mods.snr_engineering.spell.component.element.Element;
import np_mods.snr_engineering.spell.component.element.Elements;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

public class ModAttributes {

    public static final EntityAttribute GENERIC_MAX_MANA = register(new Identifier(SnREngineering.MOD_ID,"generic.max_mana"), new ClampedEntityAttribute("attribute.name.generic.max_mana", 100, 1, 1000000)).setTracked(true);
    public static final EntityAttribute GENERIC_MANA_REGENERATION = register(new Identifier(SnREngineering.MOD_ID,"generic.mana_regeneration"), new ClampedEntityAttribute("attribute.name.generic.mana_regeneration", 10, 1, 1000000)).setTracked(true);
    public static final EntityAttribute GENERIC_MAX_PASSIVE_SPELLS = register(new Identifier(SnREngineering.MOD_ID,"generic.max_passive_spells"), new ClampedEntityAttribute("attribute.name.generic.max_passive_spells", 3, 1, 100)).setTracked(true);
    private static final Map<Element, EntityAttribute> elementalMaxManaData = new HashMap<>();

    private static EntityAttribute register(Identifier id, EntityAttribute attribute) {
        return Registry.register(Registries.ATTRIBUTE, id, attribute);
    }

    public static void initialize() {
        for (Element element : Elements.getElements()) {
            String id = element.getId();
            elementalMaxManaData.put(element, register(new Identifier(SnREngineering.MOD_ID,"generic.max_mana." + id), new ClampedEntityAttribute("attribute.name.generic.max_mana." + id, 0, 0, 1000000)).setTracked(true));
        }
        AttributeMixin.setCustomAttributes(applyCustomAttributes(AttributeMixin.getCustomAttributes()));
    }

    private static Map<EntityType<? extends LivingEntity>, DefaultAttributeContainer> applyCustomAttributes(Map<EntityType<? extends LivingEntity>, DefaultAttributeContainer> DEFAULT_ATTRIBUTE_REGISTRY) {
        DefaultAttributeContainer playerContainer = DEFAULT_ATTRIBUTE_REGISTRY.get(EntityType.PLAYER);
        DefaultAttributeContainer.Builder builder = DefaultAttributeContainer.builder();

        try {
            Field originalAttributes = null, builderAttributes = null;

            for (Field field : DefaultAttributeContainer.class.getDeclaredFields()) {
                if (field.getType() == Map.class) {
                    originalAttributes = field;
                }
            }
            for (Field field : DefaultAttributeContainer.Builder.class.getDeclaredFields()) {
                if (field.getType() == Map.class) {
                    builderAttributes = field;
                }
            }
            if (originalAttributes == null || builderAttributes == null) {
                throw new NoSuchFieldException("Error with handling attribute fields");
            }
            originalAttributes.setAccessible(true);
            builderAttributes.setAccessible(true);

            builderAttributes.set(builder, new HashMap((Map<EntityAttribute, EntityAttributeInstance>) originalAttributes.get(playerContainer)));
            builder.add(ModAttributes.GENERIC_MAX_MANA, 100);
            builder.add(ModAttributes.GENERIC_MANA_REGENERATION, 10);
            builder.add(ModAttributes.GENERIC_MAX_PASSIVE_SPELLS, 3);
            elementalMaxManaData.values().forEach(v -> builder.add(v, 0));

            DEFAULT_ATTRIBUTE_REGISTRY.replace(EntityType.PLAYER, builder.build());
            return DEFAULT_ATTRIBUTE_REGISTRY;
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    public static EntityAttribute getElementalAttribute(Element element) {
        return elementalMaxManaData.get(element);
    }

    public static double getOrDefault(Entity entity, EntityAttribute attribute, double defaultValue) {
        if (entity instanceof LivingEntity livingEntity) {
            EntityAttributeInstance instance = livingEntity.getAttributeInstance(attribute);
            return instance == null ? defaultValue : instance.getValue();
        }
        return defaultValue;
    }
}
