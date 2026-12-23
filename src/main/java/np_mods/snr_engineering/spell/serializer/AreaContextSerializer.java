package np_mods.snr_engineering.spell.serializer;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.spell.component.area.AreaContext;
import np_mods.snr_engineering.util.NbtSerializer;

public class AreaContextSerializer implements NbtSerializer<AreaContext> {
    private static final Vec3dSerializer vec3dSerializer = new Vec3dSerializer();

    @Override
    public NbtCompound makeCompound(AreaContext object) {
        NbtCompound compound = new NbtCompound();
        compound.put("direction", vec3dSerializer.makeCompound(object.getDirection()));
        compound.put("start", vec3dSerializer.makeCompound(object.getStart()));
        compound.putString("world", object.getWorld().getRegistryKey().getValue().toString());
        compound.putInt("targets_amount", object.getTargetsAmount());
        return compound;
    }

    @Override
    public AreaContext makeObject(NbtCompound compound) {
        AreaContext context = new AreaContext(
                vec3dSerializer.makeObject(compound.getCompound("direction")),
                vec3dSerializer.makeObject(compound.getCompound("start")),
                SnREngineering.SERVER_INSTANCE.getWorld(RegistryKey.of(RegistryKeys.WORLD, new Identifier(compound.getString("world"))))
        );
        context.setTargetsAmount(compound.getInt("targets_amount"));
        return context;
    }
}
