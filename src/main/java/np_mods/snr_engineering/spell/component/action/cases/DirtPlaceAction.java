package np_mods.snr_engineering.spell.component.action.cases;

import net.minecraft.block.Blocks;
import np_mods.snr_engineering.spell.CastData;
import np_mods.snr_engineering.spell.component.element.Element;
import np_mods.snr_engineering.spell.component.element.Elements;

public class DirtPlaceAction extends BlockPlaceAction {

    public DirtPlaceAction() {
        super(Blocks.DIRT);
    }

    @Override
    public void spentMana(Element element, CastData castData) {
        super.spentMana(Elements.EARTH, castData);
    }
}
