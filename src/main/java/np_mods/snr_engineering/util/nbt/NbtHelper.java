package np_mods.snr_engineering.util.nbt;

import net.minecraft.nbt.NbtCompound;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class NbtHelper {
    private static final int
            SHORT_SIZE = 2,
            INT_SIZE = 4,
            LONG_SIZE = 8;

    private List<Byte> nbtBytes = new ArrayList<>();
    private int pointer = 0;

    private final NbtCompound nbt;
    private final String key;

    public NbtHelper(NbtCompound nbt, String key, Mode mode) {
        this.nbt = nbt;
        this.key = key;

        switch (mode) {
            case READ:
                if (nbt.contains(key))
                    nbtBytes = byteArrayToList(nbt.getByteArray(key));
                break;
            case WRITE:
                break;
            case APPEND:
                if (nbt.contains(key))
                    nbtBytes = byteArrayToList(nbt.getByteArray(key));
                pointer = nbtBytes.size();
        }
    }

    public boolean hasntKey() {
        return !nbt.contains(key);
    }

    private static List<Byte> byteArrayToList(byte[] array) {
        List<Byte> list = new ArrayList<>();
        for (int i = 0; i < array.length; i++) {
            list.add(i, array[i]);
        }
        return list;
    }

    public void save() {
        nbt.putByteArray(key, nbtBytes);
    }

    public void writeByte(byte value) {
        nbtBytes.add(value);
    }
    public void writeShort(short value) {
        for (int i = 0, shift = 0; i < SHORT_SIZE; i++, shift += 8) {
            writeByte(((byte) ((value >> shift) & 0xFF)));
        }
    }
    public void writeInt(int value) {
        for (int i = 0, shift = 0; i < INT_SIZE; i++, shift += 8) {
            writeByte(((byte) ((value >> shift) & 0xFF)));
        }
    }
    public void writeLong(long value) {
        for (int i = 0, shift = 0; i < LONG_SIZE; i++, shift += 8) {
            writeByte(((byte) ((value >> shift) & 0xFF)));
        }
    }
    public void writeByteArray(byte[] bytes) {
        writeInt(bytes.length);
        for (byte aByte : bytes) {
            writeByte(aByte);
        }
    }
    public void writeLongSet(Set<Long> array) {
        writeInt(array.size());
        for (long element : array) {
            writeLong(element);
        }
    }

    public byte readByte() {
        return nbtBytes.get(pointer++);
    }
    public short readShort() {
       short result = 0;
       for (int i = 0, shift = 0; i < SHORT_SIZE; i++, shift += 8) {
           result += (short) ((((short) readByte()) & 0xFF) << shift);
       }
       return result;
    }
    public int readInt() {
        int result = 0;
        for (int i = 0, shift = 0; i < INT_SIZE; i++, shift += 8) {
            result += ((((int) readByte()) & 0xFF) << shift);
        }
        return result;
    }
    public long readLong() {
        long result = 0;
        for (int i = 0, shift = 0; i < LONG_SIZE; i++, shift += 8) {
            result += ((((long) readByte()) & 0xFF) << shift);
        }
        return result;
    }
    public byte[] readByteArray() {
        int length = readInt();
        byte[] bytes = new byte[length];
        for (int i = 0; i < length; i++) {
            bytes[i] = readByte();
        }
        return bytes;
    }
    public Set<Long> readLongSet() {
        int length = readInt();
        Set<Long> array = new HashSet<>();
        for (int i = 0; i < length; i++) {
            array.add(readLong());
        }
        return array;
    }

    public enum Mode {
        READ, WRITE, APPEND
    }
}
