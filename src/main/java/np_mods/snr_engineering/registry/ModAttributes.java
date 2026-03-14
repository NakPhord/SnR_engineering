package np_mods.snr_engineering.registry;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.ClampedEntityAttribute;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import np_mods.snr_engineering.mixin.AttributeMixin;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

public class ModAttributes {

    public static final EntityAttribute GENERIC_MAX_MANA = register("generic.max_mana", new ClampedEntityAttribute("generic.max_mana", 100, 1, 1000000)).setTracked(true);

    private static EntityAttribute register(String id, EntityAttribute attribute) {
        return Registry.register(Registries.ATTRIBUTE, id, attribute);
    }

    public static void initialize() {
        AttributeMixin.setCustomAttributes(applyCustomAttributes(AttributeMixin.getCustomAttributes()));
    }

    private static Map<EntityType<? extends LivingEntity>, DefaultAttributeContainer> applyCustomAttributes(Map<EntityType<? extends LivingEntity>, DefaultAttributeContainer> DEFAULT_ATTRIBUTE_REGISTRY) {
        DefaultAttributeContainer playerContainer = DEFAULT_ATTRIBUTE_REGISTRY.get(EntityType.PLAYER);
        DefaultAttributeContainer.Builder builder = DefaultAttributeContainer.builder();
        try {
            Field originalAttributes = DefaultAttributeContainer.class.getDeclaredField("instances");
            originalAttributes.setAccessible(true);
            Field builderAttributes = DefaultAttributeContainer.Builder.class.getDeclaredField("instances");
            builderAttributes.setAccessible(true);
            builderAttributes.set(builder, new HashMap((Map<EntityAttribute, EntityAttributeInstance>) originalAttributes.get(playerContainer)));
            builder.add(ModAttributes.GENERIC_MAX_MANA, 100);
            DEFAULT_ATTRIBUTE_REGISTRY.replace(EntityType.PLAYER, builder.build());
            return DEFAULT_ATTRIBUTE_REGISTRY;
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }
}
