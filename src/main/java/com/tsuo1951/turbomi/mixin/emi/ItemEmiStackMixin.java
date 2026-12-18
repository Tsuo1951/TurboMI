package com.tsuo1951.turbomi.mixin.emi;

import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.ItemEmiStack;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = ItemEmiStack.class, remap = false)
public abstract class ItemEmiStackMixin {
    @Redirect(
        method = "render(Lnet/minecraft/client/gui/GuiGraphics;IIFI)V",
        at = @At(
            value = "INVOKE",
            target = "Ldev/emi/emi/api/stack/ItemEmiStack;getItemStack()Lnet/minecraft/world/item/ItemStack;"
        ),
        require = 1,
        allow = 1,
        remap = false
    )
    private ItemStack turbomi$stackForIcon(
            ItemEmiStack self, GuiGraphics graphics, int x, int y, float delta, int flags) {
        return (flags & EmiIngredient.RENDER_ICON) != 0
                ? self.getItemStack() : ItemStack.EMPTY;
    }
}
