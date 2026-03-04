package np_mods.snr_engineering.item;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import np_mods.snr_engineering.spell.component.owner.cases.PlayerOwner;
import np_mods.snr_engineering.spell.pattern.SpellPattern;
import np_mods.snr_engineering.spell.component.target.cases.PlayerTarget;

public interface SpellCastable {

    int CAST_COOLDOWN = 5;

    default void castSpell(PlayerEntity user, Hand hand) {
        ItemStack itemStack = user.getStackInHand(hand);

        SpellPattern pattern = SpellPattern.getSpellPatternFromNBT(itemStack);

        PlayerTarget owner = new PlayerTarget(user);
        owner.setDefaultDirection();
        pattern.spellDerivation().cast(
                new PlayerOwner(owner),
                owner
        );

        user.getItemCooldownManager().set(itemStack.getItem(), CAST_COOLDOWN);
    }
}
