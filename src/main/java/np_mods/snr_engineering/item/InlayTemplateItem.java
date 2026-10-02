package np_mods.snr_engineering.item;

import net.minecraft.item.SmithingTemplateItem;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;

import java.util.List;

public class InlayTemplateItem extends SmithingTemplateItem {
    private static final String PATH = "item.snr_engineering.smithing_template.inlay_template.";
    private static final Text APPLIES_TO, INGREDIENTS, TITLE, BASE_SLOT_DESCRIPTION, ADDITIONS_SLOT_DESCRIPTION;
    private static final Identifier EMPTY_SLOT_MANASTONE, EMPTY_SLOT_MONOCLE, EMPTY_SLOT_NECKLACE, EMPTY_SLOT_RING;

    static {
        APPLIES_TO = Text.translatable(PATH + "applies_to");
        INGREDIENTS = Text.translatable(PATH + "ingredients");
        TITLE = Text.translatable(PATH + "title");
        BASE_SLOT_DESCRIPTION = Text.translatable(PATH + "base_slot_description");
        ADDITIONS_SLOT_DESCRIPTION = Text.translatable(PATH + "additions_slot_description");

        EMPTY_SLOT_MANASTONE = new Identifier(SnREngineering.MOD_ID,"item/element/empty_slot_manastone");
        EMPTY_SLOT_MONOCLE = new Identifier(SnREngineering.MOD_ID,"item/element/empty_slot_monocle");
        EMPTY_SLOT_NECKLACE = new Identifier(SnREngineering.MOD_ID,"item/element/empty_slot_necklace");
        EMPTY_SLOT_RING = new Identifier(SnREngineering.MOD_ID,"item/element/empty_slot_ring");
    }

    public InlayTemplateItem() {
        super(
                APPLIES_TO,
                INGREDIENTS,
                TITLE,
                BASE_SLOT_DESCRIPTION,
                ADDITIONS_SLOT_DESCRIPTION,
                List.of(EMPTY_SLOT_MONOCLE, EMPTY_SLOT_NECKLACE, EMPTY_SLOT_RING),
                List.of(EMPTY_SLOT_MANASTONE));
    }
}
