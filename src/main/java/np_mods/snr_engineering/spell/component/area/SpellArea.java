package np_mods.snr_engineering.spell.component.area;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import np_mods.snr_engineering.spell.processing.CastData;
import np_mods.snr_engineering.spell.component.RuneRepresentable;
import np_mods.snr_engineering.spell.component.direction.DirectionModifier;
import np_mods.snr_engineering.spell.component.mana.ManaConsumable;
import np_mods.snr_engineering.spell.component.priority.TargetPriority;
import np_mods.snr_engineering.spell.component.priority.TargetPriorityComparator;
import np_mods.snr_engineering.spell.component.target.SpellTarget;
import np_mods.snr_engineering.spell.component.target.SpellTargetType;
import np_mods.snr_engineering.spell.component.RuneRepresentableSerializer;

import java.util.*;

public abstract class SpellArea extends RuneRepresentable implements Cloneable, ManaConsumable {

    private static final RuneRepresentableSerializer runeRepresentableSerializer = new RuneRepresentableSerializer();
    public static final int INFINITE = Integer.MAX_VALUE / 2;
    protected static final int INSTANT = 0;

    private int maxTargets, maxTargetsPerTick;

    protected SpellTargetType targetType;
    private List<TargetPriority> priorities = new ArrayList<>();
    private List<DirectionModifier> directionModifiers = new ArrayList<>();

    public SpellArea () {
        this.targetType = new SpellTargetType();
        maxTargets = INFINITE;
        maxTargetsPerTick = INFINITE;
    }

    public List<DirectionModifier> getDirectionModifiers() {
        return Collections.unmodifiableList(directionModifiers);
    }

    public int getMaxTargets() {
        return maxTargets;
    }
    public void setMaxTargets(int maxTargets, int maxTargetsPerTick) {
        this.maxTargets = maxTargets;
        this.maxTargetsPerTick = maxTargetsPerTick;
    }

    public void setTargetType(SpellTargetType type) {
        this.targetType = type;
    }
    public void setPriorities(List<TargetPriority> priorities) {
        this.priorities = priorities;
    }
    public void setDirectionModifiers(List<DirectionModifier> directionModifiers) {
        this.directionModifiers = directionModifiers;
    }

    public abstract int getDuration();

    public Set<SpellTarget> getTargets(SpellTarget origin, int tick, AreaContext context) {
        if (maxTargets != INFINITE && maxTargets <= context.getTargetsAmount())
            return Set.of();

        Set<SpellTarget> rawTargets = getRawTargets(origin, tick, context);
        TargetPriorityComparator comparator = new TargetPriorityComparator(priorities, context.getStart());

        if (maxTargetsPerTick != INFINITE) {
            if (rawTargets.size() > maxTargetsPerTick) {
                List<SpellTarget> targetList = new ArrayList<>(rawTargets);
                Collections.shuffle(targetList);
                targetList.sort(comparator);
                rawTargets = new HashSet<>(targetList.subList(0, maxTargetsPerTick));
            }
        }

        if (maxTargets == INFINITE || maxTargets >= context.getTargetsAmount() + rawTargets.size()) {
            context.setTargetsAmount(context.getTargetsAmount() + rawTargets.size());
            return rawTargets;
        }

        int restTargetsAmount = maxTargets - context.getTargetsAmount();
        context.setTargetsAmount(maxTargets);

        List<SpellTarget> targetList = new ArrayList<>(rawTargets);
        Collections.shuffle(targetList);
        targetList.sort(comparator);
        return new HashSet<>(targetList.subList(0, restTargetsAmount));
    }

    protected abstract Set<SpellTarget> getRawTargets(SpellTarget origin, int tick, AreaContext context);

    @Override
    public double getManaCost(CastData data) {
        double mana = getSelfManaCost(data);
        for (DirectionModifier modifier : directionModifiers) mana += modifier.getManaCost(data);
        for (TargetPriority priority : priorities) mana += priority.getManaCost(data);
        return mana;
    }

    protected abstract double getSelfManaCost(CastData data);

    public void copyStateFrom(SpellArea anotherArea) {
        maxTargets = anotherArea.maxTargets;
        maxTargetsPerTick = anotherArea.maxTargetsPerTick;
        targetType = anotherArea.targetType.clone();
        priorities = new ArrayList<>(anotherArea.priorities);
        directionModifiers = new ArrayList<>(anotherArea.directionModifiers);
    }

    @Override
    public SpellArea clone() {
        SpellArea clone = (SpellArea) super.clone();
        clone.targetType = targetType.clone();
        clone.maxTargets = maxTargets;
        clone.maxTargetsPerTick = maxTargetsPerTick;
        clone.directionModifiers = new ArrayList<>(directionModifiers);
        clone.priorities = new ArrayList<>(priorities);
        return clone;
    }

    @Override
    public NbtCompound makeStateCompound() {
        NbtCompound compound = new NbtCompound();
        compound.putInt("max_targets", maxTargets);
        compound.putInt("max_targets_per_tick", maxTargetsPerTick);
        compound.putInt("target_type", targetType.getValue());
        NbtList directionModifiersList = new NbtList();
        for (DirectionModifier modifier : directionModifiers) {
            directionModifiersList.add(runeRepresentableSerializer.makeCompound(modifier));
        }
        compound.put("direction_modifiers", directionModifiersList);
        NbtList prioritiesList = new NbtList();
        for (TargetPriority priority : priorities) {
            prioritiesList.add(runeRepresentableSerializer.makeCompound(priority));
        }
        compound.put("target_priorities", prioritiesList);
        return compound;
    }

    @Override
    public void loadStateFrom(NbtCompound compound) {
        maxTargets = compound.getInt("max_targets");
        maxTargetsPerTick = compound.getInt("max_targets_per_tick");
        targetType = new SpellTargetType(compound.getInt("target_type"));
        NbtList directionModifiersList = compound.getList("direction_modifiers", NbtElement.COMPOUND_TYPE);
        for (NbtElement modifierCompound : directionModifiersList) {
            directionModifiers.add((DirectionModifier) runeRepresentableSerializer.makeObject((NbtCompound) modifierCompound));
        }
        NbtList prioritiesList = compound.getList("direction_modifiers", NbtElement.COMPOUND_TYPE);
        for (NbtElement priorityCompound : prioritiesList) {
            priorities.add((TargetPriority) runeRepresentableSerializer.makeObject((NbtCompound) priorityCompound));
        }
    }

    public void printParams() {
        System.out.println("Target Type: " + targetType.getValue());
        System.out.println("Max Targets: " + maxTargets + ", Per Tick: " + maxTargetsPerTick);
        System.out.println("DirectionModifiers: {");
        directionModifiers.forEach(d -> System.out.println("    " + d.getClass().getSimpleName()));
        System.out.println("}");
        System.out.println("Priorities: {");
        priorities.forEach(p -> System.out.println("    " + p.getClass().getSimpleName()));
        System.out.println("}");
    }
}
