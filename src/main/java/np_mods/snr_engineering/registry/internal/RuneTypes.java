package np_mods.snr_engineering.registry.internal;

import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.spell.component.action.SpellAction;
import np_mods.snr_engineering.spell.component.area.SpellArea;
import np_mods.snr_engineering.spell.component.condition.SpellCondition;
import np_mods.snr_engineering.spell.component.direction.DirectionModifier;
import np_mods.snr_engineering.spell.component.element.Elements;
import np_mods.snr_engineering.spell.component.move.DefaultMove;
import np_mods.snr_engineering.spell.component.move.RandomTwoPathsMove;
import np_mods.snr_engineering.spell.component.priority.TargetPriority;
import np_mods.snr_engineering.spell.component.target.SpellTargetType;
import np_mods.snr_engineering.spell.pattern.SpellPattern;
import np_mods.snr_engineering.spell.pattern.rune.Rune;
import np_mods.snr_engineering.spell.pattern.rune.RuneData;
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

import java.util.*;

public class RuneTypes {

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
        registryRune(move, "right", new DefaultMoveRune((DefaultMove) RuneRepresentableTypes.get("move/right")));
        registryRune(move, "down", new DefaultMoveRune((DefaultMove) RuneRepresentableTypes.get("move/down")));
        registryRune(move, "left", new DefaultMoveRune((DefaultMove) RuneRepresentableTypes.get("move/left")));
        registryRune(move, "up", new DefaultMoveRune((DefaultMove) RuneRepresentableTypes.get("move/up")));
        registryRune(move, "up_right", new DefaultMoveRune((DefaultMove) RuneRepresentableTypes.get("move/up_right")));
        registryRune(move, "down_right", new DefaultMoveRune((DefaultMove) RuneRepresentableTypes.get("move/down_right")));
        registryRune(move, "down_left", new DefaultMoveRune((DefaultMove) RuneRepresentableTypes.get("move/down_left")));
        registryRune(move, "up_left", new DefaultMoveRune((DefaultMove) RuneRepresentableTypes.get("move/up_left")));
        registryRune(move, "left_right", new DefaultMoveRune((DefaultMove) RuneRepresentableTypes.get("move/left_right")));
        registryRune(move, "up_down", new DefaultMoveRune((DefaultMove) RuneRepresentableTypes.get("move/up_down")));
        registryRune(move, "rhombus", new DefaultMoveRune((DefaultMove) RuneRepresentableTypes.get("move/rhombus")));
        registryRune(move, "random_up_down", new RandomMoveRune((RandomTwoPathsMove) RuneRepresentableTypes.get("move/random_up_down")));
        registryRune(move, "random_left_right", new RandomMoveRune((RandomTwoPathsMove) RuneRepresentableTypes.get("move/random_left_right")));

        Identifier action = registryRuneTab("action");
        registryRune(action, "damage", new ActionRune((SpellAction) RuneRepresentableTypes.get("action/damage")));
        registryRune(action, "heal", new ActionRune((SpellAction) RuneRepresentableTypes.get("action/heal")));
        registryRune(action, "break", new ActionRune((SpellAction) RuneRepresentableTypes.get("action/break")));
        registryRune(action, "annihilate", new ActionRune((SpellAction) RuneRepresentableTypes.get("action/annihilate")));
        registryRune(action, "dirt", new ActionRune((SpellAction) RuneRepresentableTypes.get("action/dirt")));
        registryRune(action, "explosion", new ActionRune((SpellAction) RuneRepresentableTypes.get("action/explosion")));
        registryRune(action, "teleport", new ActionRune((SpellAction) RuneRepresentableTypes.get("action/teleport")));
        registryRune(action, "fire", new ActionRune((SpellAction) RuneRepresentableTypes.get("action/fire")));
        registryRune(action, "water", new ActionRune((SpellAction) RuneRepresentableTypes.get("action/water")));
        registryRune(action, "impulse", new ActionRune((SpellAction) RuneRepresentableTypes.get("action/impulse")));
        registryRune(action, "shield", new ActionRune((SpellAction) RuneRepresentableTypes.get("action/shield")));

        Identifier area = registryRuneTab("area");
        registryRune(area, "self", new AreaRune((SpellArea) RuneRepresentableTypes.get("area/self")));
        registryRune(area, "raycast", new AreaRune((SpellArea) RuneRepresentableTypes.get("area/raycast")));
        registryRune(area, "ray", new AreaRune((SpellArea) RuneRepresentableTypes.get("area/ray")));
        registryRune(area, "projectile", new AreaRune((SpellArea) RuneRepresentableTypes.get("area/projectile")));
        registryRune(area, "square", new AreaRune((SpellArea) RuneRepresentableTypes.get("area/square")));
        registryRune(area, "cubical", new AreaRune((SpellArea) RuneRepresentableTypes.get("area/cubical")));

        Identifier direction = registryRuneTab("direction");
        registryRune(direction, "x", new DirectionModifierRune((DirectionModifier) RuneRepresentableTypes.get("direction/x")));
        registryRune(direction, "y", new DirectionModifierRune((DirectionModifier) RuneRepresentableTypes.get("direction/y")));
        registryRune(direction, "z", new DirectionModifierRune((DirectionModifier) RuneRepresentableTypes.get("direction/z")));
        registryRune(direction, "reduction", new DirectionModifierRune((DirectionModifier) RuneRepresentableTypes.get("direction/reduction")));
        registryRune(direction, "rotate_right", new DirectionModifierRune((DirectionModifier) RuneRepresentableTypes.get("direction/rotate_right")));
        registryRune(direction, "rotate_left", new DirectionModifierRune((DirectionModifier) RuneRepresentableTypes.get("direction/rotate_left")));
        registryRune(direction, "rotate_up", new DirectionModifierRune((DirectionModifier) RuneRepresentableTypes.get("direction/rotate_up")));
        registryRune(direction, "rotate_down", new DirectionModifierRune((DirectionModifier) RuneRepresentableTypes.get("direction/rotate_down")));
        registryRune(direction, "nearest", new DirectionModifierRune((DirectionModifier) RuneRepresentableTypes.get("direction/nearest")));
        registryRune(direction, "random", new DirectionModifierRune((DirectionModifier) RuneRepresentableTypes.get("direction/random")));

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
        registryRune(target, "block", new TargetTypeRune((SpellTargetType) RuneRepresentableTypes.get("target/block")));
        registryRune(target, "player", new TargetTypeRune((SpellTargetType) RuneRepresentableTypes.get("target/player")));
        registryRune(target, "living_entity", new TargetTypeRune((SpellTargetType) RuneRepresentableTypes.get("target/living_entity")));
        registryRune(target, "item", new TargetTypeRune((SpellTargetType) RuneRepresentableTypes.get("target/item")));
        registryRune(target, "entity", new TargetTypeRune((SpellTargetType) RuneRepresentableTypes.get("target/entity")));

        Identifier priority = registryRuneTab("priority");
        registryRune(priority, "nearest", new PriorityRune((TargetPriority) RuneRepresentableTypes.get("priority/nearest")));
        registryRune(priority, "farthest", new PriorityRune((TargetPriority) RuneRepresentableTypes.get("priority/farthest")));
        registryRune(priority, "more_hp", new PriorityRune((TargetPriority) RuneRepresentableTypes.get("priority/more_hp")));
        registryRune(priority, "less_hp", new PriorityRune((TargetPriority) RuneRepresentableTypes.get("priority/less_hp")));

        Identifier condition = registryRuneTab("condition");
        registryRune(condition, "hp_percent", new ConditionRune((SpellCondition) RuneRepresentableTypes.get("condition/hp_percent")));
        registryRune(condition, "mana_percent", new ConditionRune((SpellCondition) RuneRepresentableTypes.get("condition/mana_percent")));
        registryRune(condition, "counter", new ConditionRune((SpellCondition) RuneRepresentableTypes.get("condition/counter")));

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
        return data.clone();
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
