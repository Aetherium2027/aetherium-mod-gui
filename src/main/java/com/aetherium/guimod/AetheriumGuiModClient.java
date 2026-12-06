package com.aetherium.guimod;

import com.aetherium.guimod.api.AetheriumUiBridge;
import com.aetherium.guimod.screen.AetheriumRouterScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public final class AetheriumGuiModClient implements ClientModInitializer {
    public static final String MOD_ID = "aetherium_gui_mod";
    private static KeyBinding openKey;
    private boolean wasChordDown;

    @Override
    public void onInitializeClient() {
        AetheriumUiBridge.register("aetherium:player/main", AetheriumRouterScreen::new);
        AetheriumUiBridge.register("aetherium:architect/main", AetheriumRouterScreen::new);
        openKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.aetherium_gui_mod.open",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_E,
                "category.aetherium_gui_mod"
        ));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null || client.currentScreen != null && !(client.currentScreen instanceof AetheriumRouterScreen)) {
                wasChordDown = false;
                return;
            }
            boolean chordDown = openKey.isPressed() && InputUtil.isKeyPressed(client.getWindow(), GLFW.GLFW_KEY_A);
            if (chordDown && !wasChordDown) {
                AetheriumUiBridge.open(client, Identifier.of("aetherium", "player/main"));
            }
            wasChordDown = chordDown;
        });
    }
}
