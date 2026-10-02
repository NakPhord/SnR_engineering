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
import np_mods.snr_engineering.spell.component.element.Element;
import np_mods.snr_engineering.spell.component.element.Elements;

import java.util.UUID;

public class ElementTrinketItem extends TrinketItem {
    private final Element element;
    private final double elementMana, regularMana;

    public ElementTrinketItem(Element element, double elementMana, double regularMana) {
        super(new FabricItemSettings().maxCount(1));
        this.element = element;
        this.elementMana = elementMana;
        this.regularMana = regularMana;
    }

    public Multimap<EntityAttribute, EntityAttributeModifier> getModifiers(ItemStack stack, SlotReference slot, LivingEntity entity, UUID uuid) {
        var modifiers = super.getModifiers(stack, slot, entity, uuid);
        if (element != Elements.NO_ELEMENT) {
            String name = "snr_engineering:generic_" + element.getId() + "_max_mana";
            modifiers.put(
                    ModAttributes.getElementalAttribute(element),
                    new EntityAttributeModifier(uuid, name, elementMana, EntityAttributeModifier.Operation.ADDITION)
            );
        }
        if (regularMana > 0) {
            modifiers.put(
                    ModAttributes.getElementalAttribute(element),
                    new EntityAttributeModifier(uuid, "snr_engineering:generic.max_mana", regularMana, EntityAttributeModifier.Operation.ADDITION)
            );
        }
        return modifiers;
    }
}
