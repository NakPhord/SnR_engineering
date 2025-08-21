package np_mods.snr_engineering.server.spell.area;

import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import np_mods.snr_engineering.server.spell.target.*;
import net.minecraft.entity.Entity;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CubicalArea extends SpellArea{

    private double size;

    private boolean affectOnOrigin;

    public CubicalArea () {
        this.size = 10;
        this.affectOnOrigin = false;
    }

    @Override
    public int getDuration() {
        return INSTANT;
    }

    public Set<SpellTarget> getTargets(SpellTarget origin, Vec3d direction, SpellTargetType type) {
        Set<SpellTarget> targetList = getTargetsInBox(type, Box.of(origin.getPos(), size, size, size), origin.getWorld());

        if (!affectOnOrigin)
            targetList.remove(origin);

        return targetList;
    }

}
