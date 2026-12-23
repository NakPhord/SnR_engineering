package np_mods.snr_engineering.spell.component.action.cases;

import net.minecraft.block.Blocks;
import np_mods.snr_engineering.spell.processing.CastData;
import np_mods.snr_engineering.spell.component.element.Element;
import np_mods.snr_engineering.spell.component.element.Elements;

public class WaterPlaceAction extends BlockPlaceAction {

    public WaterPlaceAction() {
        super(Blocks.WATER);
    }

    @Override
    public void spentMana(Element element, CastData castData) {
        super.spentMana(Elements.WATER, castData);
    }
}
