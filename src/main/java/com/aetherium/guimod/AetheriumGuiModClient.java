package com.aetherium.guimod;

import com.aetherium.guimod.api.AetheriumUiBridge;
import com.aetherium.guimod.screen.AetheriumCategoryScreen;
import com.aetherium.guimod.screen.AetheriumRouterScreen;
import com.aetherium.guimod.network.AetheriumUiPayload;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public final class AetheriumGuiModClient implements ClientModInitializer {
    public static final String MOD_ID = "aetherium_gui_mod";
    private KeyBinding openKey;
    private boolean wasChordDown;

    @Override
    public void onInitializeClient() {
        AetheriumUiBridge.register("aetherium:player/main", AetheriumRouterScreen::new);
        registerImagesModuleIfPresent();
        AetheriumUiBridge.register("aetherium:architect/main", AetheriumRouterScreen::new);
        AetheriumUiBridge.register("aetherium:player/races",
                parent -> new AetheriumCategoryScreen(parent, "RAZAS", "Explora las razas disponibles en AETHERIUM."));
        AetheriumUiBridge.register("aetherium:player/classes",
                parent -> new AetheriumCategoryScreen(parent, "CLASES", "Consulta las clases y sus caminos de evolución."));
        AetheriumUiBridge.register("aetherium:player/skills",
                parent -> new AetheriumCategoryScreen(parent, "HABILIDADES", "Revisa habilidades, requisitos y progresión."));
        AetheriumUiBridge.register("aetherium:player/quests",
                parent -> new AetheriumCategoryScreen(parent, "MISIONES", "Tus contratos, aventuras y objetivos."));
        PayloadTypeRegistry.playS2C().register(AetheriumUiPayload.ID, AetheriumUiPayload.CODEC);
        ClientPlayNetworking.registerGlobalReceiver(AetheriumUiPayload.ID, (payload, context) -> {
            context.client().execute(() -> {
                Identifier target = payload.action() == 2
                        ? Identifier.of("aetherium", "architect/main")
                        : Identifier.of("aetherium", "player/main");
                AetheriumUiBridge.open(context.client(), target);
            });
        });
        openKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.aetherium_gui_mod.open",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_E,
                "category.aetherium_gui_mod"
        ));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) {
                wasChordDown = false;
                return;
            }
            boolean chordDown = openKey.isPressed()
                    && InputUtil.isKeyPressed(client.getWindow().getHandle(), GLFW.GLFW_KEY_A);
            if (chordDown && !wasChordDown
                    && (client.currentScreen == null
                    || client.currentScreen instanceof AetheriumRouterScreen
                    || client.currentScreen instanceof AetheriumCategoryScreen
                    || client.currentScreen instanceof net.minecraft.client.gui.screen.ingame.InventoryScreen)) {
                AetheriumUiBridge.open(client, Identifier.of("aetherium", "player/main"));
            }
            wasChordDown = chordDown;
        });
    }

    private void registerImagesModuleIfPresent() {
        if (!FabricLoader.getInstance().isModLoaded("aetherium_imagenes")) return;
        AetheriumUiBridge.register("aetherium:player/main", parent -> {
            try {
                Class<?> screenType = Class.forName("com.aetherium.imagenes.AetheriumFullScreen");
                Object screen = screenType.getConstructor().newInstance();
                return (Screen) screen;
            } catch (ReflectiveOperationException | ClassCastException exception) {
                LOGGER.warn("AETHERIUM-IMAGENES was detected but its screen could not be opened; using the router fallback.", exception);
                return new AetheriumRouterScreen(parent);
            }
        });
        LOGGER.info("AETHERIUM-IMAGENES detected; player main route connected.");
    }

    private static final org.slf4j.Logger LOGGER =
            org.slf4j.LoggerFactory.getLogger("aetherium_gui_mod");
}
