package np_mods.snr_engineering.item;

import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.minecraft.item.Item;

public class MacroRuneItem extends Item {

    public MacroRuneItem() {
        super(new FabricItemSettings().maxCount(64));
    }
}
