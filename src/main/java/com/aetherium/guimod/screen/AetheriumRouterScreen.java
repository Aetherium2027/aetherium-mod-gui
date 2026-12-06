package com.aetherium.guimod.screen;

import com.aetherium.guimod.api.AetheriumUiBridge;
import com.aetherium.guimod.api.AetheriumPackBridge;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public final class AetheriumRouterScreen extends Screen {
    private static final int GOLD = 0xFFE6C77A;
    private static final int MUTED = 0xFFC9C2D8;
    private final Screen parent;
    private final boolean architect;

    public AetheriumRouterScreen(Screen parent) {
        this(parent, false);
    }

    public AetheriumRouterScreen(Screen parent, boolean architect) {
        super(Text.literal(architect ? "AETHERIUM · ARQUITECTO" : "AETHERIUM"));
        this.parent = parent;
        this.architect = architect;
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fillGradient(0, 0, width, height, 0xFF17162B, 0xFF080A14);
        if (!AetheriumPackBridge.panel(context, 22, 22, width - 44, height - 44)) {
            context.fill(22, 22, width - 22, height - 22, 0xE91A1A2D);
            context.fill(22, 22, width - 22, 25, 0xFFE6C77A);
        }
        context.drawCenteredTextWithShadow(textRenderer, "A E T H E R I U M", width / 2, 42, GOLD);
        context.drawCenteredTextWithShadow(textRenderer,
                architect ? "CENTRO DE CONTROL DEL ARQUITECTO" : "NEXUS DEL JUGADOR",
                width / 2, 64, 0xFFFFFFFF);
        context.drawCenteredTextWithShadow(textRenderer,
                architect ? "Herramientas administrativas · permisos validados por el servidor"
                        : "El mundo decidirá qué hacer contigo.",
                width / 2, 82, MUTED);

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
        }
        drawButton(context, width / 2 - 72, height - 66, 144, 30, "CERRAR", mouseX, mouseY);
        super.render(context, mouseX, mouseY, delta);
    }

    private void drawButton(DrawContext context, int x, int y, int w, int h,
                            String label, int mouseX, int mouseY) {
        if (AetheriumPackBridge.button(context, textRenderer, x, y, w, h, Text.literal(label), false, mouseX, mouseY)) return;
        boolean hovered = mouseX >= x && mouseX <= x + w && mouseY >= y && mouseY <= y + h;
        int fill = hovered ? 0xFF40334E : 0xFF222237;
        int edge = hovered ? GOLD : 0xFF665978;
        context.fill(x, y, x + w, y + h, fill);
        context.fill(x, y, x + w, y + 2, edge);
        context.fill(x, y + h - 2, x + w, y + h, edge);
        context.fill(x, y, x + 2, y + h, edge);
        context.fill(x + w - 2, y, x + w, y + h, edge);
        context.drawCenteredTextWithShadow(textRenderer, label, x + w / 2, y + h / 2 - 4,
                hovered ? GOLD : 0xFFF1ECF7);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button != 0) return super.mouseClicked(mouseX, mouseY, button);
        if (inside(mouseX, mouseY, width / 2 - 72, height - 66, 144, 30)) {
            if (client != null) client.setScreen(parent);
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
                AetheriumUiBridge.open(client, Identifier.of(id));
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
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
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == 256) {
            if (client != null) client.setScreen(parent);
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean shouldPause() { return false; }
}
