package np_mods.snr_engineering.util.rune;

import np_mods.snr_engineering.server.spell.action.BreakBlockAction;
import np_mods.snr_engineering.server.spell.action.DamageAction;
import np_mods.snr_engineering.server.spell.area.CubicalArea;
import np_mods.snr_engineering.server.spell.area.RayArea;
import np_mods.snr_engineering.server.spell.area.SelfArea;
import np_mods.snr_engineering.server.spell.grid.rune.*;
import np_mods.snr_engineering.server.spell.target.SpellTargetType;
import org.joml.Vector2i;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RuneTable {
    private final static Map<String, RuneData> runeData = new HashMap<>();

    public RuneTable () {
        runeData.put("empty_rune", new RuneData(new EmptyRune(), 0, 0));
        runeData.put("arrow_right_rune", new RuneData(new DirectionRune(List.of(new Vector2i(1, 0))), 1, 0));
        runeData.put("arrow_down_rune", new RuneData(new DirectionRune(List.of(new Vector2i(0, 1))), 2, 0));
        runeData.put("arrow_left_rune", new RuneData(new DirectionRune(List.of(new Vector2i(-1, 0))), 3, 0));
        runeData.put("arrow_up_rune", new RuneData(new DirectionRune(List.of(new Vector2i(0, -1))), 4, 0));
        runeData.put("arrow_rightup_rune", new RuneData(new DirectionRune(List.of(new Vector2i(1, -1))), 5, 0));
        runeData.put("arrow_rightdown_rune", new RuneData(new DirectionRune(List.of(new Vector2i(1, 1))), 6, 0));
        runeData.put("arrow_leftdown_rune", new RuneData(new DirectionRune(List.of(new Vector2i(-1, 1))), 7, 0));
        runeData.put("arrow_leftup_rune", new RuneData(new DirectionRune(List.of(new Vector2i(-1, -1))), 8, 0));
        runeData.put("arrow_leftright_rune", new RuneData(new DirectionRune(List.of(new Vector2i(1, 0), new Vector2i(-1, 0))), 9, 0));
        runeData.put("arrow_updown_rune", new RuneData(new DirectionRune(List.of(new Vector2i(0, 1), new Vector2i(0, -1))), 10, 0));
        runeData.put("arrow_fourdirection_rune", new RuneData(new DirectionRune(List.of(new Vector2i(1, 0), new Vector2i(-1, 0), new Vector2i(0, 1), new Vector2i(0, -1))), 11, 0));
        runeData.put("start_rune", new RuneData(new StartRune(), 12, 0));

        runeData.put("area_cubical_rune", new RuneData(new AreaRune(new CubicalArea()), 1, 1));
        runeData.put("area_ray_rune", new RuneData(new AreaRune(new RayArea()), 2, 1));
        runeData.put("area_self_rune", new RuneData(new AreaRune(new SelfArea()), 3, 1));

        runeData.put("target_player_rune", new RuneData(new TargetTypeRune(SpellTargetType.PLAYER), 1, 2));
        runeData.put("target_entity_rune", new RuneData(new TargetTypeRune(SpellTargetType.ENTITY), 2, 2));
        runeData.put("target_block_rune", new RuneData(new TargetTypeRune(SpellTargetType.BLOCK), 3, 2));

        runeData.put("action_damage_rune", new RuneData(new ActionRune(new DamageAction()), 1, 3));
        runeData.put("action_breakblock_rune", new RuneData(new ActionRune(new BreakBlockAction()), 2, 3));
    }

    public static RuneData getRuneData(String id) {
        return runeData.get(id);
    }

    public static List<String> getTabIds(int tab_id) {
        switch (tab_id) {
            case 0:
                return List.of(
                        "start_rune",
                        "empty_rune",
                        "arrow_right_rune",
                        "arrow_down_rune",
                        "arrow_left_rune",
                        "arrow_up_rune",
                        "arrow_rightup_rune",
                        "arrow_rightdown_rune",
                        "arrow_leftdown_rune",
                        "arrow_leftup_rune",
                        "arrow_leftright_rune",
                        "arrow_updown_rune",
                        "arrow_fourdirection_rune"
                        );
            case 1:
                return List.of(
                        "area_cubical_rune",
                        "area_ray_rune",
                        "area_self_rune"
                );
            case 2:
                return List.of(
                        "target_player_rune",
                        "target_entity_rune",
                        "target_block_rune"
                );
            case 3:
                return List.of(
                        "action_damage_rune",
                        "action_breakblock_rune"
                );
        }
        return List.of();
    }
}
