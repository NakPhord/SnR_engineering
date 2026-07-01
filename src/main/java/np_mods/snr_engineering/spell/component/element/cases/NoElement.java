package np_mods.snr_engineering.spell.component.element.cases;

import net.minecraft.entity.damage.DamageType;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.spell.component.element.Element;

public class NoElement extends Element {

    public static final RegistryKey<DamageType> DAMAGE = RegistryKey.of(RegistryKeys.DAMAGE_TYPE, new Identifier(SnREngineering.MOD_ID, "no_element_damage"));

    @Override
    public RegistryKey<DamageType> getDamageType() {
        return DAMAGE;
    }

    @Override
    public String getId() {
        return "no_element";
    }

    @Override
    public int getColor() {
        return 0xB08b8c8c;
    }

    @Override
    public int getOutlineColor() {
        return 0xFF1C1C1C;
    }
}
