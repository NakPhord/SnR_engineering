package np_mods.snr_engineering.registry.internal;

import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.spell.component.RuneRepresentable;
import np_mods.snr_engineering.spell.component.action.cases.*;
import np_mods.snr_engineering.spell.component.area.NoArea;
import np_mods.snr_engineering.spell.component.area.cases.*;
import np_mods.snr_engineering.spell.component.condition.cases.CountCondition;
import np_mods.snr_engineering.spell.component.condition.cases.HealthPercentCondition;
import np_mods.snr_engineering.spell.component.condition.cases.ManaPercentCondition;
import np_mods.snr_engineering.spell.component.direction.cases.*;
import np_mods.snr_engineering.spell.component.move.DefaultMove;
import np_mods.snr_engineering.spell.component.move.RandomTwoPathsMove;
import np_mods.snr_engineering.spell.component.priority.cases.FarthestPriority;
import np_mods.snr_engineering.spell.component.priority.cases.LessHpPriority;
import np_mods.snr_engineering.spell.component.priority.cases.MoreHpPriority;
import np_mods.snr_engineering.spell.component.priority.cases.NearestPriority;
import np_mods.snr_engineering.spell.component.target.SpellTargetType;
import org.joml.Vector2i;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RuneRepresentableTypes {
    private static final Map<Identifier, RuneRepresentable> runeRepresentableMap = new HashMap<>();

    static {
        registry("default", new RuneRepresentable());

        registry("move/right", new DefaultMove(List.of(new Vector2i(1, 0))));
        registry("move/down", new DefaultMove(List.of(new Vector2i(0, 1))));
        registry("move/left", new DefaultMove(List.of(new Vector2i(-1, 0))));
        registry("move/up", new DefaultMove(List.of(new Vector2i(0, -1))));
        registry("move/up_right", new DefaultMove(List.of(new Vector2i(1, -1))));
        registry("move/down_right", new DefaultMove(List.of(new Vector2i(1, 1))));
        registry("move/down_left", new DefaultMove(List.of(new Vector2i(-1, 1))));
        registry("move/up_left", new DefaultMove(List.of(new Vector2i(-1, -1))));
        registry("move/left_right", new DefaultMove(List.of(new Vector2i(1, 0), new Vector2i(-1, 0))));
        registry("move/up_down", new DefaultMove(List.of(new Vector2i(0, 1), new Vector2i(0, -1))));
        registry("move/rhombus", new DefaultMove(List.of(new Vector2i(1, 0), new Vector2i(-1, 0), new Vector2i(0, 1), new Vector2i(0, -1))));
        registry("move/random_up_down", new RandomTwoPathsMove(new Vector2i(0, 1), new Vector2i(0, -1)));
        registry("move/random_left_right", new RandomTwoPathsMove(new Vector2i(1, 0), new Vector2i(-1, 0)));

        registry("action/damage", new DamageAction());
        registry("action/heal", new HealAction());
        registry("action/break", new BreakBlockAction());
        registry("action/annihilate", new AnnihilateAction());
        registry("action/dirt", new DirtPlaceAction());
        registry("action/explosion", new ExplosionAction());
        registry("action/teleport", new TeleportAction());
        registry("action/fire", new FirePlaceAction());
        registry("action/water", new WaterPlaceAction());
        registry("action/impulse", new ImpulseAction());
        registry("action/shield", new ShieldAction());

        registry("area/no_area", new NoArea());
        registry("area/self", new SelfArea());
        registry("area/raycast", new RayCastArea());
        registry("area/ray", new RayArea());
        registry("area/projectile", new ProjectileArea());
        registry("area/square", new SquareArea());
        registry("area/cubical", new CubicalArea());

        registry("direction/x", new XAxisDirection());
        registry("direction/y", new YAxisDirection());
        registry("direction/z", new ZAxisDirection());
        registry("direction/reduction", new ToAxisDirection());
        registry("direction/rotate_right", new RotateRightDirection());
        registry("direction/rotate_left", new RotateLeftDirection());
        registry("direction/rotate_up", new MoveUpDirection());
        registry("direction/rotate_down", new MoveDownDirection());
        registry("direction/nearest", new NearestTargetDirection());
        registry("direction/random", new RandomDirection());

        registry("target/block", new SpellTargetType(SpellTargetType.BLOCK_CONSEQUENCES));
        registry("target/player", new SpellTargetType(SpellTargetType.PLAYER_CONSEQUENCES));
        registry("target/living_entity", new SpellTargetType(SpellTargetType.LIVING_ENTITY_CONSEQUENCES));
        registry("target/item", new SpellTargetType(SpellTargetType.ITEM_CONSEQUENCES));
        registry("target/entity", new SpellTargetType(SpellTargetType.ENTITY_CONSEQUENCES));

        registry("priority/nearest", new NearestPriority());
        registry("priority/farthest", new FarthestPriority());
        registry("priority/more_hp", new MoreHpPriority());
        registry("priority/less_hp", new LessHpPriority());

        registry("condition/hp_percent", new HealthPercentCondition());
        registry("condition/mana_percent", new ManaPercentCondition());
        registry("condition/counter", new CountCondition());
    }

    private static void registry(String id, RuneRepresentable runeRepresentable) {
        registry(new Identifier(SnREngineering.MOD_ID, id), runeRepresentable);
    }

    public static void registry(Identifier identifier, RuneRepresentable runeRepresentable) {
        runeRepresentable.setIdentifier(identifier);
        runeRepresentableMap.put(identifier, runeRepresentable);
    }

    static RuneRepresentable get(String id) {
        return runeRepresentableMap.get(new Identifier(SnREngineering.MOD_ID, id)).clone();
    }

    public static RuneRepresentable get(Identifier identifier) {
        return runeRepresentableMap.get(identifier).clone();
    }
}
