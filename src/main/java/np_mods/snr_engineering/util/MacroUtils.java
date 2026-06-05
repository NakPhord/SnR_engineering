package np_mods.snr_engineering.util;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.StringNbtReader;
import np_mods.snr_engineering.spell.pattern.SpellPattern;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class MacroUtils {

    public static long[] getAllIds() {
        File macroDir = new File("macro");

        if (macroDir.exists() && macroDir.isDirectory()) {
            File[] files = macroDir.listFiles();

            if (files == null || files.length == 0)
                return new long[0];

            long[] ids = new long[files.length];
            for (int i = 0; i < files.length; i++) {
                ids[i] = Long.parseLong(files[i].getName());
            }
            return ids;
        }
        return new long[0];
    }

    public static MacroParameters loadFromFile(long id) {
        try {
            File macroDir = new File("macro");
            File thisMacroDir = new File(macroDir, String.valueOf(id));
            File nameFile = new File(thisMacroDir, "name.txt");
            File patternFile = new File(thisMacroDir, "pattern_nbt.txt");
            String name = Files.readString(Paths.get(nameFile.getPath()));
            NbtCompound nbt = StringNbtReader.parse(Files.readString(Paths.get(patternFile.getPath())));

            return new MacroParameters(name, SpellPattern.getSpellPatternFromNBT(nbt));
        } catch (IOException | CommandSyntaxException e) {
            throw new RuntimeException(e);
        }
    }

    public record MacroParameters(String name, SpellPattern pattern) {}
}
