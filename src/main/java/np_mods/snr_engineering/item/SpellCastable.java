package np_mods.snr_engineering.item;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.spell.CastData;
import np_mods.snr_engineering.spell.component.owner.cases.PlayerOwner;
import np_mods.snr_engineering.spell.pattern.PatternUtils;
import np_mods.snr_engineering.spell.pattern.SpellPattern;
import np_mods.snr_engineering.spell.component.target.cases.PlayerTarget;

import java.util.HashSet;
import java.util.List;

public interface SpellCastable {

    int CAST_COOLDOWN = 8;

    default void castSpell(PlayerEntity user, Hand hand) {
        ItemStack itemStack = user.getStackInHand(hand);

        SpellPattern pattern = PatternUtils.getSpellPatternFromNBT(itemStack);

        PlayerTarget initialTarget = new PlayerTarget(user);
        PlayerOwner owner = new PlayerOwner(initialTarget);
        SnREngineering.SPELL_HANDLER.addTask(
                () -> pattern.spellDerivation().preCast(
                        new CastData(owner),
                        new HashSet<>(List.of(initialTarget))
                ),
                0
        );

        user.getItemCooldownManager().set(itemStack.getItem(), CAST_COOLDOWN);
    }
}
