package dev.lumyrix.noinventoryrecipebook.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(RecipeBookComponent.class)
public class RecipeBookVisibilityMixin {

    @Shadow protected Minecraft minecraft;

    @Inject(method = "isVisible", at = @At("HEAD"), cancellable = true)
    public void isVisible(CallbackInfoReturnable<Boolean> cir) {
        if (this.minecraft != null && this.minecraft.screen instanceof InventoryScreen) {
            cir.setReturnValue(false);
        }
    }
}
