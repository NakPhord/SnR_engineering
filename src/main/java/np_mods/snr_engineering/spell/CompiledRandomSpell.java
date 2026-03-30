package np_mods.snr_engineering.spell;

import np_mods.snr_engineering.spell.component.action.SpellAction;

public class CompiledRandomSpell extends CompiledSpell<RandomSpell>{

    public CompiledRandomSpell(CompiledSpell parentState) {
        super(parentState, RandomSpell.class);
    }

    @Override
    public void addAction(SpellAction action, CompiledSpell successSpell) {
        throw new UnsupportedOperationException("Trying to add Action to RandomSpell");
    }

    @Override
    public void addChildSpell(Spell childSpell) {
        throw new UnsupportedOperationException("Trying to add ChildSpell without probability to RandomSpell");
    }

    public void addChildSpell(Spell childSpell, Double probability) {
        super.addChildSpell(childSpell);
        spell.childSpellsProbabilities.add(probability);
    }

    @Override
    public void removeUnfinishedChildren() {}
}
