package com.aetherium.guimod.screen;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

/** Category landing page; live catalogue data will be supplied by the server bridge. */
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
    protected void init() {
        addDrawableChild(ButtonWidget.builder(Text.literal("VOLVER"), button -> {
            if (this.client != null) this.client.setScreen(parent);
        }).dimensions(this.width / 2 - 70, this.height - 64, 140, 28).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, width, height, 0xE8101020);
        context.fill(24, 24, width - 24, height - 24, 0xE8201B35);
        context.drawCenteredTextWithShadow(textRenderer, "A E T H E R I U M", width / 2, 48, 0xFFE6D39A);
        context.drawCenteredTextWithShadow(textRenderer, heading, width / 2, height / 2 - 24, 0xFFFFFFFF);
        context.drawCenteredTextWithShadow(textRenderer, description, width / 2, height / 2 + 4, 0xFFD7D2E8);
        context.drawCenteredTextWithShadow(textRenderer, "Los datos y desbloqueos se sincronizarán con el servidor.",
                width / 2, height / 2 + 28, 0xFFB9B2C9);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() { return false; }
}
