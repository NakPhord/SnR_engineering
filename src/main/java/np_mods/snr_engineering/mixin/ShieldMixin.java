package np_mods.snr_engineering.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.registry.CardinalComponents;
import np_mods.snr_engineering.spell.component.element.Element;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(PlayerEntity.class)
public class ShieldMixin {

    @WrapOperation(
            method = "applyDamage",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/entity/player/PlayerEntity;modifyAppliedDamage(Lnet/minecraft/entity/damage/DamageSource;F)F"
            )
    )
    public float injectApplyDamageMethod(PlayerEntity player, DamageSource damageSource, float amount, Operation<Float> original) {
        double shieldValue = CardinalComponents.MANA_SHIELD.get(player).getValue();
        Element shieldElement = CardinalComponents.MANA_SHIELD.get(player).getElement();

        Identifier damageIdentifier = damageSource.getTypeRegistryEntry().getKey().get().getValue();

        boolean isWeakness = false, isResistance = false;

        for (Element element : shieldElement.getWeaknesses()) {
            if (element.getDamageType().getValue().equals(damageIdentifier)) isWeakness = true;
        }
        for (Element element : shieldElement.getResistances()) {
            if (element.getDamageType().getValue().equals(damageIdentifier)) isResistance = true;
        }

        if (isWeakness) shieldValue /= 2;
        if (isResistance) shieldValue *= 2;

        float min = (float) Math.min(amount, shieldValue);
        amount = Math.max(0.0f, amount - min);

        if (isWeakness) min *= 2;
        if (isResistance) min /= 2;

        CardinalComponents.MANA_SHIELD.get(player).addShield(-min, shieldElement, player);
        return original.call(player, damageSource, amount);
    }
}
