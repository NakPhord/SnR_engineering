package np_mods.snr_engineering.registry;

import net.minecraft.entity.decoration.painting.PaintingVariant;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;

public class ModPaintings {
    public static final PaintingVariant HAPPY_BIRTHDAY = registerPainting("happy_birthday", new PaintingVariant(48, 48));
    public static final PaintingVariant MASHA = registerPainting("masha", new PaintingVariant(32, 32));
    public static final PaintingVariant HEART_BROKEN = registerPainting("heart_broken", new PaintingVariant(32, 32));

    private static PaintingVariant registerPainting(String name, PaintingVariant paintingVariant) {
        return Registry.register(Registries.PAINTING_VARIANT, new Identifier(SnREngineering.MOD_ID, name), paintingVariant);
    }
}
