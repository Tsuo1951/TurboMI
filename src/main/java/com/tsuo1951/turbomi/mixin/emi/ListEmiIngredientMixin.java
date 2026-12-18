package com.tsuo1951.turbomi.mixin.emi;

import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.stack.ListEmiIngredient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.List;
import java.util.stream.Stream;

@Mixin(value = ListEmiIngredient.class, remap = false)
public abstract class ListEmiIngredientMixin {
    @Redirect(
        method = "<init>(Ljava/util/List;J)V",
        at = @At(
            value = "INVOKE",
            target = "Ljava/util/stream/Stream;toList()Ljava/util/List;",
            ordinal = 0
        ),
        require = 0,
        remap = false
    )
    @SuppressWarnings("unchecked")
    private List<EmiStack> turbomi$reuseFlatList(
            Stream<EmiStack> stream, List<?> source, long amount) {
        List<EmiStack> flat = stream.toList();

        // Only reuse the JDK's immutable list representation, never a live view.
        if (source.getClass() != List.of().getClass()
                || source.getClass() != flat.getClass()
                || source.size() != flat.size()) {
            return flat;
        }

        // Identity preserves order, duplicates and per-stack state.
        for (int i = 0; i < flat.size(); i++) {
            if (source.get(i) != flat.get(i)) {
                return flat;
            }
        }

        // Every element is the very same EmiStack and the list cannot change.
        return (List<EmiStack>) source;
    }
}
