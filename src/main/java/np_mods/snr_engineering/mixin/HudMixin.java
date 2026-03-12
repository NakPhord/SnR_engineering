package np_mods.snr_engineering.mixin;

import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import np_mods.snr_engineering.client.hud.ManaBarHud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public abstract class HudMixin {
    @Shadow public abstract TextRenderer getTextRenderer();

    @Unique
    private static final ManaBarHud manaBar = new ManaBarHud();

    @Inject(method = "render", at = @At("HEAD"))
    public void injectRenderMethod(DrawContext context, float tickDelta, CallbackInfo info) {
        manaBar.onHudRender(context, getTextRenderer());
    }

}
