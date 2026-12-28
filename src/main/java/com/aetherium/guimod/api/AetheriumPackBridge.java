package com.aetherium.guimod.api;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import java.lang.reflect.Method;

/** Optional renderer bridge: GUI-MOD uses PACK when present and keeps a local fallback. */
public final class AetheriumPackBridge {
    private static final Method PANEL = find("panel", GuiGraphicsExtractor.class,
            int.class, int.class, int.class, int.class);
    private static final Method BUTTON = find("button", GuiGraphicsExtractor.class, Font.class,
            int.class, int.class, int.class, int.class, Component.class, boolean.class, int.class, int.class);

    private AetheriumPackBridge() { }

    private static Method find(String name, Class<?>... parameters) {
        if (!FabricLoader.getInstance().isModLoaded("aetherium_pack")) return null;
        try {
            return Class.forName("com.aetherium.pack.AetheriumUiRenderer").getMethod(name, parameters);
        } catch (ReflectiveOperationException exception) {
            return null;
        }
    }

    public static boolean panel(GuiGraphicsExtractor context, int x, int y, int width, int height) {
        if (PANEL == null) return false;
        try {
            PANEL.invoke(null, context, x, y, width, height);
            return true;
        } catch (ReflectiveOperationException exception) {
            return false;
        }
    }

    public static boolean button(GuiGraphicsExtractor context, Font renderer, int x, int y,
                                 int width, int height, Component label, boolean selected,
                                 int mouseX, int mouseY) {
        if (BUTTON == null) return false;
        try {
            BUTTON.invoke(null, context, renderer, x, y, width, height, label,
                    selected, mouseX, mouseY);
            return true;
        } catch (ReflectiveOperationException exception) {
            return false;
        }
    }
}
