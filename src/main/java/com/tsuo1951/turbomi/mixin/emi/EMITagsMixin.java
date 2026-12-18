package com.tsuo1951.turbomi.mixin.emi;

import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.registry.EmiTags;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(value = EmiTags.class, remap = false)
public abstract class EmiTagsMixin {
    @Inject(
        method = "getIngredient(Ljava/lang/Class;Ljava/util/List;J)Ldev/emi/emi/api/stack/EmiIngredient;",
        at = @At("HEAD"),
        cancellable = true,
        require = 0,
        expect = 1,
        remap = false
    )
    private static void turbomi$handleSimpleIngredient(
            Class<?> type, List<EmiStack> stacks, long amount,
            CallbackInfoReturnable<EmiIngredient> cir) {
        // EMI 1.1.22 only considers tags after finding at least two distinct keys.
        int size = stacks.size();

        if (size == 0) {
            cir.setReturnValue(EmiStack.EMPTY);
        } else if (size == 1) {
            EmiStack stack = stacks.get(0);

            // setAmount mutates the stack. Keep EMI's copy even for unchanged amounts.
            cir.setReturnValue(stack.isEmpty() ? EmiStack.EMPTY : stack.copy().setAmount(amount));
        }
    }
}
