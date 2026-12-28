package com.aetherium.guimod;

import com.aetherium.guimod.api.AetheriumUiBridge;
import com.aetherium.guimod.screen.AetheriumCategoryScreen;
import com.aetherium.guimod.screen.AetheriumPlayerMenuScreen;
import com.aetherium.guimod.screen.AetheriumRouterScreen;
import com.mojang.blaze3d.platform.InputConstants;
import com.aetherium.guimod.network.AetheriumUiPayload;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.resources.ResourceLocation;
import org.lwjgl.glfw.GLFW;

public final class AetheriumGuiModClient implements ClientModInitializer {
    public static final String MOD_ID = "aetherium_gui_mod";
    private KeyMapping openKey;

    @Override
    public void onInitializeClient() {
        AetheriumUiBridge.register("aetherium:player/main", AetheriumPlayerMenuScreen::new);
        registerImagesModuleIfPresent();
        AetheriumUiBridge.register("aetherium:architect/main", parent -> new AetheriumRouterScreen(parent, true));
        AetheriumUiBridge.register("aetherium:player/races",
                parent -> new AetheriumCategoryScreen(parent, "RAZAS", "Explora las razas disponibles en AETHERIUM."));
        AetheriumUiBridge.register("aetherium:player/classes",
                parent -> new AetheriumCategoryScreen(parent, "CLASES", "Consulta las clases y sus caminos de evolución."));
        AetheriumUiBridge.register("aetherium:player/skills",
                parent -> new AetheriumCategoryScreen(parent, "HABILIDADES", "Revisa habilidades, requisitos y progresión."));
        AetheriumUiBridge.register("aetherium:player/quests",
                parent -> new AetheriumCategoryScreen(parent, "MISIONES", "Tus contratos, aventuras y objetivos."));
        AetheriumUiBridge.register("aetherium:player/factions",
                parent -> new AetheriumCategoryScreen(parent, "FACCIONES", "Alianzas, órdenes y grupos del mundo."));
        AetheriumUiBridge.register("aetherium:player/world",
                parent -> new AetheriumCategoryScreen(parent, "MUNDO", "Descubre regiones, dimensiones y lugares."));
        AetheriumUiBridge.register("aetherium:player/profile",
                parent -> new AetheriumCategoryScreen(parent, "PERFIL", "Tu identidad, atributos y progreso en AETHERIUM."));
        AetheriumUiBridge.register("aetherium:architect/worlds",
                parent -> new AetheriumCategoryScreen(parent, "MUNDOS", "Gestiona dimensiones, regiones y portales."));
        AetheriumUiBridge.register("aetherium:architect/entities",
                parent -> new AetheriumCategoryScreen(parent, "ENTIDADES", "Administra criaturas, jefes y comportamiento."));
        AetheriumUiBridge.register("aetherium:architect/npc",
                parent -> new AetheriumCategoryScreen(parent, "NPC", "Configura personajes, diálogos y rutinas."));
        AetheriumUiBridge.register("aetherium:architect/divinidades",
                parent -> new AetheriumCategoryScreen(parent, "DIVINIDADES", "Administra dioses, demonios y panteones."));
        AetheriumUiBridge.register("aetherium:architect/races-classes",
                parent -> new AetheriumCategoryScreen(parent, "RAZAS Y CLASES", "Configura linajes, clases y evoluciones."));
        AetheriumUiBridge.register("aetherium:architect/reinos",
                parent -> new AetheriumCategoryScreen(parent, "REINOS", "Gestiona territorios, gobiernos y guerras."));
        AetheriumUiBridge.register("aetherium:architect/economy",
                parent -> new AetheriumCategoryScreen(parent, "ECONOMÍA", "Controla monedas, mercados y transacciones."));
        AetheriumUiBridge.register("aetherium:architect/misiones",
                parent -> new AetheriumCategoryScreen(parent, "MISIONES", "Diseña contratos, campañas y recompensas."));
        AetheriumUiBridge.register("aetherium:architect/eventos",
                parent -> new AetheriumCategoryScreen(parent, "EVENTOS", "Programa eventos y sucesos del mundo."));
        AetheriumUiBridge.register("aetherium:architect/sistema",
                parent -> new AetheriumCategoryScreen(parent, "SISTEMA", "Configura módulos, permisos y estado del servidor."));
        if (FabricLoader.getInstance().isModLoaded("aetherium_imagenes")) {
            registerImagesCategory("aetherium:player/races", "Razas");
            registerImagesCategory("aetherium:player/classes", "Clases");
            registerImagesCategory("aetherium:player/skills", "Habilidades");
        }
        PayloadTypeRegistry.playS2C().register(AetheriumUiPayload.ID, AetheriumUiPayload.CODEC);
        ClientPlayNetworking.registerGlobalReceiver(AetheriumUiPayload.ID, (payload, context) -> {
            context.client().execute(() -> {
                ResourceLocation target = payload.action() == 2
                        ? ResourceLocation.fromNamespaceAndPath("aetherium", "architect/main")
                        : ResourceLocation.fromNamespaceAndPath("aetherium", "player/main");
                AetheriumUiBridge.open(context.client(), target);
            });
        });
        openKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.aetherium_gui_mod.open",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_E,
                "category.aetherium_gui_mod"
        ));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) return;
            if (!openKey.consumeClick()) return;
            if (isAetheriumPanel(client.currentScreen)) {
                client.setScreen(null);
            } else if (client.currentScreen == null) {
                AetheriumUiBridge.open(client, ResourceLocation.fromNamespaceAndPath("aetherium", "player/main"));
            }
        });
    }

    private boolean isAetheriumPanel(Screen screen) {
        if (screen == null) return false;
        if (screen instanceof AetheriumRouterScreen || screen instanceof AetheriumCategoryScreen || screen instanceof AetheriumPlayerMenuScreen) return true;
        return screen.getClass().getName().startsWith("com.aetherium.imagenes.");
    }

    private void registerImagesCategory(String route, String section) {
        AetheriumUiBridge.register(route, parent -> {
            try {
                Class<?> screenType = Class.forName("com.aetherium.imagenes.AetheriumFullScreen");
                Object screen = screenType.getConstructor(Screen.class, String.class).newInstance(parent, section);
                return (Screen) screen;
            } catch (ReflectiveOperationException | ClassCastException exception) {
                LOGGER.warn("Could not open IMAGENES category {}; using fallback.", section, exception);
                return new AetheriumCategoryScreen(parent, section.toUpperCase(),
                        "La categoría se abrirá cuando AETHERIUM-IMAGENES esté disponible.");
            }
        });
    }

    private void registerImagesModuleIfPresent() {
        if (!FabricLoader.getInstance().isModLoaded("aetherium_imagenes")) return;
        AetheriumUiBridge.register("aetherium:player/main", parent -> {
            try {
                Class<?> screenType = Class.forName("com.aetherium.imagenes.AetheriumInventoryScreen");
                Object screen = screenType.getConstructor(Screen.class).newInstance(parent);
                return (Screen) screen;
            } catch (ReflectiveOperationException | ClassCastException exception) {
                LOGGER.warn("AETHERIUM inventory screen could not be opened; falling back to the IMAGENES home screen.", exception);
                try {
                    Class<?> screenType = Class.forName("com.aetherium.imagenes.AetheriumFullScreen");
                    Object screen = screenType.getConstructor(Screen.class, String.class).newInstance(parent, "Inicio");
                    return (Screen) screen;
                } catch (ReflectiveOperationException | ClassCastException fallbackException) {
                    LOGGER.warn("AETHERIUM-IMAGENES fallback screen could not be opened; using the router fallback.", fallbackException);
                    return new AetheriumRouterScreen(parent);
                }
            }
        });
        LOGGER.info("AETHERIUM-IMAGENES detected; player main route connected.");
    }

    private static final org.slf4j.Logger LOGGER =
            org.slf4j.LoggerFactory.getLogger("aetherium_gui_mod");
}
