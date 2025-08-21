package np_mods.snr_engineering.server.item;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterial;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;
import np_mods.snr_engineering.server.spell.Spell;
import np_mods.snr_engineering.server.spell.grid.SpellGrid;
import np_mods.snr_engineering.server.spell.grid.rune.*;
import np_mods.snr_engineering.server.spell.target.EntityTarget;
import np_mods.snr_engineering.server.spell.target.SpellTargetType;
import org.joml.Vector2i;

public class VenusDenua extends SwordItem {

    private static Spell spell;

    public VenusDenua(ToolMaterial toolMaterial, int attackDamage, float attackSpeed, Settings settings) {
        super(toolMaterial, attackDamage, attackSpeed, settings);
    }

    public static void createSpell(Rune[][] grid, Vector2i start) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                System.out.print(grid[i][j].getType() + " ");
            }
            System.out.println();
        }
        spell = new SpellGrid(grid).spellDerivation(start);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        if (world.isClient) {
            return TypedActionResult.pass(user.getStackInHand(hand));
        }

        spell.cast(new EntityTarget(user, SpellTargetType.PLAYER), user.getRotationVecClient());

        return TypedActionResult.success(user.getStackInHand(hand));
    }
}
