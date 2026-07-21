package np_mods.snr_engineering.spell.pattern.rune;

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
import np_mods.snr_engineering.spell.pattern.SpellPattern;
import np_mods.snr_engineering.spell.pattern.rune.misc.*;
import np_mods.snr_engineering.spell.pattern.rune.move.DefaultMoveRune;
import np_mods.snr_engineering.spell.pattern.rune.move.RandomMoveRune;
import np_mods.snr_engineering.spell.pattern.rune.system.StopRune;
import np_mods.snr_engineering.spell.pattern.rune.system.EmptyRune;
import np_mods.snr_engineering.spell.pattern.rune.system.ExitRune;
import np_mods.snr_engineering.spell.pattern.rune.system.StartRune;
import np_mods.snr_engineering.spell.pattern.rune.technical.DelayRune;
import np_mods.snr_engineering.spell.pattern.rune.technical.MaxTargetsRune;
import np_mods.snr_engineering.spell.pattern.rune.technical.PassiveRune;
import np_mods.snr_engineering.spell.pattern.rune.technical.StaticConsumptionRune;
import np_mods.snr_engineering.util.IdentifierComparator;
import np_mods.snr_engineering.util.Utils;
import org.joml.Vector2i;

import java.util.*;

public class Runes {

    private final static Map<Long, RuneData> runes = new HashMap<>();
    private final static IdentifierComparator tabsOrder = new IdentifierComparator();
    private final static Map<Identifier, IdentifierComparator> runesOrderInTab = new HashMap<>();

    public final static Identifier MACRO_TAB_IDENTIFIER;
    public final static RuneData EMPTY_DATA, START_DATA, EXIT_DATA;

    static {
        Identifier technical = registryRuneTab("technical");
        registryRune(technical, "start", new StartRune(), Text.translatable("rune.name.start"));
        START_DATA = getRuneData(new Identifier(SnREngineering.MOD_ID, "technical/start"));
        registryRune(technical, "empty", new EmptyRune(), Text.translatable("rune.name.empty"));
        EMPTY_DATA = getRuneData(new Identifier(SnREngineering.MOD_ID, "technical/empty"));
        registryRune(technical, "exit", new ExitRune(), Text.translatable("rune.name.exit"));
        EXIT_DATA = getRuneData(new Identifier(SnREngineering.MOD_ID, "technical/exit"));
        registryRune(technical, "stop", new StopRune(), Text.translatable("rune.name.stop"));
        registryRune(technical, "delay", new DelayRune(), Text.translatable("rune.name.delay"));
        registryRune(technical, "max_targets", new MaxTargetsRune(), Text.translatable("rune.name.max_targets_amount"));
        registryRune(technical, "static", new StaticConsumptionRune(), Text.translatable("rune.name.static_consumption"));
        registryRune(technical, "passive", new PassiveRune(), Text.translatable("rune.name.passive"));

        Identifier directional = registryRuneTab("move");
        registryRune(directional, "right", new DefaultMoveRune(new DefaultMove(List.of(new Vector2i(1, 0)))), Text.translatable("rune.name.right"));
        registryRune(directional, "down", new DefaultMoveRune(new DefaultMove(List.of(new Vector2i(0, 1)))), Text.translatable("rune.name.down"));
        registryRune(directional, "left", new DefaultMoveRune(new DefaultMove(List.of(new Vector2i(-1, 0)))), Text.translatable("rune.name.left"));
        registryRune(directional, "up", new DefaultMoveRune(new DefaultMove(List.of(new Vector2i(0, -1)))), Text.translatable("rune.name.up"));
        registryRune(directional, "up_right", new DefaultMoveRune(new DefaultMove(List.of(new Vector2i(1, -1)))), Text.translatable("rune.name.upright"));
        registryRune(directional, "down_right", new DefaultMoveRune(new DefaultMove(List.of(new Vector2i(1, 1)))), Text.translatable("rune.name.downright"));
        registryRune(directional, "down_left", new DefaultMoveRune(new DefaultMove(List.of(new Vector2i(-1, 1)))), Text.translatable("rune.name.downleft"));
        registryRune(directional, "up_left", new DefaultMoveRune(new DefaultMove(List.of(new Vector2i(-1, -1)))), Text.translatable("rune.name.upleft"));
        registryRune(directional, "left_right", new DefaultMoveRune(new DefaultMove(List.of(new Vector2i(1, 0), new Vector2i(-1, 0)))), Text.translatable("rune.name.leftright"));
        registryRune(directional, "up_down", new DefaultMoveRune(new DefaultMove(List.of(new Vector2i(0, 1), new Vector2i(0, -1)))), Text.translatable("rune.name.updown"));
        registryRune(directional, "rhombus", new DefaultMoveRune(new DefaultMove(List.of(new Vector2i(1, 0), new Vector2i(-1, 0), new Vector2i(0, 1), new Vector2i(0, -1)))), Text.translatable("rune.name.rhombus"));
        registryRune(directional, "random_up_down", new RandomMoveRune(new RandomTwoPathsMove(new Vector2i(0, -1), new Vector2i(0, 1))), Text.translatable("rune.name.random_updown"));
        registryRune(directional, "random_left_right", new RandomMoveRune(new RandomTwoPathsMove(new Vector2i(-1, 0), new Vector2i(1, 0))), Text.translatable("rune.name.random_leftright"));

        Identifier action = registryRuneTab("action");
        registryRune(action, "damage", new ActionRune(new DamageAction()), Text.translatable("rune.name.damage_action"));
        registryRune(action, "heal", new ActionRune(new HealAction()), Text.translatable("rune.name.heal_action"));
        registryRune(action, "break", new ActionRune(new BreakBlockAction()), Text.translatable("rune.name.break_action"));
        registryRune(action, "place_dirt", new ActionRune(new DirtPlaceAction()), Text.translatable("rune.name.dirt_action"));
        registryRune(action, "teleport", new ActionRune(new TeleportAction()), Text.translatable("rune.name.teleport_action"));
        registryRune(action, "fire", new ActionRune(new FirePlaceAction()), Text.translatable("rune.name.fire_action"));
        registryRune(action, "water", new ActionRune(new WaterPlaceAction()), Text.translatable("rune.name.water_action"));
        registryRune(action, "impulse", new ActionRune(new ImpulseAction()), Text.translatable("rune.name.impulse_action"));
        registryRune(action, "shield", new ActionRune(new ShieldAction()), Text.translatable("rune.name.shield_action"));

        Identifier area = registryRuneTab("area");
        registryRune(area, "self", new AreaRune(new SelfArea()), Text.translatable("rune.name.self_area"));
        registryRune(area, "raycast", new AreaRune(new RayCastArea()), Text.translatable("rune.name.raycast_area"));
        registryRune(area, "ray", new AreaRune(new RayArea()), Text.translatable("rune.name.ray_area"));
        registryRune(area, "projectile", new AreaRune(new ProjectileArea()), Text.translatable("rune.name.projectile_area"));
        registryRune(area, "square", new AreaRune(new SquareArea()), Text.translatable("rune.name.square_area"));
        registryRune(area, "cubical", new AreaRune(new CubicalArea()), Text.translatable("rune.name.cubical_area"));

        Identifier direction = registryRuneTab("direction");
        registryRune(direction, "x", new DirectionModifierRune(new XAxisDirection()), Text.translatable("rune.name.x_direction"));
        registryRune(direction, "y", new DirectionModifierRune(new YAxisDirection()), Text.translatable("rune.name.y_direction"));
        registryRune(direction, "z", new DirectionModifierRune(new ZAxisDirection()), Text.translatable("rune.name.z_direction"));
        registryRune(direction, "reduction", new DirectionModifierRune(new ToAxisDirection()), Text.translatable("rune.name.reduction_direction"));
        registryRune(direction, "rotate_right", new DirectionModifierRune(new RotateRightDirection()), Text.translatable("rune.name.rotate_right_direction"));
        registryRune(direction, "rotate_left", new DirectionModifierRune(new RotateLeftDirection()), Text.translatable("rune.name.rotate_left_direction"));
        registryRune(direction, "rotate_up", new DirectionModifierRune(new MoveUpDirection()), Text.translatable("rune.name.move_up_direction"));
        registryRune(direction, "rotate_down", new DirectionModifierRune(new MoveDownDirection()), Text.translatable("rune.name.move_down_direction"));
        registryRune(direction, "nearest", new DirectionModifierRune(new NearestTargetDirection()), Text.translatable("rune.name.nearest_direction"));
        registryRune(direction, "random", new DirectionModifierRune(new RandomDirection()), Text.translatable("rune.name.random_direction"));

        Identifier element = registryRuneTab("element");
        registryRune(element, "fire", new ElementRune(Elements.FIRE), Text.translatable("rune.name.fire_element"));
        registryRune(element, "air", new ElementRune(Elements.AIR), Text.translatable("rune.name.air_element"));
        registryRune(element, "earth", new ElementRune(Elements.EARTH), Text.translatable("rune.name.earth_element"));
        registryRune(element, "water", new ElementRune(Elements.WATER), Text.translatable("rune.name.water_element"));

        Identifier target = registryRuneTab("target");
        registryRune(target, "block", new TargetTypeRune(new SpellTargetType(SpellTargetType.BLOCK_CONSEQUENCES)), Text.translatable("rune.name.block_type"));
        registryRune(target, "player", new TargetTypeRune(new SpellTargetType(SpellTargetType.PLAYER_CONSEQUENCES)), Text.translatable("rune.name.player_type"));
        registryRune(target, "living_entity", new TargetTypeRune(new SpellTargetType(SpellTargetType.LIVING_ENTITY_CONSEQUENCES)), Text.translatable("rune.name.living_entity_type"));
        registryRune(target, "item", new TargetTypeRune(new SpellTargetType(SpellTargetType.ITEM_CONSEQUENCES)), Text.translatable("rune.name.item_type"));
        registryRune(target, "entity", new TargetTypeRune(new SpellTargetType(SpellTargetType.ENTITY_CONSEQUENCES)), Text.translatable("rune.name.entity_type"));

        Identifier priority = registryRuneTab("priority");
        registryRune(priority, "nearest", new PriorityRune(new NearestPriority()), Text.translatable("rune.name.nearest_priority"));
        registryRune(priority, "farthest", new PriorityRune(new FarthestPriority()), Text.translatable("rune.name.farthest_priority"));
        registryRune(priority, "more_hp", new PriorityRune(new MoreHpPriority()), Text.translatable("rune.name.more_hp_priority"));
        registryRune(priority, "less_hp", new PriorityRune(new LessHpPriority()), Text.translatable("rune.name.less_hp_priority"));

        Identifier condition = registryRuneTab("condition");
        registryRune(condition, "hp_percent", new ConditionRune(new HealthPercentCondition()), Text.translatable("rune.name.health_percent_condition"));
        registryRune(condition, "mana_percent", new ConditionRune(new ManaPercentCondition()), Text.translatable("rune.name.mana_percent_condition"));
        registryRune(condition, "counter", new ConditionRune(new CountCondition()), Text.translatable("rune.name.count_condition"));

        MACRO_TAB_IDENTIFIER = registryRuneTab("macro");
    }

    private static void registryRune(Identifier tab, String runePath, Rune rune, Text name) {
        String path = tab.getPath() + "/" + runePath;
        Identifier identifier = new Identifier(SnREngineering.MOD_ID, path);
        Identifier image = new Identifier(SnREngineering.MOD_ID, "textures/gui/rune/" + path + ".png");
        RuneData data = new RuneData(identifier, tab, rune, name, image);
        registryRune(identifier, data);
    }
    private static Identifier registryRuneTab(String path){
        Identifier identifier = new Identifier(SnREngineering.MOD_ID, path);
        return registryRuneTab(identifier);
    }

    public static void registryMacroRune(long id, String name, SpellPattern pattern){
        Identifier identifier = new Identifier(SnREngineering.MOD_ID, String.valueOf(id));
        Identifier image = new Identifier(SnREngineering.MOD_ID, id + "/icon");

        RuneData data = new RuneData(identifier, MACRO_TAB_IDENTIFIER, new MacroRune(pattern), Text.literal(name), image);
        registryRune(identifier, data);
    }

    public static void registryRune(Identifier identifier, RuneData data) {
        Long runeUuid = Utils.longFromIdentifier(identifier);
        runes.put(runeUuid, data);

        IdentifierComparator runesOrder = runesOrderInTab.getOrDefault(data.getTab(), new IdentifierComparator());
        runesOrder.add(identifier);
        runesOrderInTab.put(data.getTab(), runesOrder);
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
    public static RuneData getRuneData(long id) {
        RuneData data = runes.get(id);
        if (data == null)
            return EMPTY_DATA;
        return data;
    }

    public static IdentifierComparator getTabsOrder() {
        return tabsOrder;
    }
    public static IdentifierComparator getRunesOrderInTab(Identifier tab) {
        return runesOrderInTab.get(tab);
    }

    public static List<Identifier> getAllRunes() {
        return runes.values().stream().map(RuneData::getIdentifier).toList();
    }
}
