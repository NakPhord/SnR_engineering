package np_mods.snr_engineering.spell.component.target;

import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.text.Text;
import np_mods.snr_engineering.spell.component.RuneRepresentable;
import np_mods.snr_engineering.spell.component.parameter.ParameterIdentifier;
import np_mods.snr_engineering.spell.component.parameter.cases.BooleanParameter;
import np_mods.snr_engineering.spell.component.target.cases.EntityTarget;
import np_mods.snr_engineering.spell.component.target.cases.ItemTarget;
import np_mods.snr_engineering.spell.component.target.cases.LivingEntityTarget;
import np_mods.snr_engineering.spell.component.target.cases.PlayerTarget;

public class SpellTargetType extends RuneRepresentable implements Cloneable{

    public static final int
            NOTHING = 0, ALL = 0xFFFFFFFF,
            BLOCK = 0x1, BLOCK_CONSEQUENCES = 0x1,
            ENTITY = 0x2, ENTITY_CONSEQUENCES = 0x1E,
            LIVING_ENTITY = 0x4, LIVING_ENTITY_CONSEQUENCES = 0xC,
            PLAYER = 0x8, PLAYER_CONSEQUENCES = 0x8,
            ITEM = 0x10, ITEM_CONSEQUENCES = 0x10;

    private final ParameterIdentifier<BooleanParameter> negation = new ParameterIdentifier<>("Negation");

    private int value;

    public SpellTargetType() {
        this(ALL);
    }
    public SpellTargetType(int value) {
        addParameter(negation, new BooleanParameter(Text.translatable("rune.parameter.negation"), false));
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public void merge(SpellTargetType another) {
        if (getParameterValue(another.negation))
            value &= ~another.value;
        else {
            if (value == ALL)
                value = another.value;
            value |= another.value;
        }
    }

    public boolean is(int typeValue) {
        return (this.value & typeValue) > 0;
    }

    public SpellTarget getTargetFromEntity(Entity entity) {
        if (entity.isPlayer())
            return this.is(PLAYER) ? new PlayerTarget(entity) : null;
        if (entity instanceof LivingEntity)
            return this.is(LIVING_ENTITY) ? new LivingEntityTarget(entity) : null;
        if (entity instanceof ItemEntity)
            return this.is(ITEM) ? new ItemTarget(entity) : null;
        if (this.is(ENTITY))
            return new EntityTarget(entity);

        return null;
    }

    @Override
    public SpellTargetType clone() {
        SpellTargetType clone = (SpellTargetType) super.clone();
        clone.value = value;
        return clone;
    }
}
