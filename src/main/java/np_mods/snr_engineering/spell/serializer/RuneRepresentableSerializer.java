package np_mods.snr_engineering.spell.serializer;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.spell.component.RuneRepresentable;
import np_mods.snr_engineering.registry.internal.RuneRepresentableTypes;
import np_mods.snr_engineering.spell.component.parameter.SpellParameter;
import np_mods.snr_engineering.util.NbtSerializer;

public class RuneRepresentableSerializer implements NbtSerializer<RuneRepresentable> {

    @Override
    public NbtCompound makeCompound(RuneRepresentable object) {
        NbtCompound runeRepresentableStruct = new NbtCompound();
        runeRepresentableStruct.putString("id", object.getIdentifier().toString());
        NbtList parameters = new NbtList();
        for (SpellParameter parameter : object.getParameters()) {
            parameters.add(parameter.makeStateCompound());
        }
        runeRepresentableStruct.put("parameters", parameters);
        runeRepresentableStruct.put("state", object.makeStateCompound());

        return runeRepresentableStruct;
    }

    @Override
    public RuneRepresentable makeObject(NbtCompound compound) {
        RuneRepresentable object;
        object = RuneRepresentableTypes.get(Identifier.tryParse(compound.getString("id")));

        NbtList parameters = compound.getList("parameters", NbtElement.COMPOUND_TYPE);
        int index = 0;
        for (SpellParameter parameter : object.getParameters()) {
            parameter.loadStateFrom((NbtCompound) parameters.get(index++));
        }

        object.loadStateFrom((NbtCompound) compound.get("state"));
        return object;
    }
}
