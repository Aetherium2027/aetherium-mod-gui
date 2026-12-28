package com.aetherium.guimod.api;

import net.minecraft.client.gui.screens.Screen;

@FunctionalInterface
public interface AetheriumScreenFactory {
    Screen create(Screen parent);
}
