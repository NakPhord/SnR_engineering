package np_mods.snr_engineering.spell.serializer;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import np_mods.snr_engineering.spell.processing.SpellProcessor;
import np_mods.snr_engineering.util.NbtSerializer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SpellProcessorSerializer implements NbtSerializer<SpellProcessor> {
    private static final CastDataSerializer castDataSerializer = new CastDataSerializer();
    private static final AppliedSpellSerializer appliedSpellSerializer = new AppliedSpellSerializer();

    @Override
    public NbtCompound makeCompound(SpellProcessor object) {
        NbtCompound compound = new NbtCompound();
        Map<Integer, List<SpellProcessor.AppliedSpell>> processedSpells = object.getProcessedSpells();
        NbtList processedSpellsList = new NbtList();
        for (Integer tick : processedSpells.keySet()) {
            NbtCompound elementComponent = new NbtCompound();

            List<SpellProcessor.AppliedSpell> spells = processedSpells.get(tick);
            NbtList spellsList = new NbtList();
            for (SpellProcessor.AppliedSpell spell : spells) {
                spellsList.add(appliedSpellSerializer.makeCompound(spell));
            }

            elementComponent.putInt("tick", tick);
            elementComponent.put("spells", spellsList);
            processedSpellsList.add(elementComponent);
        }
        compound.put("processed_spells", processedSpellsList);
        compound.put("cast_data", castDataSerializer.makeCompound(object.getCastData()));
        compound.putInt("tick", object.getTick());
        compound.putInt("cast_count", object.getCastCount());

        return compound;
    }

    @Override
    public SpellProcessor makeObject(NbtCompound compound) {
        Map<Integer, List<SpellProcessor.AppliedSpell>> processedSpells = new HashMap<>();
        NbtList processedSpellsList = compound.getList("processed_spells", NbtElement.COMPOUND_TYPE);
        for (NbtElement elem : processedSpellsList) {
            NbtCompound elementComponent = (NbtCompound) elem;

            List<SpellProcessor.AppliedSpell> spells = new ArrayList<>();
            NbtList spellsList = elementComponent.getList("spells", NbtElement.COMPOUND_TYPE);
            for (NbtElement elem2 : spellsList) {
                spells.add(appliedSpellSerializer.makeObject((NbtCompound) elem2));
            }

            processedSpells.put(elementComponent.getInt("tick"), spells);
        }

        return new SpellProcessor(
                processedSpells,
                castDataSerializer.makeObject(compound.getCompound("cast_data")),
                compound.getInt("tick"),
                compound.getInt("cast_count")
        );
    }
}
