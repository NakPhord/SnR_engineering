package np_mods.snr_engineering.spell.component.target;

import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.text.Text;
import np_mods.snr_engineering.spell.component.RuneRepresentable;
import np_mods.snr_engineering.spell.component.parameter.cases.BooleanParameter;
import np_mods.snr_engineering.spell.component.target.cases.EntityTarget;
import np_mods.snr_engineering.spell.component.target.cases.ItemTarget;
import np_mods.snr_engineering.spell.component.target.cases.LivingEntityTarget;
import np_mods.snr_engineering.spell.component.target.cases.PlayerTarget;

public class SpellTargetType extends RuneRepresentable implements Cloneable{

    public static final SpellTargetType
            NOTHING = new SpellTargetType(0), ALL = new SpellTargetType(0xFFFFFFFF),
            BLOCK = new SpellTargetType(0x1), BLOCK_CONSEQUENCES = new SpellTargetType(0x1),
            ENTITY = new SpellTargetType(0x2), ENTITY_CONSEQUENCES = new SpellTargetType(0x1E),
            LIVING_ENTITY = new SpellTargetType(0x4), LIVING_ENTITY_CONSEQUENCES = new SpellTargetType(0xC),
            PLAYER = new SpellTargetType(0x8), PLAYER_CONSEQUENCES = new SpellTargetType(0x8),
            ITEM = new SpellTargetType(0x10), ITEM_CONSEQUENCES = new SpellTargetType(0x10);

    private int value;

    public SpellTargetType(int value) {
        addParameter("Negation", new BooleanParameter(Text.translatable("rune.parameter.negation"), false));
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public void merge(SpellTargetType another) {
        if (another.getParameterValue("Negation", Boolean.class))
            value &= ~another.value;
        else {
            if (value == ALL.value)
                value = another.value;
            value |= another.value;
        }
    }

    public boolean is(SpellTargetType type) {
        return (this.value & type.value) > 0;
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
