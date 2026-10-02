package np_mods.snr_engineering.registry;

import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.item.*;
import np_mods.snr_engineering.spell.component.element.Elements;

public class ModItems {
    public static final TestMaterial testMaterial = new TestMaterial();

    public static final RegistryKey<ItemGroup> SNR_GROUP_KEY = RegistryKey.of(Registries.ITEM_GROUP.getKey(), new Identifier(SnREngineering.MOD_ID, "snr_engineering"));
    public static final ItemGroup SNR_GROUP = FabricItemGroup.builder()
            .icon(() -> new ItemStack(ModItems.VENUS_DENUA))
            .displayName(Text.translatable("itemGroup.snr_engineering"))
            .build();

    public static final Item VENUS_DENUA = register(new VenusDenua(testMaterial), "venus_denua");
    public static final Item SPELL_BOOK = register(new SpellBook(), "spell_book");
    public static final Item MACRO_RUNE = register(new MacroRuneItem(), "macro_rune");

    public static final Item ACTION_RUNE_ANNIHILATE = register(new RuneItem( "action/annihilate"), "rune_action_annihilate");
    public static final Item ACTION_RUNE_BREAK = register(new RuneItem( "action/break"), "rune_action_break");
    public static final Item ACTION_RUNE_DAMAGE = register(new RuneItem( "action/damage"), "rune_action_damage");
    public static final Item ACTION_RUNE_EXPLOSION = register(new RuneItem( "action/explosion"), "rune_action_explosion");
    public static final Item ACTION_RUNE_HEAL = register(new RuneItem( "action/heal"), "rune_action_heal");
    public static final Item ACTION_RUNE_IMPULSE = register(new RuneItem( "action/impulse"), "rune_action_impulse");
    public static final Item ACTION_RUNE_PlACE_DIRT = register(new RuneItem( "action/dirt"), "rune_action_dirt");
    public static final Item ACTION_RUNE_PlACE_FIRE = register(new RuneItem( "action/fire"), "rune_action_fire");
    public static final Item ACTION_RUNE_PlACE_WATER = register(new RuneItem( "action/water"), "rune_action_water");
    public static final Item ACTION_RUNE_SHIELD = register(new RuneItem( "action/shield"), "rune_action_shield");
    public static final Item ACTION_RUNE_TELEPORT = register(new RuneItem( "action/teleport"), "rune_action_teleport");
    public static final Item AREA_RUNE_CUBICAL = register(new RuneItem( "area/cubical"), "rune_area_cubical");
    public static final Item AREA_RUNE_PROJECTILE = register(new RuneItem( "area/projectile"), "rune_area_projectile");
    public static final Item AREA_RUNE_RAY = register(new RuneItem( "area/ray"), "rune_area_ray");
    public static final Item AREA_RUNE_RAYCAST = register(new RuneItem( "area/raycast"), "rune_area_raycast");
    public static final Item AREA_RUNE_SELF = register(new RuneItem( "area/self"), "rune_area_self");
    public static final Item AREA_RUNE_SQUARE = register(new RuneItem( "area/square"), "rune_area_square");
    public static final Item CONDITION_RUNE_COUNTER = register(new RuneItem( "condition/counter"), "rune_condition_counter");
    public static final Item CONDITION_RUNE_HP_PERCENT = register(new RuneItem( "condition/hp_percent"), "rune_condition_hp_percent");
    public static final Item CONDITION_RUNE_MANA_PERCENT = register(new RuneItem( "condition/mana_percent"), "rune_condition_mana_percent");
    public static final Item DIRECTION_RUNES_AXIS = register(new RuneItem( "direction/x", "direction/y", "direction/z"), "rune_direction_axis");
    public static final Item DIRECTION_RUNE_NEAREST = register(new RuneItem( "direction/nearest"), "rune_direction_nearest");
    public static final Item DIRECTION_RUNE_RANDOM = register(new RuneItem( "direction/random"), "rune_direction_random");
    public static final Item DIRECTION_RUNE_REDUCTION = register(new RuneItem( "direction/reduction"), "rune_direction_reduction");
    public static final Item DIRECTION_RUNES_ROTATES = register(new RuneItem( "direction/rotate_left", "direction/rotate_up", "direction/rotate_right", "direction/rotate_down"), "rune_direction_rotates");
    public static final Item ELEMENT_RUNE_AIR = register(new RuneItem( "element/air"), "rune_element_air");
    public static final Item ELEMENT_RUNE_EARTH = register(new RuneItem( "element/earth"), "rune_element_earth");
    public static final Item ELEMENT_RUNE_FIRE = register(new RuneItem( "element/fire"), "rune_element_fire");
    public static final Item ELEMENT_RUNE_WATER = register(new RuneItem( "element/water"), "rune_element_water");
    public static final Item MOVE_RUNES_BASIC = register(new RuneItem( "move/right", "move/down", "move/left", "move/up", "move/up_right", "move/up_left", "move/down_right", "move/down_left"), "rune_move_basic");
    public static final Item MOVE_RUNES_BRANCH = register(new RuneItem( "move/left_right", "move/up_down", "move/rhombus"), "rune_move_branch");
    public static final Item MOVE_RUNES_RANDOM = register(new RuneItem( "move/random_up_down", "move/random_left_right"), "rune_move_random");
    public static final Item PRIORITY_RUNE_FARTHEST = register(new RuneItem( "priority/farthest"), "rune_priority_farthest");
    public static final Item PRIORITY_RUNES_HEALTH = register(new RuneItem( "priority/more_hp", "priority/less_hp"), "rune_priority_health");
    public static final Item PRIORITY_RUNE_NEAREST = register(new RuneItem( "priority/nearest"), "rune_priority_nearest");
    public static final Item SPECIAL_RUNE_DELAY = register(new RuneItem( "special/delay"), "rune_special_delay");
    public static final Item SPECIAL_RUNE_MAX_TARGETS = register(new RuneItem( "special/max_targets"), "rune_special_max_targets");
    public static final Item SPECIAL_RUNE_PASSIVE = register(new RuneItem( "special/passive"), "rune_special_passive");
    public static final Item SPECIAL_RUNE_STATIC = register(new RuneItem( "special/static"), "rune_special_static");
    public static final Item TARGET_RUNE_BLOCK = register(new RuneItem( "target/block"), "rune_target_block");
    public static final Item TARGET_RUNE_ENTITY = register(new RuneItem( "target/entity"), "rune_target_entity");
    public static final Item TARGET_RUNE_ITEM = register(new RuneItem( "target/item"), "rune_target_item");
    public static final Item TARGET_RUNE_LIVING_ENTITY = register(new RuneItem( "target/living_entity"), "rune_target_living_entity");
    public static final Item TARGET_RUNE_PLAYER = register(new RuneItem( "target/player"), "rune_target_player");
    public static final Item TECHNICAL_RUNE_STOP = register(new RuneItem( "technical/stop"), "rune_technical_stop");

    public static final Item INLAY_TEMPLATE = register(new InlayTemplateItem(), "inlay_template");

    public static final Item EMPTY_MANASTONE_MONOCLE = register(new ManaconductiveItem(), "empty_manastone_monocle");
    public static final Item EMPTY_MANASTONE_NECKLACE = register(new ManaconductiveItem(), "empty_manastone_necklace");
    public static final Item EMPTY_MANASTONE_RING = register(new ManaconductiveItem(), "empty_manastone_ring");
    public static final Item AIR_MANASTONE = register(new Item(new FabricItemSettings().maxCount(64)), "air_manastone");
    public static final Item AIR_MANASTONE_MONOCLE = register(new ElementTrinketItem(Elements.AIR, 25, 0), "air_manastone_monocle");
    public static final Item AIR_MANASTONE_NECKLACE = register(new ElementTrinketItem(Elements.AIR, 25, 0), "air_manastone_necklace");
    public static final Item AIR_MANASTONE_RING  = register(new ElementTrinketItem(Elements.AIR, 25, 0), "air_manastone_ring");
    public static final Item EARTH_MANASTONE = register(new Item(new FabricItemSettings().maxCount(64)), "earth_manastone");
    public static final Item EARTH_MANASTONE_MONOCLE = register(new ElementTrinketItem(Elements.EARTH, 25, 0), "earth_manastone_monocle");
    public static final Item EARTH_MANASTONE_NECKLACE = register(new ElementTrinketItem(Elements.EARTH, 25, 0), "earth_manastone_necklace");
    public static final Item EARTH_MANASTONE_RING = register(new ElementTrinketItem(Elements.EARTH, 25, 0), "earth_manastone_ring");
    public static final Item FIRE_MANASTONE = register(new Item(new FabricItemSettings().maxCount(64)), "fire_manastone");
    public static final Item FIRE_MANASTONE_MONOCLE = register(new ElementTrinketItem(Elements.FIRE, 25, 0), "fire_manastone_monocle");
    public static final Item FIRE_MANASTONE_NECKLACE = register(new ElementTrinketItem(Elements.FIRE, 25, 0), "fire_manastone_necklace");
    public static final Item FIRE_MANASTONE_RING = register(new ElementTrinketItem(Elements.FIRE, 25, 0), "fire_manastone_ring");
    public static final Item WATER_MANASTONE = register(new Item(new FabricItemSettings().maxCount(64)), "water_manastone");
    public static final Item WATER_MANASTONE_MONOCLE = register(new ElementTrinketItem(Elements.WATER, 25, 0), "water_manastone_monocle");
    public static final Item WATER_MANASTONE_NECKLACE = register(new ElementTrinketItem(Elements.WATER, 25, 0), "water_manastone_necklace");
    public static final Item WATER_MANASTONE_RING = register(new ElementTrinketItem(Elements.WATER, 25, 0), "water_manastone_ring");

    public static void initialize() {
        Registry.register(Registries.ITEM_GROUP, SNR_GROUP_KEY, SNR_GROUP);
        ItemGroupEvents.modifyEntriesEvent(SNR_GROUP_KEY).register(itemGroup -> {
            itemGroup.add(VENUS_DENUA);
            itemGroup.add(SPELL_BOOK);
            itemGroup.add(MACRO_RUNE);

            itemGroup.add(INLAY_TEMPLATE);

            itemGroup.add(EMPTY_MANASTONE_MONOCLE);
            itemGroup.add(EMPTY_MANASTONE_NECKLACE);
            itemGroup.add(EMPTY_MANASTONE_RING);

            itemGroup.add(AIR_MANASTONE);
            itemGroup.add(EARTH_MANASTONE);
            itemGroup.add(FIRE_MANASTONE);
            itemGroup.add(WATER_MANASTONE);
            itemGroup.add(AIR_MANASTONE_MONOCLE);
            itemGroup.add(EARTH_MANASTONE_MONOCLE);
            itemGroup.add(FIRE_MANASTONE_MONOCLE);
            itemGroup.add(WATER_MANASTONE_MONOCLE);
            itemGroup.add(AIR_MANASTONE_NECKLACE);
            itemGroup.add(EARTH_MANASTONE_NECKLACE);
            itemGroup.add(FIRE_MANASTONE_NECKLACE);
            itemGroup.add(WATER_MANASTONE_NECKLACE);
            itemGroup.add(AIR_MANASTONE_RING);
            itemGroup.add(EARTH_MANASTONE_RING);
            itemGroup.add(FIRE_MANASTONE_RING);
            itemGroup.add(WATER_MANASTONE_RING);

            itemGroup.add(TECHNICAL_RUNE_STOP);

            itemGroup.add(MOVE_RUNES_BASIC);
            itemGroup.add(MOVE_RUNES_BRANCH);
            itemGroup.add(MOVE_RUNES_RANDOM);

            itemGroup.add(ACTION_RUNE_DAMAGE);
            itemGroup.add(ACTION_RUNE_SHIELD);
            itemGroup.add(ACTION_RUNE_HEAL);
            itemGroup.add(ACTION_RUNE_BREAK);
            itemGroup.add(ACTION_RUNE_PlACE_DIRT);
            itemGroup.add(ACTION_RUNE_PlACE_FIRE);
            itemGroup.add(ACTION_RUNE_PlACE_WATER);
            itemGroup.add(ACTION_RUNE_IMPULSE);
            itemGroup.add(ACTION_RUNE_TELEPORT);
            itemGroup.add(ACTION_RUNE_ANNIHILATE);
            itemGroup.add(ACTION_RUNE_EXPLOSION);

            itemGroup.add(AREA_RUNE_SELF);
            itemGroup.add(AREA_RUNE_RAYCAST);
            itemGroup.add(AREA_RUNE_RAY);
            itemGroup.add(AREA_RUNE_PROJECTILE);
            itemGroup.add(AREA_RUNE_SQUARE);
            itemGroup.add(AREA_RUNE_CUBICAL);

            itemGroup.add(TARGET_RUNE_PLAYER);
            itemGroup.add(TARGET_RUNE_LIVING_ENTITY);
            itemGroup.add(TARGET_RUNE_ITEM);
            itemGroup.add(TARGET_RUNE_ENTITY);
            itemGroup.add(TARGET_RUNE_BLOCK);

            itemGroup.add(DIRECTION_RUNES_AXIS);
            itemGroup.add(DIRECTION_RUNES_ROTATES);
            itemGroup.add(DIRECTION_RUNE_NEAREST);
            itemGroup.add(DIRECTION_RUNE_RANDOM);
            itemGroup.add(DIRECTION_RUNE_REDUCTION);

            itemGroup.add(SPECIAL_RUNE_DELAY);
            itemGroup.add(SPECIAL_RUNE_MAX_TARGETS);
            itemGroup.add(SPECIAL_RUNE_STATIC);
            itemGroup.add(SPECIAL_RUNE_PASSIVE);

            itemGroup.add(CONDITION_RUNE_HP_PERCENT);
            itemGroup.add(CONDITION_RUNE_MANA_PERCENT);
            itemGroup.add(CONDITION_RUNE_COUNTER);

            itemGroup.add(PRIORITY_RUNE_NEAREST);
            itemGroup.add(PRIORITY_RUNE_FARTHEST);
            itemGroup.add(PRIORITY_RUNES_HEALTH);

            itemGroup.add(ELEMENT_RUNE_AIR);
            itemGroup.add(ELEMENT_RUNE_EARTH);
            itemGroup.add(ELEMENT_RUNE_FIRE);
            itemGroup.add(ELEMENT_RUNE_WATER);
        });
    }

    public static Item register(Item item, String id) {
        Identifier itemID = new Identifier(SnREngineering.MOD_ID, id);

        return Registry.register(Registries.ITEM, itemID, item);
    }
}
