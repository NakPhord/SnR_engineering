package np_mods.snr_engineering.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.client.hud.ModHud;
import np_mods.snr_engineering.data.persistent_state.PassiveSpellsProcessorPersistentState;
import np_mods.snr_engineering.registry.CardinalComponents;
import np_mods.snr_engineering.spell.component.owner.SpellOwner;
import np_mods.snr_engineering.spell.component.owner.cases.PlayerOwner;
import np_mods.snr_engineering.spell.component.target.cases.PlayerTarget;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public abstract class HudMixin {
    @Unique
    private static final String shieldPath = "textures/hud/shield/";
    @Unique
    private static final Identifier SHIELD_EMPTY = new Identifier(SnREngineering.MOD_ID, shieldPath + "shield_empty.png");
    @Unique
    private static final Identifier PASSIVE_FILLED = new Identifier(SnREngineering.MOD_ID, "textures/hud/passive/passive_filled.png");
    @Unique
    private static final Identifier PASSIVE_EMPTY = new Identifier(SnREngineering.MOD_ID, "textures/hud/passive/passive_empty.png");

    @Shadow public abstract TextRenderer getTextRenderer();

    @Shadow @Final private MinecraftClient client;
    @Unique
    private static final ModHud manaBar = new ModHud();

    @Inject(method = "render", at = @At("HEAD"))
    public void injectRenderMethod(DrawContext context, float tickDelta, CallbackInfo info) {
        manaBar.onHudRender(context, getTextRenderer());
    }

    @Inject(
            method = "renderStatusBars",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/util/profiler/Profiler;swap(Ljava/lang/String;)V",
                    shift = At.Shift.BEFORE
            )
    )
    public void injectRenderStatusBarsMethod(DrawContext context, CallbackInfo info, @Local(ordinal = 9) int y) {
        int x = context.getScaledWindowWidth() / 2 - 91;
        int curX;
        assert client.player != null;
        if (client.player.getArmor() > 0)
            y -= 9;

        double shieldValue = CardinalComponents.MANA_SHIELD.get(client.player).getValue();
        String elementId = CardinalComponents.MANA_SHIELD.get(client.player).getElement().getId();
        int intShieldValue = (int) Math.round(shieldValue);

        if (intShieldValue > 0) {
            for (int i = 0; i < 10; i++) {
                curX = x + i * 8;
                if (i * 2 + 1 < intShieldValue) {
                    Identifier shield = new Identifier(SnREngineering.MOD_ID, shieldPath + elementId + "/shield.png");
                    context.drawTexture(shield, curX, y, 0, 0, 9, 9, 9, 9);
                }

                if (i * 2 + 1 == intShieldValue) {
                    Identifier shield_half = new Identifier(SnREngineering.MOD_ID, shieldPath + elementId + "/shield_half.png");
                    context.drawTexture(shield_half, curX, y, 0, 0, 9, 9, 9, 9);
                }

                if (i * 2 + 1 > intShieldValue) {
                    context.drawTexture(SHIELD_EMPTY, curX, y, 0, 0, 9, 9, 9, 9);
                }
            }
            y -= 9;
        }

        SpellOwner owner = new PlayerOwner(new PlayerTarget(client.player));
        int passiveSpellsAmount = PassiveSpellsProcessorPersistentState.getProcessor().getTaskAmount(owner);
        if (passiveSpellsAmount > 0) {
            for (int i = 0; i < owner.getMaxPassiveSpells(); i++) {
                curX = x + i * 8;
                Identifier texture = (i < passiveSpellsAmount) ? PASSIVE_FILLED : PASSIVE_EMPTY;
                context.drawTexture(texture, curX, y, 0, 0, 9, 9, 9, 9);
            }
        }
    }

}
