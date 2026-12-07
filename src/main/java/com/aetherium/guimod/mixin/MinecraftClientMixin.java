package com.aetherium.guimod.mixin;

import net.minecraft.client.option.KeyBinding;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/** Replaces the vanilla inventory action on E; the AETHERIUM keybinding owns that key. */
@Mixin(net.minecraft.client.MinecraftClient.class)
public abstract class MinecraftClientMixin {
    @Redirect(method = "handleInputEvents",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/option/KeyBinding;wasPressed()Z"))
    private boolean aetherium$replaceInventoryKey(KeyBinding binding) {
        if ("key.inventory".equals(binding.getTranslationKey())) {
            binding.wasPressed();
            return false;
        }
        return binding.wasPressed();
    }
}
