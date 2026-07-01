package np_mods.snr_engineering.spell.component.element.cases;

import net.minecraft.entity.damage.DamageType;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.spell.component.element.Element;

public class FireElement extends Element {

    public static final RegistryKey<DamageType> DAMAGE = RegistryKey.of(RegistryKeys.DAMAGE_TYPE, new Identifier(SnREngineering.MOD_ID, "fire_element_damage"));

    @Override
    public RegistryKey<DamageType> getDamageType() {
        return DAMAGE;
    }

    @Override
    public String getId() {
        return "fire";
    }

    @Override
    public int getColor() {
        return 0xB0FF4E0B;
    }

    @Override
    public int getOutlineColor() {
        return 0xFF590A00;
    }
}
