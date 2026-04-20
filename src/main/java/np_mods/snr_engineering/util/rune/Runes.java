package np_mods.snr_engineering.util.rune;

import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.spell.component.action.cases.*;
import np_mods.snr_engineering.spell.component.area.cases.*;
import np_mods.snr_engineering.spell.component.condition.cases.CountCondition;
import np_mods.snr_engineering.spell.component.condition.cases.HealthPercentCondition;
import np_mods.snr_engineering.spell.component.condition.cases.ManaPercentCondition;
import np_mods.snr_engineering.spell.component.direction.cases.*;
import np_mods.snr_engineering.spell.component.element.Elements;
import np_mods.snr_engineering.spell.component.move.DefaultMove;
import np_mods.snr_engineering.spell.component.move.RandomTwoPathsMove;
import np_mods.snr_engineering.spell.component.priority.cases.FarthestPriority;
import np_mods.snr_engineering.spell.component.priority.cases.LessHpPriority;
import np_mods.snr_engineering.spell.component.priority.cases.MoreHpPriority;
import np_mods.snr_engineering.spell.component.priority.cases.NearestPriority;
import np_mods.snr_engineering.spell.component.target.SpellTargetType;
import np_mods.snr_engineering.spell.pattern.rune.*;
import np_mods.snr_engineering.spell.pattern.rune.move.DefaultMoveRune;
import np_mods.snr_engineering.spell.pattern.rune.move.RandomMoveRune;
import np_mods.snr_engineering.spell.pattern.rune.system.BorderRune;
import np_mods.snr_engineering.spell.pattern.rune.system.EmptyRune;
import np_mods.snr_engineering.spell.pattern.rune.system.StartRune;
import np_mods.snr_engineering.spell.pattern.rune.technical.DelayRune;
import np_mods.snr_engineering.spell.pattern.rune.ElementRune;
import np_mods.snr_engineering.spell.pattern.rune.technical.MaxTargetsRune;
import np_mods.snr_engineering.spell.pattern.rune.technical.PassiveRune;
import np_mods.snr_engineering.spell.pattern.rune.technical.StaticConsumptionRune;
import np_mods.snr_engineering.util.Utils;
import org.joml.Vector2i;

import java.util.*;

public class Runes {

    private final static Map<Long, RuneData> runes = new HashMap<>();
    private final static ArrayList<Identifier> tabsOrder = new ArrayList<>();
    private final static Map<Identifier, ArrayList<Identifier>> runesOrderInTab = new HashMap<>();

    public final static RuneData EMPTY_DATA, BORDER_DATA;

    static {
        Identifier technical = registryRuneTab("technical");
        registryRune(technical, "start", new StartRune(), Text.translatable("rune.name.start"),1, 0);
        registryRune(technical, "empty", new EmptyRune(), Text.translatable("rune.name.empty"), 0, 0);
        EMPTY_DATA = runes.get(Utils.longFromIdentifier(new Identifier(SnREngineering.MOD_ID, "empty")));
        registryRune(technical, "delay", new DelayRune(), Text.translatable("rune.name.delay"),2, 0);
        registryRune(technical, "static_consumption", new StaticConsumptionRune(), Text.translatable("rune.name.static_consumption"), 3, 0);
        registryRune(technical, "max_targets", new MaxTargetsRune(), Text.translatable("rune.name.max_targets_amount"),4, 0);
        registryRune(technical, "border", new BorderRune(), Text.translatable("rune.name.border"),5, 0);
        BORDER_DATA = runes.get(Utils.longFromIdentifier(new Identifier(SnREngineering.MOD_ID, "border")));
        registryRune(technical, "passive", new PassiveRune(), Text.translatable("rune.name.passive"),6, 0);


        Identifier directional = registryRuneTab("directional");
        registryRune(directional, "right", new DefaultMoveRune(new DefaultMove(List.of(new Vector2i(1, 0)))), Text.translatable("rune.name.right"),1, 1);
        registryRune(directional, "down", new DefaultMoveRune(new DefaultMove(List.of(new Vector2i(0, 1)))), Text.translatable("rune.name.down"),2, 1);
        registryRune(directional, "left", new DefaultMoveRune(new DefaultMove(List.of(new Vector2i(-1, 0)))), Text.translatable("rune.name.left"),3, 1);
        registryRune(directional, "up", new DefaultMoveRune(new DefaultMove(List.of(new Vector2i(0, -1)))), Text.translatable("rune.name.up"),4, 1);
        registryRune(directional, "upright", new DefaultMoveRune(new DefaultMove(List.of(new Vector2i(1, -1)))), Text.translatable("rune.name.upright"),5, 1);
        registryRune(directional, "downright", new DefaultMoveRune(new DefaultMove(List.of(new Vector2i(1, 1)))), Text.translatable("rune.name.downright"),6, 1);
        registryRune(directional, "downleft", new DefaultMoveRune(new DefaultMove(List.of(new Vector2i(-1, 1)))), Text.translatable("rune.name.downleft"),7, 1);
        registryRune(directional, "upleft", new DefaultMoveRune(new DefaultMove(List.of(new Vector2i(-1, -1)))), Text.translatable("rune.name.upleft"),8, 1);
        registryRune(directional, "leftright", new DefaultMoveRune(new DefaultMove(List.of(new Vector2i(1, 0), new Vector2i(-1, 0)))), Text.translatable("rune.name.leftright"),9, 1);
        registryRune(directional, "updown", new DefaultMoveRune(new DefaultMove(List.of(new Vector2i(0, 1), new Vector2i(0, -1)))), Text.translatable("rune.name.updown"),10, 1);
        registryRune(directional, "rhombus", new DefaultMoveRune(new DefaultMove(List.of(new Vector2i(1, 0), new Vector2i(-1, 0), new Vector2i(0, 1), new Vector2i(0, -1)))), Text.translatable("rune.name.rhombus"),11, 1);
        registryRune(directional, "random_updown", new RandomMoveRune(new RandomTwoPathsMove(new Vector2i(0, -1), new Vector2i(0, 1))), Text.translatable("rune.name.random_updown"),12, 1);
        registryRune(directional, "random_leftright", new RandomMoveRune(new RandomTwoPathsMove(new Vector2i(-1, 0), new Vector2i(1, 0))), Text.translatable("rune.name.random_leftright"),13, 1);

        Identifier area = registryRuneTab("area");
        registryRune(area, "cubical_area", new AreaRune(new CubicalArea()), Text.translatable("rune.name.cubical_area"),1, 2);
        registryRune(area, "ray_area", new AreaRune(new RayArea()), Text.translatable("rune.name.ray_area"),2, 2);
        registryRune(area, "self_area", new AreaRune(new SelfArea()), Text.translatable("rune.name.self_area"),3, 2);
        registryRune(area, "raycast_area", new AreaRune(new RayCastArea()), Text.translatable("rune.name.raycast_area"),4, 2);
        registryRune(area, "projectile_area", new AreaRune(new ProjectileArea()), Text.translatable("rune.name.projectile_area"),5, 2);
        registryRune(area, "square_area", new AreaRune(new SquareArea()), Text.translatable("rune.name.square_area"),6, 2);

        Identifier target = registryRuneTab("target");
        registryRune(target, "player_target", new TargetTypeRune(new SpellTargetType(SpellTargetType.PLAYER_CONSEQUENCES)), Text.translatable("rune.name.player_type"),1, 3);
        registryRune(target, "living_entity_target", new TargetTypeRune(new SpellTargetType(SpellTargetType.LIVING_ENTITY_CONSEQUENCES)), Text.translatable("rune.name.living_entity_type"),2, 3);
        registryRune(target, "block_target", new TargetTypeRune(new SpellTargetType(SpellTargetType.BLOCK_CONSEQUENCES)), Text.translatable("rune.name.block_type"),3, 3);
        registryRune(target, "item_target", new TargetTypeRune(new SpellTargetType(SpellTargetType.ITEM_CONSEQUENCES)), Text.translatable("rune.name.item_type"),4, 3);
        registryRune(target, "entity_target", new TargetTypeRune(new SpellTargetType(SpellTargetType.ENTITY_CONSEQUENCES)), Text.translatable("rune.name.entity_type"),5, 3);

        Identifier action = registryRuneTab("action");
        registryRune(action, "damage_action", new ActionRune(new DamageAction()), Text.translatable("rune.name.damage_action"),1, 4);
        registryRune(action, "block_break_action", new ActionRune(new BreakBlockAction()), Text.translatable("rune.name.break_action"),2, 4);
        registryRune(action, "heal_action", new ActionRune(new HealAction()), Text.translatable("rune.name.heal_action"),3, 4);
        registryRune(action, "teleport_action", new ActionRune(new TeleportAction()), Text.translatable("rune.name.teleport_action"),4, 4);
        registryRune(action, "place_dirt_action", new ActionRune(new DirtPlaceAction()), Text.translatable("rune.name.dirt_action"),5, 4);

        Identifier direction = registryRuneTab("direction");
        registryRune(direction, "random_direction", new DirectionModifierRune(new RandomDirection()), Text.translatable("rune.name.random_direction"),1, 5);
        registryRune(direction, "nearest_direction", new DirectionModifierRune(new NearestTargetDirection()), Text.translatable("rune.name.nearest_direction"),2, 5);
        registryRune(direction, "reduction_direction", new DirectionModifierRune(new ToAxisDirection()), Text.translatable("rune.name.reduction_direction"),3, 5);
        registryRune(direction, "x_direction", new DirectionModifierRune(new XAxisDirection()), Text.translatable("rune.name.x_direction"),4, 5);
        registryRune(direction, "y_direction", new DirectionModifierRune(new YAxisDirection()), Text.translatable("rune.name.y_direction"),5, 5);
        registryRune(direction, "z_direction", new DirectionModifierRune(new ZAxisDirection()), Text.translatable("rune.name.z_direction"),6, 5);
        registryRune(direction, "rotate_right_direction", new DirectionModifierRune(new RotateRightDirection()), Text.translatable("rune.name.rotate_right_direction"),7, 5);
        registryRune(direction, "rotate_left_direction", new DirectionModifierRune(new RotateLeftDirection()), Text.translatable("rune.name.rotate_left_direction"),8, 5);
        registryRune(direction, "move_up_direction", new DirectionModifierRune(new MoveUpDirection()), Text.translatable("rune.name.move_up_direction"),9, 5);
        registryRune(direction, "move_down_direction", new DirectionModifierRune(new MoveDownDirection()), Text.translatable("rune.name.move_down_direction"),10, 5);

        Identifier priority = registryRuneTab("priority");
        registryRune(priority, "nearest_priority", new PriorityRune(new NearestPriority()), Text.translatable("rune.name.nearest_priority"), 1, 6);
        registryRune(priority, "farthest_priority", new PriorityRune(new FarthestPriority()), Text.translatable("rune.name.farthest_priority"), 2, 6);
        registryRune(priority, "more_hp_priority", new PriorityRune(new MoreHpPriority()), Text.translatable("rune.name.more_hp_priority"), 3, 6);
        registryRune(priority, "less_hp_priority", new PriorityRune(new LessHpPriority()), Text.translatable("rune.name.less_hp_priority"), 4, 6);

        Identifier element = registryRuneTab("element");
        registryRune(element, "fire_element", new ElementRune(Elements.FIRE), Text.translatable("rune.name.fire_element"), 1, 7);
        registryRune(element, "air_element", new ElementRune(Elements.AIR), Text.translatable("rune.name.air_element"), 2, 7);
        registryRune(element, "earth_element", new ElementRune(Elements.EARTH), Text.translatable("rune.name.earth_element"), 3, 7);
        registryRune(element, "water_element", new ElementRune(Elements.WATER), Text.translatable("rune.name.water_element"), 4, 7);

        Identifier condition = registryRuneTab("condition");
        registryRune(condition, "health_percent_condition", new ConditionRune(new HealthPercentCondition()), Text.translatable("rune.name.health_percent_condition"), 1, 8);
        registryRune(condition, "mana_percent_condition", new ConditionRune(new ManaPercentCondition()), Text.translatable("rune.name.mana_percent_condition"), 2, 8);
        registryRune(condition, "count_condition", new ConditionRune(new CountCondition()), Text.translatable("rune.name.count_condition"), 3, 8);
    }

    private static void registryRune(Identifier tab, String path, Rune rune, Text name, int xImageOffset, int yImageOffset) {
        Identifier identifier = new Identifier(SnREngineering.MOD_ID, path);
        RuneData data = new RuneData(identifier, tab, rune, name, xImageOffset, yImageOffset);
        registryRune(identifier, data);
    }
    private static Identifier registryRuneTab(String path){
        Identifier identifier = new Identifier(SnREngineering.MOD_ID, path);
        return registryRuneTab(identifier);
    }

    public static void registryRune(Identifier identifier, RuneData data) {
        Long runeUuid = Utils.longFromIdentifier(identifier);
        runes.put(runeUuid, data);
        if (runesOrderInTab.containsKey(data.getTab()))
            runesOrderInTab.get(data.getTab()).add(identifier);
        else
            runesOrderInTab.put(data.getTab(), new ArrayList<>(List.of(identifier)));
    }
    public static Identifier registryRuneTab(Identifier identifier) {
        tabsOrder.add(identifier);
        return identifier;
    }

    public static RuneData getRuneData(Identifier identifier) {
        if (identifier == null)
            return EMPTY_DATA;
        return getRuneData(Utils.longFromIdentifier(identifier));
    }
    public static RuneData getRuneData(Long id) {
        RuneData data = runes.get(id);
        if (data == null)
            return EMPTY_DATA;
        return data;
    }

    public static ArrayList<Identifier> getTabsOrder() {
        return new ArrayList<>(tabsOrder);
    }
    public static ArrayList<Identifier> getRunesOrderInTab(Identifier tab) {
        return new ArrayList<>(runesOrderInTab.get(tab));
    }

    public static List<Identifier> getAllRunes() {
        return runes.values().stream().map(RuneData::getIdentifier).toList();
    }
}
