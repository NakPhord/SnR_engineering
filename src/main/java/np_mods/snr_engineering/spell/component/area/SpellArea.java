package np_mods.snr_engineering.spell.component.area;

import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import np_mods.snr_engineering.spell.CastData;
import np_mods.snr_engineering.spell.component.RuneRepresentable;
import np_mods.snr_engineering.spell.component.direction.DirectionModifier;
import np_mods.snr_engineering.spell.component.mana.ManaConsumable;
import np_mods.snr_engineering.spell.component.priority.TargetPriority;
import np_mods.snr_engineering.spell.component.priority.TargetPriorityComparator;
import np_mods.snr_engineering.spell.component.target.SpellTarget;
import np_mods.snr_engineering.spell.component.target.SpellTargetType;

import java.util.*;

public abstract class SpellArea extends RuneRepresentable implements Cloneable, ManaConsumable {

    protected static final int INSTANT = 0;
    public static final int INFINITE = Integer.MAX_VALUE / 2;

    protected int maxTargets, maxTargetsPerTick;

    protected SpellTargetType targetType;
    private List<TargetPriority> priorities = new ArrayList<>();
    private List<DirectionModifier> directionModifiers = new ArrayList<>();

    protected Vec3d direction = null, start = null;
    protected World world = null;
    protected int targetsAmount = 0;

    public SpellArea () {
        this.targetType = new SpellTargetType();
        maxTargets = INFINITE;
        maxTargetsPerTick = INFINITE;
    }

    public void applyDirectionModifiers(SpellTarget source) {
        this.world = source.getWorld();
        this.direction = source.getDirection();
        this.start = source.getCastPos();
        for (DirectionModifier modifier : directionModifiers)
            direction = modifier.apply(direction, source);
    }

    public Vec3d getDirection() {
        return direction;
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

    public Set<SpellTarget> getTargets(SpellTarget origin, int tick) {
        if (maxTargets != INFINITE && maxTargets <= targetsAmount)
            return Set.of();

        Set<SpellTarget> rawTargets = getRawTargets(origin, tick);
        TargetPriorityComparator comparator = new TargetPriorityComparator(priorities, start);

        if (maxTargetsPerTick != INFINITE) {
            if (rawTargets.size() > maxTargetsPerTick) {
                List<SpellTarget> targetList = new ArrayList<>(rawTargets);
                Collections.shuffle(targetList);
                targetList.sort(comparator);
                rawTargets = new HashSet<>(targetList.subList(0, maxTargetsPerTick));
            }
        }

        if (maxTargets == INFINITE || maxTargets >= targetsAmount + rawTargets.size()) {
            targetsAmount += rawTargets.size();
            return rawTargets;
        }

        int restTargetsAmount = maxTargets - targetsAmount;
        targetsAmount = maxTargets;

        List<SpellTarget> targetList = new ArrayList<>(rawTargets);
        Collections.shuffle(targetList);
        targetList.sort(comparator);
        return new HashSet<>(targetList.subList(0, restTargetsAmount));
    }

    protected abstract Set<SpellTarget> getRawTargets(SpellTarget origin, int tick);

    @Override
    public double getManaCost(CastData data) {
        double mana = getSelfManaCost(data);
        for (DirectionModifier modifier : directionModifiers) mana += modifier.getManaCost(data);
        for (TargetPriority priority : priorities) mana += priority.getManaCost(data);
        return mana;
    }

    protected abstract double getSelfManaCost(CastData data);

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
