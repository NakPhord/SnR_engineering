package np_mods.snr_engineering.item;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import np_mods.snr_engineering.handler.TickingTaskHandler;
import np_mods.snr_engineering.spell.processing.CastData;
import np_mods.snr_engineering.spell.processing.SpellProcessor;
import np_mods.snr_engineering.spell.component.owner.cases.PlayerOwner;
import np_mods.snr_engineering.spell.pattern.SpellPattern;
import np_mods.snr_engineering.spell.component.target.cases.PlayerTarget;
import np_mods.snr_engineering.util.ItemStackUtils;

import java.util.HashSet;
import java.util.List;

public interface SpellCastable {

    int CAST_COOLDOWN = 8;

    default void castSpell(PlayerEntity user, Hand hand) {
        ItemStack itemStack = user.getStackInHand(hand);

        SpellPattern pattern = ItemStackUtils.getSpellPatternFromNBT(itemStack);

        PlayerTarget initialTarget = new PlayerTarget(user);
        PlayerOwner owner = new PlayerOwner(initialTarget);
        TickingTaskHandler.addTask(new SpellProcessor(pattern.spellDerivation(), new CastData(owner), new HashSet<>(List.of(initialTarget))));

        user.getItemCooldownManager().set(itemStack.getItem(), CAST_COOLDOWN);
    }
}
