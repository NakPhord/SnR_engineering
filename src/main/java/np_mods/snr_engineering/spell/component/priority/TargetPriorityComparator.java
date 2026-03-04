package np_mods.snr_engineering.spell.component.priority;

import net.minecraft.util.math.Vec3d;
import np_mods.snr_engineering.spell.component.target.SpellTarget;

import java.util.Comparator;
import java.util.List;

public class TargetPriorityComparator implements Comparator<SpellTarget> {

    private final List<TargetPriority> priorities;
    private final Vec3d sourcePosition;

    public TargetPriorityComparator(List<TargetPriority> priorities, Vec3d sourcePosition) {
        this.priorities = priorities;
        this.sourcePosition = sourcePosition;
    }

    @Override
    public int compare(SpellTarget o1, SpellTarget o2) {
        for (TargetPriority priority : priorities) {
            int compareResult = priority.compare(o1, o2, sourcePosition);
            if (compareResult != 0)
                return compareResult;
        }
        return 0;
    }
}
