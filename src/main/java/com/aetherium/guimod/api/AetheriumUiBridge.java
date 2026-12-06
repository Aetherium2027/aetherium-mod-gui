package com.aetherium.guimod.api;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.util.Identifier;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** Central screen registry. Image/layout modules can register factories without being hard dependencies. */
public final class AetheriumUiBridge {
    private static final Map<Identifier, AetheriumScreenFactory> SCREENS = new ConcurrentHashMap<>();

    private AetheriumUiBridge() { }

    public static void register(String id, AetheriumScreenFactory factory) {
        SCREENS.put(Identifier.of(id), factory);
    }

    public static boolean isRegistered(Identifier id) {
        return SCREENS.containsKey(id);
    }

    public static void open(MinecraftClient client, Identifier id) {
        if (client == null) return;
        AetheriumScreenFactory factory = SCREENS.get(id);
        if (factory == null) {
            client.setScreen(new com.aetherium.guimod.screen.AetheriumRouterScreen(client.currentScreen));
            return;
        }
        client.setScreen(factory.create(client.currentScreen));
    }

    public static void close(MinecraftClient client) {
        if (client != null) client.setScreen(null);
    }
}
