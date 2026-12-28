package np_mods.snr_engineering.spell.processing;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.spell.component.owner.SpellOwner;
import np_mods.snr_engineering.spell.component.owner.SpellOwnerSerializer;
import np_mods.snr_engineering.util.NbtSerializer;

import java.util.HashMap;
import java.util.Map;


public class CastDataSerializer implements NbtSerializer<CastData> {
    private static final SpellOwnerSerializer spellOwnerSerializer = new SpellOwnerSerializer();

    @Override
    public NbtCompound makeCompound(CastData object) {
        NbtCompound compound = new NbtCompound();
        compound.put("owner", spellOwnerSerializer.makeCompound(object.getOwner()));
        NbtList compoundUsesList = new NbtList();
        Map<Identifier, Integer> componentsUses = object.getComponentsUsesMap();
        for (Identifier id : componentsUses.keySet()) {
            NbtCompound componentCompound = new NbtCompound();
            componentCompound.putString("id", id.toString());
            componentCompound.putInt("uses", componentsUses.get(id));
            compoundUsesList.add(componentCompound);
        }
        compound.put("compound_uses", compoundUsesList);
        return compound;
    }

    @Override
    public CastData makeObject(NbtCompound compound) {
        SpellOwner owner = spellOwnerSerializer.makeObject(compound.getCompound("owner"));
        CastData data = new CastData(owner);
        NbtList compoundUsesList = compound.getList("compound_uses", NbtElement.COMPOUND_TYPE);
        Map<Identifier, Integer> componentsUses = new HashMap<>();
        for (NbtElement elem : compoundUsesList) {
            NbtCompound componentCompound = (NbtCompound) elem;
            componentsUses.put(
              Identifier.tryParse(componentCompound.getString("id")),
              componentCompound.getInt("uses")
            );
        }
        data.setComponentsUsesMap(componentsUses);
        return data;
    }
}
