package com.aetherium.guimod.api;

import net.minecraft.client.gui.screen.Screen;

@FunctionalInterface
public interface AetheriumScreenFactory {
    Screen create(Screen parent);
}
