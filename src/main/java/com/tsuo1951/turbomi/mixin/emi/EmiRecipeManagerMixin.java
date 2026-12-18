package com.tsuo1951.turbomi.mixin.emi;

import dev.emi.emi.api.recipe.EmiRecipe;
import dev.emi.emi.api.recipe.EmiRecipeManager;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraft.resources.ResourceLocation;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.HashMap;
import java.util.Map;

@Mixin(targets = "dev.emi.emi.registry.EmiRecipes$Manager", remap = false)
public abstract class EmiRecipeManagerMixin {
    @Shadow(remap = false)
    private Map<ResourceLocation, EmiRecipe> byId;

    @Redirect(
        method = "<init>(Ljava/util/List;Ljava/util/Map;Ljava/util/List;Z)V",
        at = @At(
            value = "FIELD",
            target = "Ldev/emi/emi/registry/EmiRecipes$Manager;byId:Ljava/util/Map;",
            opcode = Opcodes.PUTFIELD
        ),
        require = 1,
        allow = 1,
        remap = false
    )
    private void turbomi$initRecipeIndex(
            @Coerce EmiRecipeManager owner, Map<ResourceLocation, EmiRecipe> original) {
        // Preserve custom maps or entries installed by another transformer.
        if (original.getClass() == HashMap.class && original.isEmpty()) {
            this.byId = new Object2ObjectOpenHashMap<>();
        } else {
            this.byId = original;
        }
    }
}
