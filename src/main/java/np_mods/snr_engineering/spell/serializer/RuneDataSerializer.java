package np_mods.snr_engineering.spell.serializer;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import np_mods.snr_engineering.spell.component.parameter.SpellParameter;
import np_mods.snr_engineering.spell.pattern.rune.RuneData;
import np_mods.snr_engineering.registry.internal.RuneTypes;
import np_mods.snr_engineering.util.NbtSerializer;
import np_mods.snr_engineering.util.Utils;

public class RuneDataSerializer implements NbtSerializer<RuneData> {

    @Override
    public NbtCompound makeCompound(RuneData data) {
        NbtCompound runeDataStruct = new NbtCompound();
        runeDataStruct.putLong("id", Utils.longFromIdentifier(data.getIdentifier()));
        NbtList parameters = new NbtList();
        for (SpellParameter parameter : data.getRune().getComponent().getParameters()) {
            parameters.add(parameter.makeStateCompound());
        }
        runeDataStruct.put("parameters", parameters);
        return runeDataStruct;
    }

    @Override
    public RuneData makeObject(NbtCompound compound) {
        RuneData data = RuneTypes.getRuneData(compound.getLong("id"));
        NbtList parameters = compound.getList("parameters", NbtElement.COMPOUND_TYPE);
        int index = 0;
        for (SpellParameter parameter : data.getRune().getComponent().getParameters()) {
            parameter.loadStateFrom((NbtCompound) parameters.get(index++));
        }
        return data;
    }

}
