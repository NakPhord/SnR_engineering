package np_mods.snr_engineering.item;

import com.google.common.collect.Multimap;
import dev.emi.trinkets.api.SlotReference;
import dev.emi.trinkets.api.TrinketItem;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.item.ItemStack;
import np_mods.snr_engineering.registry.ModAttributes;
import np_mods.snr_engineering.spell.component.element.Elements;

import java.util.UUID;

public class FireNecklace extends TrinketItem {
    public FireNecklace() {
        super(new FabricItemSettings().maxCount(1));
    }

    public Multimap<EntityAttribute, EntityAttributeModifier> getModifiers(ItemStack stack, SlotReference slot, LivingEntity entity, UUID uuid) {
        var modifiers = super.getModifiers(stack, slot, entity, uuid);
        modifiers.put(ModAttributes.getElementalAttribute(Elements.FIRE), new EntityAttributeModifier(uuid, "snr_engineering:generic_fire_max_mana", 50, EntityAttributeModifier.Operation.ADDITION));
        return modifiers;
    }
}
