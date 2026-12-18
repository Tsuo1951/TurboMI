package com.tsuo1951.turbomi.mixin.emi;

import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.stack.ItemEmiStack;
import dev.emi.emi.screen.StackBatcher;
import net.minecraft.client.gui.GuiGraphics;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = StackBatcher.class, remap = false)
public abstract class StackBatcherMixin {
    @Redirect(
        method = "render(Ldev/emi/emi/api/stack/EmiIngredient;Lnet/minecraft/client/gui/GuiGraphics;IIFI)V",
        at = @At(
            value = "INVOKE",
            target = "Ldev/emi/emi/api/stack/EmiIngredient;render(Lnet/minecraft/client/gui/GuiGraphics;IIFI)V",
            ordinal = 0
        ),
        require = 0,
        remap = false
    )
    private void turbomi$renderOverlay(
            EmiIngredient ingredient, GuiGraphics graphics, int x, int y, float delta, int flags) {
        // EMI 1.1.22 removes the icon and amount flags in the default batched sidebar pass.
        if (flags == ~(EmiIngredient.RENDER_ICON | EmiIngredient.RENDER_AMOUNT)
                && ingredient.getClass() == ItemEmiStack.class
                && ((EmiStack) ingredient).getRemainder() == EmiStack.EMPTY) {
            return;
        }

        ingredient.render(graphics, x, y, delta, flags);
    }
}
