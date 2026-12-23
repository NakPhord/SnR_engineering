package np_mods.snr_engineering.spell.component.target;

import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.text.Text;
import np_mods.snr_engineering.spell.component.RuneRepresentable;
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

    private final BooleanParameter negation = new BooleanParameter(Text.translatable("rune.parameter.negation"), false);

    private int value;

    public SpellTargetType() {
        this(ALL);
    }
    public SpellTargetType(int value) {
        this.value = value;
    }
    public SpellTargetType(SpellTargetType toClone) {
        value = toClone.value;
    }

    public int getValue() {
        return value;
    }

    public void merge(SpellTargetType another) {
        if (another.negation.getValue())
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
        if (entity instanceof PlayerEntity player)
            return this.is(PLAYER) ? new PlayerTarget(player) : null;
        if (entity instanceof LivingEntity livingEntity)
            return this.is(LIVING_ENTITY) ? new LivingEntityTarget(livingEntity) : null;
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

    @Override
    public NbtCompound makeStateCompound() {
        NbtCompound struct = super.makeStateCompound();
        struct.putInt("target", value);
        return struct;
    }

    @Override
    public void loadStateFrom(NbtCompound compound) {
        value = compound.getInt("target");
    }
}
