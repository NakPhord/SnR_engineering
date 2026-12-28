package np_mods.snr_engineering.spell;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.registry.internal.SpellTypes;
import np_mods.snr_engineering.spell.component.action.SpellAction;
import np_mods.snr_engineering.spell.component.RuneRepresentableSerializer;
import np_mods.snr_engineering.util.NbtSerializer;

import java.util.*;

public class SpellGraphSerializer implements NbtSerializer<Spell> {

    private static final RuneRepresentableSerializer runeRepresentableSerializer = new RuneRepresentableSerializer();

    @Override
    public NbtCompound makeCompound(Spell root) {
        HashMap<Spell, Integer> spellIds = new HashMap<>();
        int id = 0;

        Stack<Spell> branch = new Stack<>();
        branch.push(root);
        spellIds.put(root, id++);

        while (!branch.empty()) {
            Spell spell = branch.pop();
            List<Spell> candidates = new ArrayList<>(spell.getChildSpells());
            spell.getActions().stream().filter(a -> a.getSuccessSpell() != null).forEach(a -> candidates.add(a.getSuccessSpell()));

            for (Spell candidate : candidates) {
                if (!spellIds.containsKey(candidate)) {
                    branch.push(candidate);
                    spellIds.put(candidate, id++);
                }
            }
        }

        NbtCompound[] spellCompounds = new NbtCompound[spellIds.size()];
        for (Spell spell : spellIds.keySet()) {
            NbtCompound spellStruct = new NbtCompound();
            spellStruct.putString("id", SpellTypes.getIdentifier(spell.getClass()).toString());
            spellStruct.putIntArray("child_spells", spell.getChildSpells().stream().map(spellIds::get).toList());
            NbtList actionList = new NbtList();
            for (SpellAction action : spell.getActions()) {
                NbtCompound actionStruct = new NbtCompound();
                if (action.getSuccessSpell() != null) {
                    actionStruct.putInt("success_spell", spellIds.get(action.getSuccessSpell()));
                }
                actionStruct.put("action", runeRepresentableSerializer.makeCompound(action));

                actionList.add(actionStruct);
            }
            spellStruct.put("actions", actionList);
            spellStruct.put("state", spell.makeStateCompound());

            spellCompounds[spellIds.get(spell)] = spellStruct;
        }
        NbtCompound compound = new NbtCompound();
        NbtList spellList = new NbtList();
        Collections.addAll(spellList, spellCompounds);
        compound.put("spells", spellList);

        return compound;
    }

    @Override
    public Spell makeObject(NbtCompound compound) {
        NbtList spellList = compound.getList("spells", NbtElement.COMPOUND_TYPE);
        Spell[] spells = new Spell[spellList.size()];
        for (int i = 0; i < spellList.size(); i++) {
            NbtCompound spellStruct = (NbtCompound) spellList.get(i);
            spells[i] = SpellTypes.getSpell(Identifier.tryParse(spellStruct.getString("id")));
        }
        for (int i = 0; i < spellList.size(); i++) {
            NbtCompound spellStruct = (NbtCompound) spellList.get(i);
            int[] childSpellsId = spellStruct.getIntArray("child_spells");
            for (int id : childSpellsId) {
                spells[i].childSpells.add(spells[id]);
            }
            NbtList actionList = spellStruct.getList("actions", NbtElement.COMPOUND_TYPE);
            for (NbtElement actionElem : actionList) {
                NbtCompound actionStruct = (NbtCompound) actionElem;
                SpellAction action = (SpellAction) runeRepresentableSerializer.makeObject(actionStruct.getCompound("action"));
                if (actionStruct.contains("success_spell")) {
                    action.setSuccessSpell(spells[actionStruct.getInt("success_spell")]);
                }
                spells[i].actions.add(action);
            }
            spells[i].loadStateFrom(spellStruct.getCompound("state"));
        }
        return spells[0];
    }
}
