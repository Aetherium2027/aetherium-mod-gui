package com.aetherium.guimod.screen;

import com.aetherium.guimod.api.AetheriumUiBridge;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public final class AetheriumRouterScreen extends Screen {
    private final Screen parent;

    public AetheriumRouterScreen(Screen parent) {
        super(Text.literal("AETHERIUM"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int top = Math.max(70, this.height / 4);
        addDrawableChild(ButtonWidget.builder(Text.literal("RAZAS"), b -> open("aetherium:player/races"))
                .dimensions(centerX - 170, top, 160, 32).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("CLASES"), b -> open("aetherium:player/classes"))
                .dimensions(centerX + 10, top, 160, 32).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("HABILIDADES"), b -> open("aetherium:player/skills"))
                .dimensions(centerX - 170, top + 44, 160, 32).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("MISIONES"), b -> open("aetherium:player/quests"))
                .dimensions(centerX + 10, top + 44, 160, 32).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("CERRAR"), b -> closeToParent())
                .dimensions(centerX - 80, top + 104, 160, 28).build());
    }

    private void open(String id) {
        AetheriumUiBridge.open(this.client, Identifier.of(id));
    }

    private void closeToParent() {
        if (this.client != null) this.client.setScreen(parent);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        context.fill(0, 0, width, height, 0xD9101020);
        context.fill(24, 24, width - 24, height - 24, 0xE8201B35);
        context.drawCenteredTextWithShadow(textRenderer, "A E T H E R I U M", width / 2, 42, 0xFFE6D39A);
        context.drawCenteredTextWithShadow(textRenderer, "Panel de navegación · versión 0.1.0", width / 2, 60, 0xFFD7D2E8);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() { return false; }
}
