package np_mods.snr_engineering.network.C2S;

import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayNetworkHandler;
import net.minecraft.server.network.ServerPlayerEntity;

import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class SaveMacroRuneC2SPacket {

    public static void receive(MinecraftServer server, ServerPlayerEntity player, ServerPlayNetworkHandler handler,
                               PacketByteBuf buf, PacketSender responseSender) {
        try {
            long id = buf.readLong();
            String name = buf.readString();
            NbtCompound nbt = buf.readNbt();
            assert nbt != null;
            int imageWidth = buf.readInt();
            int imageHeight = buf.readInt();

            try {
                File macroDir = new File("macro");
                File thisMacroDir = new File(macroDir, String.valueOf(id));
                thisMacroDir.mkdirs();
                File iconFile = new File(thisMacroDir, "icon.bin");
                File nameFile = new File(thisMacroDir, "name.txt");
                File patternFile = new File(thisMacroDir, "pattern_nbt.txt");
                iconFile.createNewFile();
                nameFile.createNewFile();
                patternFile.createNewFile();

                Files.writeString(Paths.get(nameFile.getPath()), name);
                Files.writeString(Paths.get(patternFile.getPath()), nbt.asString());

                DataOutputStream dos = new DataOutputStream(new FileOutputStream(iconFile));
                dos.writeInt(imageWidth);
                dos.writeInt(imageHeight);
                for (int i = 0; i < imageWidth * imageHeight; i++) {
                    dos.writeInt(buf.readInt());
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } catch (Exception e) {
            System.out.println("Trying to register macro rune without id");
        }
    }
}
