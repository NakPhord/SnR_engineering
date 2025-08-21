package np_mods.snr_engineering.server.spell.grid;

import np_mods.snr_engineering.server.spell.Spell;
import np_mods.snr_engineering.server.spell.action.SpellAction;
import np_mods.snr_engineering.server.spell.area.SelfArea;
import np_mods.snr_engineering.server.spell.grid.rune.*;
import np_mods.snr_engineering.server.spell.target.SpellTargetType;
import org.joml.Vector2i;

import java.util.ArrayList;
import java.util.List;

public class SpellGrid {

    private Rune[][] grid;
    private int length, width;

    public SpellGrid (Rune[][] grid) {
        this.grid = grid;
        length = grid.length;
        width = grid[0].length;
    }

    public Spell spellDerivation(Vector2i start) {
        Spell spell =  new Spell();
        spell.setArea(new SelfArea());
        spell.setTargetType(SpellTargetType.PLAYER);
        spell.setActions(proceedTile(start, new Vector2i(), new Spell()));

        return spell;
    }

    private List<SpellAction> proceedTile(Vector2i start, Vector2i prev_direction, Spell unfinished_spell) {
        start.add(prev_direction);
        Rune rune = getTile(start);
        switch (rune.getType()) {
            case DIRECTION:
                System.out.println("D");
                List<SpellAction> actions = new ArrayList<>();
                DirectionRune directionRune = (DirectionRune) rune;
                if (!directionRune.isActivated()) {
                    directionRune.activate();
                    for (Vector2i direction : (directionRune.getDirections()))
                        actions.addAll(proceedTile(new Vector2i(start), direction, new Spell(unfinished_spell)));
                }
                return actions;
            case TARGET_TYPE:
                System.out.println("T");
                unfinished_spell.setTargetType(((TargetTypeRune) rune).getTargetType());
                return proceedTile(new Vector2i(start), prev_direction, unfinished_spell);
            case AREA:
                System.out.println("R");
                unfinished_spell.setArea(((AreaRune) rune).getArea());
                unfinished_spell.setActions(proceedTile(new Vector2i(start), prev_direction, new Spell()));
                return List.of(unfinished_spell);
            case ACTION:
                System.out.println("A");
                return List.of(((ActionRune) rune).getAction());
            case EMPTY:
                System.out.println("E");
        }
        return new ArrayList<>();
    }

    private Rune getTile(Vector2i tile) {
        if (isInRange(tile.x, length) && isInRange(tile.y, width))
            return grid[tile.x][tile.y];
        return new EmptyRune();
    }

    private boolean isInRange(int coordinate, int size) {
        return coordinate >= 0 && coordinate < size;
    }
}
