package com.aetherium.guimod.screen;

import com.aetherium.guimod.api.AetheriumUiBridge;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import com.aetherium.guimod.api.AetheriumPackBridge;

public final class AetheriumRouterScreen extends Screen {
    private static final int GOLD = 0xFFE6C77A;
    private static final int MUTED = 0xFFC9C2D8;
    private final Screen parent;
    private final boolean architect;

    public AetheriumRouterScreen(Screen parent) {
        this(parent, false);
    }

    public AetheriumRouterScreen(Screen parent, boolean architect) {
        super(Component.literal(architect ? "AETHERIUM · ARQUITECTO" : "AETHERIUM"));
        this.parent = parent;
        this.architect = architect;
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor context) {
        int mouseX = (int) context.mouseX();
        int mouseY = (int) context.mouseY();
        context.fillGradient(0, 0, width, height, 0xFF17162B, 0xFF080A14);
        if (!AetheriumPackBridge.panel(context, 22, 22, width - 44, height - 44)) {
            context.fill(22, 22, width - 22, height - 22, 0xE91A1A2D);
            context.fill(22, 22, width - 22, 25, 0xFFE6C77A);
        }
        drawHeaderSigil(context, width / 2 - 12, 26);
        drawRouterArtwork(context);
        context.centeredText(font, "A E T H E R I U M", width / 2, 42, GOLD);
        context.centeredText(font,
                architect ? "CENTRO DE CONTROL DEL ARQUITECTO" : "NEXUS DEL JUGADOR",
                width / 2, 64, 0xFFFFFFFF);
        context.centeredText(font,
                architect ? "Herramientas administrativas · permisos validados por el servidor"
                        : "El mundo decidirá qué hacer contigo.",
                width / 2, 82, MUTED);
        context.fill(width / 2 - 190, 98, width / 2 + 190, 99, 0x887E79B8);

        String[] labels = architect
                ? new String[]{"MUNDOS", "ENTIDADES", "NPC", "DIVINIDADES", "RAZAS Y CLASES",
                    "REINOS", "ECONOMÍA", "MISIONES", "EVENTOS", "SISTEMA"}
                : new String[]{"RAZAS", "CLASES", "HABILIDADES", "MISIONES", "FACCIONES", "MUNDO"};
        int columns = 2;
        int gap = 14;
        int buttonWidth = Math.min(320, (width - 100 - gap) / columns);
        int buttonHeight = architect ? 44 : 58;
        int totalRows = (labels.length + columns - 1) / columns;
        int totalHeight = totalRows * (buttonHeight + gap) - gap;
        int startY = Math.max(116, (height - totalHeight) / 2 - 4);
        int startX = width / 2 - buttonWidth - gap / 2;
        for (int i = 0; i < labels.length; i++) {
            int x = startX + (i % columns) * (buttonWidth + gap);
            int y = startY + (i / columns) * (buttonHeight + gap);
            drawButton(context, x, y, buttonWidth, buttonHeight, labels[i],
                    mouseX, mouseY);
            String[] playerGlyphs = {"◇", "⚔", "✧", "▤", "♜", "◎"};
            String[] architectGlyphs = {"✥", "♜", "♟", "✦", "◇", "♛", "◈", "▤", "✧", "⚙"};
            drawMenuEmblem(context, x + 10, y + (buttonHeight - 26) / 2, 26, i,
                    architect ? architectGlyphs[i] : playerGlyphs[i]);
        }
        drawButton(context, width / 2 - 72, height - 66, 144, 30, "CERRAR", mouseX, mouseY);
        super.extractRenderState(context);
    }

    private void drawRouterArtwork(GuiGraphicsExtractor context) {
        if (minecraft == null) return;
        Identifier texture = Identifier.fromNamespaceAndPath("aetherium", architect
                ? "textures/gui/menus/demoniaco_integrado.png"
                : "textures/gui/menus/celestial_integrado.png");
        if (minecraft.getResourceManager().getResource(texture).isEmpty()) return;
        int x = width - 132, y = 26, w = 104, h = 76;
        context.blit(GuiPipeline.TEXTURED, texture, x, y, 0, 0,
                w, h, 1747, 1616, 0xF2FFFFFF);
        context.outline(x - 2, y - 2, w + 4, h + 4, GOLD);
        context.fill(x - 2, y + h + 1, x + w + 2, y + h + 3, 0x887E79B8);
    }

    private void drawHeaderSigil(GuiGraphicsExtractor context, int x, int y) {
        context.fill(x, y, x + 24, y + 24, 0xE91B1A2D);
        context.fill(x, y, x + 24, y + 2, GOLD);
        context.fill(x, y + 22, x + 24, y + 24, GOLD);
        context.fill(x, y, x + 2, y + 24, GOLD);
        context.fill(x + 22, y, x + 24, y + 24, GOLD);
        context.centeredText(font, "✦", x + 12, y + 7, GOLD);
    }

    private void drawMenuEmblem(GuiGraphicsExtractor context, int x, int y, int size, int index, String glyph) {
        int[] accents = {0xFFBFA4F2, 0xFF72C9B5, 0xFFE5B96C, 0xFF91A9E8, 0xFFC88B9F};
        int accent = accents[Math.floorMod(index, accents.length)];
        context.fill(x, y, x + size, y + size, 0xE91B1A2D);
        context.fill(x, y, x + size, y + 2, accent);
        context.fill(x, y + size - 2, x + size, y + size, accent);
        context.fill(x, y, x + 2, y + size, accent);
        context.fill(x + size - 2, y, x + size, y + size, accent);
        context.centeredText(font, glyph, x + size / 2, y + size / 2 - 4, accent);
    }

    private void drawButton(GuiGraphicsExtractor context, int x, int y, int w, int h,
                            String label, int mouseX, int mouseY) {
        if (AetheriumPackBridge.button(context, font, x, y, w, h, Component.literal(label), false, mouseX, mouseY)) return;
        boolean hovered = mouseX >= x && mouseX <= x + w && mouseY >= y && mouseY <= y + h;
        int fill = hovered ? 0xFF40334E : 0xFF222237;
        int edge = hovered ? GOLD : 0xFF665978;
        context.fill(x, y, x + w, y + h, fill);
        context.fill(x, y, x + w, y + 2, edge);
        context.fill(x, y + h - 2, x + w, y + h, edge);
        context.fill(x, y, x + 2, y + h, edge);
        context.fill(x + w - 2, y, x + w, y + h, edge);
        context.centeredText(font, label, x + w / 2, y + h / 2 - 4,
                hovered ? GOLD : 0xFFF1ECF7);
    }

    @Override
    public boolean mouseClicked(net.minecraft.client.input.MouseButtonEvent event, boolean doubleClick) {
        double mouseX = event.x();
        double mouseY = event.y();
        int button = event.button();
        if (button != 0) return super.mouseClicked(event, doubleClick);
        if (inside(mouseX, mouseY, width / 2 - 72, height - 66, 144, 30)) {
            if (minecraft != null) minecraft.setScreenAndShow(parent);
            return true;
        }
        String[] labels = architect
                ? new String[]{"MUNDOS", "ENTIDADES", "NPC", "DIVINIDADES", "RAZAS Y CLASES",
                    "REINOS", "ECONOMÍA", "MISIONES", "EVENTOS", "SISTEMA"}
                : new String[]{"RAZAS", "CLASES", "HABILIDADES", "MISIONES", "FACCIONES", "MUNDO"};
        int columns = 2;
        int gap = 14;
        int buttonWidth = Math.min(320, (width - 100 - gap) / columns);
        int buttonHeight = architect ? 44 : 58;
        int totalRows = (labels.length + columns - 1) / columns;
        int totalHeight = totalRows * (buttonHeight + gap) - gap;
        int startY = Math.max(116, (height - totalHeight) / 2 - 4);
        int startX = width / 2 - buttonWidth - gap / 2;
        for (int i = 0; i < labels.length; i++) {
            int x = startX + (i % columns) * (buttonWidth + gap);
            int y = startY + (i / columns) * (buttonHeight + gap);
            if (inside(mouseX, mouseY, x, y, buttonWidth, buttonHeight)) {
                String slug = architect ? architectSlug(labels[i]) : playerSlug(labels[i]);
                String id = architect ? "aetherium:architect/" + slug : "aetherium:player/" + slug;
                AetheriumUiBridge.open(minecraft, Identifier.parse(id));
                return true;
            }
        }
        return super.mouseClicked(event, doubleClick);
    }

    private String architectSlug(String label) {
        return switch (label) {
            case "MUNDOS" -> "worlds";
            case "RAZAS Y CLASES" -> "races-classes";
            case "ECONOMÍA" -> "economy";
            default -> label.toLowerCase().replace(' ', '-');
        };
    }

    private String playerSlug(String label) {
        return switch (label) {
            case "RAZAS" -> "races";
            case "CLASES" -> "classes";
            case "HABILIDADES" -> "skills";
            case "MISIONES" -> "quests";
            case "FACCIONES" -> "factions";
            case "MUNDO" -> "world";
            default -> label.toLowerCase();
        };
    }

    private boolean inside(double mx, double my, int x, int y, int w, int h) {
        return mx >= x && mx <= x + w && my >= y && my <= y + h;
    }

    @Override
    public boolean keyPressed(net.minecraft.client.input.KeyEvent event) {
        int keyCode = event.key();
        if (keyCode == 256) {
            if (minecraft != null) minecraft.setScreenAndShow(parent);
            return true;
        }
        return super.keyPressed(event);
    }

    @Override
    public boolean isPauseScreen() { return false; }
}
