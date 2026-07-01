package np_mods.snr_engineering.spell.component.element.cases;

import net.minecraft.entity.damage.DamageType;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.spell.component.element.Element;

public class WaterElement extends Element {

    public static final RegistryKey<DamageType> DAMAGE = RegistryKey.of(RegistryKeys.DAMAGE_TYPE, new Identifier(SnREngineering.MOD_ID, "water_element_damage"));

    @Override
    public RegistryKey<DamageType> getDamageType() {
        return DAMAGE;
    }

    @Override
    public String getId() {
        return "water";
    }

    @Override
    public int getColor() {
        return 0xB0265BBD;
    }

    @Override
    public int getOutlineColor() {
        return 0xFF03112F;
    }
}
