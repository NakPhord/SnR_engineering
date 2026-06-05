package np_mods.snr_engineering.network;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.PacketByteBuf;
import np_mods.snr_engineering.spell.pattern.SpellPattern;

public class C2SPackets {
    public static void syncItem(ItemStack itemStack) {
        PacketByteBuf buf = PacketByteBufs.create();
        buf.writeItemStack(itemStack);
        ClientPlayNetworking.send(ModPackets.ITEM_SYNC, buf);
    }

    public static void saveMacroOnServer(long id, String name, SpellPattern pattern, NativeImage icon) {
        PacketByteBuf buf = PacketByteBufs.create();
        buf.writeLong(id);
        buf.writeString(name);
        NbtCompound nbt = new NbtCompound();
        SpellPattern.addSpellPatternToNBT(nbt, pattern);
        buf.writeNbt(nbt);
        buf.writeInt(icon.getWidth());
        buf.writeInt(icon.getHeight());
        for (int x = 0; x < icon.getWidth(); x++) {
            for (int y = 0; y < icon.getHeight(); y++) {
                buf.writeInt(icon.getColor(x, y));
            }
        }
        ClientPlayNetworking.send(ModPackets.SAVE_MACRO, buf);
    }

    public static void registryMacro(long id) {
        PacketByteBuf buf = PacketByteBufs.create();
        buf.writeLong(id);
        ClientPlayNetworking.send(ModPackets.REGISTRY_MACRO, buf);
    }

    public static void syncMacro() {
        ClientPlayNetworking.send(ModPackets.SYNC_MACRO, PacketByteBufs.empty());
    }

    public static void openMacro(long id) {
        PacketByteBuf buf = PacketByteBufs.create();
        buf.writeLong(id);
        ClientPlayNetworking.send(ModPackets.OPEN_MACRO_RUNE, buf);
    }
}
