package np_mods.snr_engineering.item;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.event.SpellTaskHandler;
import np_mods.snr_engineering.spell.component.owner.cases.PlayerOwner;
import np_mods.snr_engineering.spell.pattern.SpellPattern;
import np_mods.snr_engineering.spell.component.target.cases.PlayerTarget;

public interface SpellCastable {

    int CAST_COOLDOWN = 5;

    default void castSpell(PlayerEntity user, Hand hand) {
        ItemStack itemStack = user.getStackInHand(hand);

        SpellPattern pattern = SpellPattern.getSpellPatternFromNBT(itemStack);

        PlayerTarget initialTarget = new PlayerTarget(user);
        PlayerOwner owner = new PlayerOwner(initialTarget);
        initialTarget.setDefaultDirection();
        SnREngineering.TASK_HANDLER.addTask(
                owner,
                () -> pattern.spellDerivation().cast(
                        owner,
                        initialTarget
                ),
                0
        );

        user.getItemCooldownManager().set(itemStack.getItem(), CAST_COOLDOWN);
    }
}
