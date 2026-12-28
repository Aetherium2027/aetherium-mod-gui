package com.aetherium.guimod.mixin;

import net.minecraft.client.KeyMapping;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/** Replaces the vanilla inventory action on E; the AETHERIUM keybinding owns that key. */
@Mixin(net.minecraft.client.Minecraft.class)
public abstract class MinecraftClientMixin {
    @Redirect(remap = false,method = "handleKeybinds",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/KeyMapping;consumeClick()Z"))
    private boolean aetherium$replaceInventoryKey(KeyMapping binding) {
        if ("key.inventory".equals(binding.getName())) {
            binding.consumeClick();
            return false;
        }
        return binding.consumeClick();
    }
}
