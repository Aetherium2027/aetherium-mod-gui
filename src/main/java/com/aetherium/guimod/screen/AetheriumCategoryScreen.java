package com.aetherium.guimod.screen;

import com.aetherium.guimod.api.AetheriumPackBridge;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public final class AetheriumCategoryScreen extends Screen {
    private final Screen parent;
    private final String heading;
    private final String description;

    public AetheriumCategoryScreen(Screen parent, String heading, String description) {
        super(Text.literal(heading));
        this.parent = parent;
        this.heading = heading;
        this.description = description;
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fillGradient(0, 0, width, height, 0xFF17162B, 0xFF080A14);
        if (!AetheriumPackBridge.panel(context, 22, 22, width - 44, height - 44)) {
            context.fill(22, 22, width - 22, height - 22, 0xE91A1A2D);
            context.fill(22, 22, width - 22, 25, 0xFFE6C77A);
        }
        context.drawCenteredTextWithShadow(textRenderer, "A E T H E R I U M", width / 2, 42, 0xFFE6C77A);
        context.drawCenteredTextWithShadow(textRenderer, heading, width / 2, height / 2 - 32, 0xFFFFFFFF);
        context.drawCenteredTextWithShadow(textRenderer, description, width / 2, height / 2 - 8, 0xFFC9C2D8);
        context.drawCenteredTextWithShadow(textRenderer,
                "La información y las acciones se sincronizarán con el servidor.",
                width / 2, height / 2 + 18, 0xFFAAA3BA);
        boolean hovered = mouseX >= width / 2 - 72 && mouseX <= width / 2 + 72
                && mouseY >= height - 66 && mouseY <= height - 36;
        if (AetheriumPackBridge.button(context, textRenderer, width / 2 - 72, height - 66,
                144, 30, Text.literal("VOLVER"), false, mouseX, mouseY)) {
            super.render(context, mouseX, mouseY, delta);
            return;
        }
        int edge = hovered ? 0xFFE6C77A : 0xFF665978;
        context.fill(width / 2 - 72, height - 66, width / 2 + 72, height - 36,
                hovered ? 0xFF40334E : 0xFF222237);
        context.fill(width / 2 - 72, height - 66, width / 2 + 72, height - 64, edge);
        context.fill(width / 2 - 72, height - 38, width / 2 + 72, height - 36, edge);
        context.drawCenteredTextWithShadow(textRenderer, "VOLVER", width / 2, height - 56,
                hovered ? 0xFFE6C77A : 0xFFF1ECF7);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0 && mouseX >= width / 2 - 72 && mouseX <= width / 2 + 72
                && mouseY >= height - 66 && mouseY <= height - 36) {
            if (client != null) client.setScreen(parent);
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, button);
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
