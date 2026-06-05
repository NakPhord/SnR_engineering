package np_mods.snr_engineering.network.C2S;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.StringNbtReader;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayNetworkHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import np_mods.snr_engineering.network.ModPackets;
import np_mods.snr_engineering.util.MacroUtils;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;

public class SyncMacroRunesC2SPacket {
    public static void receive(MinecraftServer server, ServerPlayerEntity player, ServerPlayNetworkHandler handler,
                               PacketByteBuf buf, PacketSender responseSender) {
        for (long id : MacroUtils.getAllIds()) {
            PacketByteBuf buf1 = PacketByteBufs.create();
            try {
                File macroDir = new File("macro");
                File thisMacroDir = new File(macroDir, String.valueOf(id));
                File nameFile = new File(thisMacroDir, "name.txt");
                File patternFile = new File(thisMacroDir, "pattern_nbt.txt");
                File iconFile = new File(thisMacroDir, "icon.bin");

                DataInputStream dis = new DataInputStream(new FileInputStream(iconFile));
                int iconWidth = dis.readInt();
                int iconHeight = dis.readInt();

                buf1.writeLong(id);

                String name = Files.readString(Paths.get(nameFile.getPath()));
                buf1.writeString(name);

                NbtCompound nbt = StringNbtReader.parse(Files.readString(Paths.get(patternFile.getPath())));
                buf1.writeNbt(nbt);

                buf1.writeInt(iconWidth);
                buf1.writeInt(iconHeight);
                for (int i = 0; i < iconWidth * iconHeight; i++) {
                    buf1.writeInt(dis.readInt());
                }
            } catch (IOException | CommandSyntaxException e) {
                throw new RuntimeException(e);
            }
            ServerPlayNetworking.send(player, ModPackets.SYNC_MACRO, buf1);
        }
    }
}
