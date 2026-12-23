package np_mods.snr_engineering.spell;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.registry.internal.RuneRepresentableTypes;
import np_mods.snr_engineering.spell.component.area.NoArea;
import np_mods.snr_engineering.spell.component.area.SpellArea;
import np_mods.snr_engineering.spell.component.action.SpellAction;
import np_mods.snr_engineering.spell.component.condition.SpellCondition;
import np_mods.snr_engineering.spell.component.element.Element;
import np_mods.snr_engineering.spell.component.element.Elements;
import np_mods.snr_engineering.spell.component.mana.ManaConsumable;
import np_mods.snr_engineering.spell.component.mana.ManaConsumptionType;
import np_mods.snr_engineering.spell.component.target.SpellTarget;
import np_mods.snr_engineering.spell.processing.CastData;
import np_mods.snr_engineering.spell.serializer.RuneRepresentableSerializer;
import np_mods.snr_engineering.util.NbtStateSerializable;

import java.util.*;

public class Spell implements ManaConsumable, NbtStateSerializable {
    private static final RuneRepresentableSerializer runeRepresentableSerializer = new RuneRepresentableSerializer();

    List<SpellAction> actions = new ArrayList<>();
    List<Spell> childSpells = new ArrayList<>();
    SpellArea area = (SpellArea) RuneRepresentableTypes.get(new Identifier(SnREngineering.MOD_ID, "area/no_area"));

    boolean isPassive = false;

    List<SpellCondition> conditions = new ArrayList<>();

    Element element = Elements.NO_ELEMENT;
    ManaConsumptionType manaConsumptionType = ManaConsumptionType.DYNAMIC;

    int tickDelay = 0;

    boolean isComplete() {
        return !(area instanceof NoArea);
    }

    public Element getElement() {
        return element.clone();
    }
    public SpellArea getArea() {
        return area.clone();
    }
    public List<Spell> getChildSpells() {
        return Collections.unmodifiableList(childSpells);
    }
    public List<SpellAction> getActions() {
        return Collections.unmodifiableList(actions);
    }
    public int getTickDelay() {
        return tickDelay;
    }
    public boolean isPassive() {
        return isPassive;
    }

    public void addChildSpell(Spell child) {
        childSpells.add(child);
    }
    public void addAction(SpellAction action) {
        actions.add(action);
    }

    public boolean isConditionsMet(CastData castData, SpellTarget source) {
        for (SpellCondition condition : conditions) {
            if (!condition.isMet(castData, source)) return false;
        }
        return true;
    }

    public void spendPreCastMana(CastData castData) {
        if (manaConsumptionType == ManaConsumptionType.STATIC)
            this.spentMana(element, castData);
        if (manaConsumptionType == ManaConsumptionType.DYNAMIC)
            area.spentMana(element, castData);
    }
    public void spendMidCastMana(CastData castData, Set<SpellTarget> targets, SpellAction action) {
        if (manaConsumptionType == ManaConsumptionType.DYNAMIC) {
            for (SpellTarget target : targets) {
                CastData cloneData = castData.clone();
                cloneData.setTarget(target);
                action.spentMana(element, cloneData);
            }
        }
    }

    @Override
    public double getManaCost(CastData castData) {
        double actionsManaCost = 0;
        for (SpellAction action : actions) {
            actionsManaCost += action.getStaticManaCost(castData);
        }
        for (Spell spell : childSpells) {
            actionsManaCost += spell.getManaCost(castData);
        }
        return (area.getManaCost(castData) + (double) ((area.getMaxTargets() + 1) / 2) * actionsManaCost);
    }

    public void printSpell() {
        System.out.println();
        System.out.println(this);
        System.out.println("Actions: {");
        actions.forEach(d -> System.out.println("    " + d.getClass().getSimpleName()));
        System.out.println("}");
        System.out.println("ChildSpells: {");
        childSpells.forEach(d -> System.out.println("    " + d));
        //childSpells.forEach(Spell::printSpell);
        System.out.println("}");
        System.out.println("Area: " + area);
        area.printParams();
        System.out.println("Element: " + element);
        System.out.println("ManaConsumption: " + manaConsumptionType);
        System.out.println("Delay: " + tickDelay);
        System.out.println();
    }

    @Override
    public NbtCompound makeStateCompound() {
        NbtCompound compound = new NbtCompound();
        compound.put("area", runeRepresentableSerializer.makeCompound(area));
        compound.putBoolean("passive", isPassive);
        NbtList conditionsList = new NbtList();
        for (SpellCondition condition : conditions) {
            conditionsList.add(runeRepresentableSerializer.makeCompound(condition));
        }
        compound.put("conditions", conditionsList);
        compound.putString("element", element.getId());
        compound.putString("consumption_type", manaConsumptionType.name());
        compound.putInt("delay", tickDelay);

        return compound;
    }

    @Override
    public void loadStateFrom(NbtCompound compound) {
        area = (SpellArea) runeRepresentableSerializer.makeObject(compound.getCompound("area"));
        isPassive = compound.getBoolean("passive");
        NbtList conditionList = compound.getList("conditions", NbtElement.COMPOUND_TYPE);
        for (NbtElement conditionCompound : conditionList) {
            conditions.add((SpellCondition) runeRepresentableSerializer.makeObject((NbtCompound) conditionCompound));
        }
        element = Elements.getElement(compound.getString("element"));
        manaConsumptionType = ManaConsumptionType.valueOf(compound.getString("consumption_type"));
        tickDelay = compound.getInt("delay");
    }
}