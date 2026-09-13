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
        registryRune(technical, "start", new StartRune());
        START_DATA = getRuneData(new Identifier(SnREngineering.MOD_ID, "technical/start"));
        registryRune(technical, "empty", new EmptyRune());
        EMPTY_DATA = getRuneData(new Identifier(SnREngineering.MOD_ID, "technical/empty"));
        registryRune(technical, "exit", new ExitRune());
        EXIT_DATA = getRuneData(new Identifier(SnREngineering.MOD_ID, "technical/exit"));
        registryRune(technical, "stop", new StopRune());

        Identifier move = registryRuneTab("move");
        registryRune(move, "right", new DefaultMoveRune(new DefaultMove(List.of(new Vector2i(1, 0)))));
        registryRune(move, "down", new DefaultMoveRune(new DefaultMove(List.of(new Vector2i(0, 1)))));
        registryRune(move, "left", new DefaultMoveRune(new DefaultMove(List.of(new Vector2i(-1, 0)))));
        registryRune(move, "up", new DefaultMoveRune(new DefaultMove(List.of(new Vector2i(0, -1)))));
        registryRune(move, "up_right", new DefaultMoveRune(new DefaultMove(List.of(new Vector2i(1, -1)))));
        registryRune(move, "down_right", new DefaultMoveRune(new DefaultMove(List.of(new Vector2i(1, 1)))));
        registryRune(move, "down_left", new DefaultMoveRune(new DefaultMove(List.of(new Vector2i(-1, 1)))));
        registryRune(move, "up_left", new DefaultMoveRune(new DefaultMove(List.of(new Vector2i(-1, -1)))));
        registryRune(move, "left_right", new DefaultMoveRune(new DefaultMove(List.of(new Vector2i(1, 0), new Vector2i(-1, 0)))));
        registryRune(move, "up_down", new DefaultMoveRune(new DefaultMove(List.of(new Vector2i(0, 1), new Vector2i(0, -1)))));
        registryRune(move, "rhombus", new DefaultMoveRune(new DefaultMove(List.of(new Vector2i(1, 0), new Vector2i(-1, 0), new Vector2i(0, 1), new Vector2i(0, -1)))));
        registryRune(move, "random_up_down", new RandomMoveRune(new RandomTwoPathsMove(new Vector2i(0, 1), new Vector2i(0, -1))));
        registryRune(move, "random_left_right", new RandomMoveRune(new RandomTwoPathsMove(new Vector2i(1, 0), new Vector2i(-1, 0))));

        Identifier action = registryRuneTab("action");
        registryRune(action, "damage", new ActionRune(new DamageAction()));
        registryRune(action, "heal", new ActionRune(new HealAction()));
        registryRune(action, "break", new ActionRune(new BreakBlockAction()));
        registryRune(action, "annihilate", new ActionRune(new AnnihilateAction()));
        registryRune(action, "dirt", new ActionRune(new DirtPlaceAction()));
        registryRune(action, "explosion", new ActionRune(new ExplosionAction()));
        registryRune(action, "teleport", new ActionRune(new TeleportAction()));
        registryRune(action, "fire", new ActionRune(new FirePlaceAction()));
        registryRune(action, "water", new ActionRune(new WaterPlaceAction()));
        registryRune(action, "impulse", new ActionRune(new ImpulseAction()));
        registryRune(action, "shield", new ActionRune(new ShieldAction()));

        Identifier area = registryRuneTab("area");
        registryRune(area, "self", new AreaRune(new SelfArea()));
        registryRune(area, "raycast", new AreaRune(new RayCastArea()));
        registryRune(area, "ray", new AreaRune(new RayArea()));
        registryRune(area, "projectile", new AreaRune(new ProjectileArea()));
        registryRune(area, "square", new AreaRune(new SquareArea()));
        registryRune(area, "cubical", new AreaRune(new CubicalArea()));

        Identifier direction = registryRuneTab("direction");
        registryRune(direction, "x", new DirectionModifierRune(new XAxisDirection()));
        registryRune(direction, "y", new DirectionModifierRune(new YAxisDirection()));
        registryRune(direction, "z", new DirectionModifierRune(new ZAxisDirection()));
        registryRune(direction, "reduction", new DirectionModifierRune(new ToAxisDirection()));
        registryRune(direction, "rotate_right", new DirectionModifierRune(new RotateRightDirection()));
        registryRune(direction, "rotate_left", new DirectionModifierRune(new RotateLeftDirection()));
        registryRune(direction, "rotate_up", new DirectionModifierRune(new MoveUpDirection()));
        registryRune(direction, "rotate_down", new DirectionModifierRune(new MoveDownDirection()));
        registryRune(direction, "nearest", new DirectionModifierRune(new NearestTargetDirection()));
        registryRune(direction, "random", new DirectionModifierRune(new RandomDirection()));

        Identifier special = registryRuneTab("special");
        registryRune(special, "delay", new DelayRune());
        registryRune(special, "max_targets", new MaxTargetsRune());
        registryRune(special, "static", new StaticConsumptionRune());
        registryRune(special, "passive", new PassiveRune());

        Identifier element = registryRuneTab("element");
        registryRune(element, "fire", new ElementRune(Elements.FIRE));
        registryRune(element, "air", new ElementRune(Elements.AIR));
        registryRune(element, "earth", new ElementRune(Elements.EARTH));
        registryRune(element, "water", new ElementRune(Elements.WATER));

        Identifier target = registryRuneTab("target");
        registryRune(target, "block", new TargetTypeRune(new SpellTargetType(SpellTargetType.BLOCK_CONSEQUENCES)));
        registryRune(target, "player", new TargetTypeRune(new SpellTargetType(SpellTargetType.PLAYER_CONSEQUENCES)));
        registryRune(target, "living_entity", new TargetTypeRune(new SpellTargetType(SpellTargetType.LIVING_ENTITY_CONSEQUENCES)));
        registryRune(target, "item", new TargetTypeRune(new SpellTargetType(SpellTargetType.ITEM_CONSEQUENCES)));
        registryRune(target, "entity", new TargetTypeRune(new SpellTargetType(SpellTargetType.ENTITY_CONSEQUENCES)));

        Identifier priority = registryRuneTab("priority");
        registryRune(priority, "nearest", new PriorityRune(new NearestPriority()));
        registryRune(priority, "farthest", new PriorityRune(new FarthestPriority()));
        registryRune(priority, "more_hp", new PriorityRune(new MoreHpPriority()));
        registryRune(priority, "less_hp", new PriorityRune(new LessHpPriority()));

        Identifier condition = registryRuneTab("condition");
        registryRune(condition, "hp_percent", new ConditionRune(new HealthPercentCondition()));
        registryRune(condition, "mana_percent", new ConditionRune(new ManaPercentCondition()));
        registryRune(condition, "counter", new ConditionRune(new CountCondition()));

        MACRO_TAB_IDENTIFIER = registryRuneTab("macro");
    }

    private static void registryRune(Identifier tab, String runePath, Rune rune) {
        String path = tab.getPath() + "/" + runePath;
        Identifier identifier = new Identifier(SnREngineering.MOD_ID, path);
        Identifier image = new Identifier(SnREngineering.MOD_ID, "textures/gui/rune/" + path + ".png");
        Text name = Text.translatable("rune.name." + tab.getPath() + "." + runePath);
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
