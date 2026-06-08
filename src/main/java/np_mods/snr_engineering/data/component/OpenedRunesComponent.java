package np_mods.snr_engineering.data.component;

import dev.onyxstudios.cca.api.v3.component.sync.AutoSyncedComponent;
import dev.onyxstudios.cca.api.v3.entity.PlayerComponent;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.registry.CardinalComponents;
import np_mods.snr_engineering.util.Utils;
import np_mods.snr_engineering.util.nbt.NbtHelper;
import np_mods.snr_engineering.spell.pattern.rune.Runes;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class OpenedRunesComponent implements PlayerComponent, AutoSyncedComponent {

    private Set<Long> rawIds = new HashSet<>(List.of(
            Utils.longFromIdentifier(Runes.START_DATA.getIdentifier()),
            Utils.longFromIdentifier(Runes.EMPTY_DATA.getIdentifier())
    ));

    public void addRunes(Set<Identifier> runesIdentifiers, ServerPlayerEntity player) {
        Set<Long> newRawIds = runesIdentifiers.stream().map(Utils::longFromIdentifier).collect(Collectors.toSet());
        rawIds.addAll(newRawIds);
        CardinalComponents.OPENED_RUNES.sync(player);
    }

    public void resetRunes(ServerPlayerEntity player) {
        rawIds = new HashSet<>(List.of(
                Utils.longFromIdentifier(Runes.START_DATA.getIdentifier()),
                Utils.longFromIdentifier(Runes.EMPTY_DATA.getIdentifier()),
                Utils.longFromIdentifier(Runes.EXIT_DATA.getIdentifier())
        ));
        CardinalComponents.OPENED_RUNES.sync(player);
    }

    public Set<Identifier> getOpenedRunes() {
        return rawIds.stream().map(r -> Runes.getRuneData(r).getIdentifier()).collect(Collectors.toSet());
    }

    @Override
    public void readFromNbt(NbtCompound nbtCompound) {
        NbtHelper helper = new NbtHelper(nbtCompound, "opened_runes", NbtHelper.Mode.READ);
        rawIds = helper.readLongSet();
    }

    @Override
    public void writeToNbt(NbtCompound nbtCompound) {
        NbtHelper helper = new NbtHelper(nbtCompound, "opened_runes", NbtHelper.Mode.WRITE);
        helper.writeLongSet(rawIds);
        helper.save();
    }

    @Override
    public boolean shouldCopyForRespawn(boolean lossless, boolean keepInventory, boolean sameCharacter) {
        return true;
    }
}
