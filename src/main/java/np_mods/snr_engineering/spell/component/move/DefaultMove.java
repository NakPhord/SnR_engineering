package np_mods.snr_engineering.spell.component.move;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import np_mods.snr_engineering.spell.component.RuneRepresentable;
import org.joml.Vector2i;

import java.util.ArrayList;
import java.util.List;

public class DefaultMove extends RuneRepresentable implements Cloneable {
    protected List<Vector2i> moveDirections;

    public DefaultMove(List<Vector2i> moveDirections) {
        this.moveDirections = moveDirections;
    }
    public DefaultMove() {
        moveDirections = new ArrayList<>();
    }

    public List<Vector2i> getDirections() {
        return moveDirections;
    }

    @Override
    public DefaultMove clone() {
        DefaultMove clone = (DefaultMove) super.clone();
        clone.moveDirections = new ArrayList<>(moveDirections);
        return clone;
    }

    @Override
    public NbtCompound makeStateCompound() {
        NbtCompound struct = super.makeStateCompound();
        NbtList directions = new NbtList();
        for (Vector2i direction : moveDirections) {
            NbtCompound vector = new NbtCompound();
            vector.putInt("x", direction.x);
            vector.putInt("y", direction.y);
            directions.add(vector);
        }
        struct.put("directions", directions);
        return struct;
    }

    @Override
    public void loadStateFrom(NbtCompound compound) {
        NbtList directions = compound.getList("direction", NbtElement.COMPOUND_TYPE);
        for (int i = 0; i < directions.size(); i++) {
            NbtCompound vector = directions.getCompound(i);
            moveDirections.add(new Vector2i(vector.getInt("x"), vector.getInt(("y"))));
        }
    }
}
