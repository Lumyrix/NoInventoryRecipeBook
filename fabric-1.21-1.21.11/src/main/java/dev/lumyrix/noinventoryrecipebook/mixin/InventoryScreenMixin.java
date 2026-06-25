package dev.lumyrix.noinventoryrecipebook.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.ChatFormatting;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Mixin(InventoryScreen.class)
public abstract class InventoryScreenMixin {

    private static final Map<UUID, Long> lastMessage = new HashMap<>();

    @Inject(method = "onRecipeBookButtonClick", at = @At("HEAD"), cancellable = true)
    private void onRecipeBookButtonClick(CallbackInfo ci) {
        var player = Minecraft.getInstance().player;
        if (player == null) return;

        long now = System.currentTimeMillis();
        Long last = lastMessage.get(player.getUUID());
        if (last != null && now - last < 6000) return;
        lastMessage.put(player.getUUID(), now);

        MutableComponent msg = Component.literal("✔ ")
                .withStyle(ChatFormatting.GREEN, ChatFormatting.BOLD)
                .append(Component.literal("NoInvRecipeBook").withStyle(ChatFormatting.GREEN))
                .append(Component.literal(" ➜ ").withStyle(ChatFormatting.DARK_GREEN))
                .append(Component.translatable("nirb.message.disabled").withStyle(ChatFormatting.WHITE));

        player.displayClientMessage(msg, false);
        ci.cancel();
    }
}
