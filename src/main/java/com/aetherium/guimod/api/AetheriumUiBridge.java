package com.aetherium.guimod.api;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

/** Central screen registry. Image/layout modules can register factories without being hard dependencies. */
public final class AetheriumUiBridge {
    private static final Map<Identifier, AetheriumScreenFactory> SCREENS = new ConcurrentHashMap<>();

    private AetheriumUiBridge() { }

    public static void register(String id, AetheriumScreenFactory factory) {
        SCREENS.put(Identifier.parse(id), factory);
    }

    public static boolean isRegistered(Identifier id) {
        return SCREENS.containsKey(id);
    }

    public static void open(Minecraft client, Identifier id) {
        if (client == null) return;
        AetheriumScreenFactory factory = SCREENS.get(id);
        if (factory == null) {
            client.gui.setScreen(new com.aetherium.guimod.screen.AetheriumRouterScreen(client.gui.screen()));
            return;
        }
        client.gui.setScreen(factory.create(client.gui.screen()));
    }

    public static void close(Minecraft client) {
        if (client != null) client.gui.setScreen(null);
    }
}
