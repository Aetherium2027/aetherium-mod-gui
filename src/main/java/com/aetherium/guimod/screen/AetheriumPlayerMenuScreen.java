package com.aetherium.guimod.screen;

import com.aetherium.guimod.api.AetheriumPackBridge;
import com.aetherium.guimod.api.AetheriumUiBridge;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public final class AetheriumPlayerMenuScreen extends Screen {
    private static final int GOLD = 0xFFE6C77A;
    private static final int MUTED = 0xFFC9C2D8;
    private static final String[] LABELS = {"RAZAS", "CLASES", "HABILIDADES", "MISIONES", "FACCIONES", "MUNDO"};
    private static final String[] ROUTES = {"races", "classes", "skills", "quests", "factions", "world"};
    private static final String[] GLYPHS = {"◇", "⚔", "✧", "▤", "♜", "◎"};
    private final Screen parent;

    public AetheriumPlayerMenuScreen(Screen parent) {
        super(Component.literal("AETHERIUM · NEXUS DEL JUGADOR"));
        this.parent = parent;
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor context) {
        int mouseX = (int) context.mouseX();
        int mouseY = (int) context.mouseY();
        context.fillGradient(0, 0, width, height, 0xFF17162B, 0xFF080A14);
        if (!AetheriumPackBridge.panel(context, 18, 18, width - 36, height - 36)) {
            context.fill(18, 18, width - 18, height - 18, 0xEE171629);
            context.fill(18, 18, width - 18, 21, GOLD);
            context.fill(18, height - 21, width - 18, height - 18, GOLD);
        }
        drawArtwork(context);
        context.centeredText(font, "A E T H E R I U M", width / 2, 35, GOLD);
        context.centeredText(font, "NEXUS DEL JUGADOR", width / 2, 57, 0xFFFFFFFF);
        context.centeredText(font,
                "Tu camino comienza aquí · El mundo decidirá qué hacer contigo.",
                width / 2, 75, MUTED);
        context.fill(width / 2 - 190, 91, width / 2 + 190, 92, 0x887E79B8);
        int columns = width < 700 ? 2 : 3;
        int gap = 12, available = Math.min(width - 100, 760);
        int cardWidth = (available - gap * (columns - 1)) / columns, cardHeight = 58;
        int rows = (LABELS.length + columns - 1) / columns;
        int totalWidth = columns * cardWidth + (columns - 1) * gap;
        int startX = (width - totalWidth) / 2;
        int startY = Math.max(112, (height - rows * (cardHeight + gap) - 66) / 2 + 34);
        for (int i = 0; i < LABELS.length; i++) {
            int x = startX + (i % columns) * (cardWidth + gap);
            int y = startY + (i / columns) * (cardHeight + gap);
            drawCard(context, x, y, cardWidth, cardHeight, i, mouseX, mouseY);
        }
        drawButton(context, width / 2 - 92, height - 62, 184, 30, "PERFIL DEL VIAJERO", mouseX, mouseY);
        context.centeredText(font, "Pulsa E para cerrar", width / 2, height - 25, MUTED);
        super.extractRenderState(context);
    }

    private void drawArtwork(GuiGraphicsExtractor context) {
        if (minecraft == null) return;
        Identifier texture = Identifier.fromNamespaceAndPath("aetherium", "textures/gui/menus/celestial_integrado.png");
        if (minecraft.getResourceManager().getResource(texture).isEmpty()) return;
        int w = 74, h = 62, x = width / 2 - 37, y = 100;
        context.blit(GuiPipeline.TEXTURED, texture, x, y, 0, 0, w, h, 1747, 1616, 0xF2FFFFFF);
        context.outline(x - 2, y - 2, w + 4, h + 4, GOLD);
    }

    private void drawCard(GuiGraphicsExtractor context, int x, int y, int w, int h, int index, int mouseX, int mouseY) {
        boolean hover = inside(mouseX, mouseY, x, y, w, h);
        int[] accents = {0xFFBFA4F2, 0xFF72C9B5, 0xFFE5B96C, 0xFF91A9E8, 0xFFC88B9F, 0xFF8FB7CE};
        int accent = accents[index];
        context.fill(x, y, x + w, y + h, hover ? 0xFF393047 : 0xE9222036);
        context.fill(x, y, x + w, y + 2, hover ? GOLD : accent);
        context.fill(x, y + h - 2, x + w, y + h, hover ? GOLD : 0xFF5B536B);
        context.fill(x, y, x + 2, y + h, accent);
        int iconX = x + 12, iconY = y + 12;
        context.fill(iconX, iconY, iconX + 34, iconY + 34, 0xFF171629);
        context.outline(iconX, iconY, 34, 34, accent);
        context.centeredText(font, GLYPHS[index], iconX + 17, iconY + 11, accent);
        context.text(font, LABELS[index], x + 58, y + h / 2 - 4, hover ? GOLD : 0xFFF1ECF7);
        context.text(font, "ABRIR SECCIÓN", x + 58, y + h / 2 + 10, MUTED);
        if (hover) context.fill(x + w - 4, y + 6, x + w - 2, y + h - 6, GOLD);
    }

    private void drawButton(GuiGraphicsExtractor context, int x, int y, int w, int h, String label, int mouseX, int mouseY) {
        boolean hover = inside(mouseX, mouseY, x, y, w, h);
        context.fill(x, y, x + w, y + h, hover ? 0xFF40334E : 0xFF222237);
        int edge = hover ? GOLD : 0xFF665978;
        context.fill(x, y, x + w, y + 2, edge);
        context.fill(x, y + h - 2, x + w, y + h, edge);
        context.fill(x, y, x + 2, y + h, edge);
        context.fill(x + w - 2, y, x + w, y + h, edge);
        context.centeredText(font, label, x + w / 2, y + h / 2 - 4, hover ? GOLD : 0xFFF1ECF7);
    }

    @Override
    public boolean mouseClicked(net.minecraft.client.input.MouseButtonEvent event, boolean doubleClick) {
        double mouseX = event.x();
        double mouseY = event.y();
        int button = event.button();
        if (button != 0) return super.mouseClicked(event, doubleClick);
        if (inside(mouseX, mouseY, width / 2 - 92, height - 62, 184, 30)) {
            AetheriumUiBridge.open(minecraft, Identifier.fromNamespaceAndPath("aetherium", "player/profile"));
            return true;
        }
        int columns = width < 700 ? 2 : 3, gap = 12, available = Math.min(width - 100, 760);
        int cardWidth = (available - gap * (columns - 1)) / columns, cardHeight = 58;
        int rows = (LABELS.length + columns - 1) / columns;
        int totalWidth = columns * cardWidth + (columns - 1) * gap, startX = (width - totalWidth) / 2;
        int startY = Math.max(112, (height - rows * (cardHeight + gap) - 66) / 2 + 34);
        for (int i = 0; i < LABELS.length; i++) {
            int x = startX + (i % columns) * (cardWidth + gap);
            int y = startY + (i / columns) * (cardHeight + gap);
            if (inside(mouseX, mouseY, x, y, cardWidth, cardHeight)) {
                AetheriumUiBridge.open(minecraft, Identifier.fromNamespaceAndPath("aetherium", "player/" + ROUTES[i]));
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    private boolean inside(double mx, double my, int x, int y, int w, int h) {
        return mx >= x && mx <= x + w && my >= y && my <= y + h;
    }

    @Override
    public boolean keyPressed(net.minecraft.client.input.KeyEvent event) {
        int keyCode = event.key();
        if (keyCode == 256) {
            if (minecraft != null) minecraft.setScreenAndShow(null);
            return true;
        }
        return super.keyPressed(event);
    }

    @Override
    public boolean isPauseScreen() { return false; }
}
