package np_mods.snr_engineering.mixin;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.DefaultAttributeRegistry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.Map;

@Mixin(DefaultAttributeRegistry.class)
public interface AttributeMixin {

    @Accessor("DEFAULT_ATTRIBUTE_REGISTRY")
    static Map<EntityType<? extends LivingEntity>, DefaultAttributeContainer> getCustomAttributes() {
        throw new AssertionError();
    }

    @Accessor("DEFAULT_ATTRIBUTE_REGISTRY")
    static void setCustomAttributes(Map<EntityType<? extends LivingEntity>, DefaultAttributeContainer> attributes) {
        throw new AssertionError();
    }

}
