package com.clumps.screen;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class DefaultMacrosScreen extends Screen {
	private final Screen parent;
	private ButtonWidget backButton;

	public DefaultMacrosScreen(Screen parent) {
		super(Text.literal("Larviette Macros - Default"));
		this.parent = parent;
	}

	@Override
	protected void init() {
		super.init();

		int centerX = this.width / 2;

		// Empty state message
		ButtonWidget emptyMessage = ButtonWidget.builder(Text.literal("No default macros available"), button -> {
			// Just a placeholder button for display
		}).dimensions(centerX - 100, this.height / 2 - 20, 200, 20).build();
		emptyMessage.active = false;
		this.addDrawableChild(emptyMessage);

		// Back Button
		this.backButton = ButtonWidget.builder(Text.literal("Back"), button -> {
			this.client.setScreen(new LarvietteMacrosScreen(this.parent));
		}).dimensions(centerX - 100, this.height - 30, 200, 20).build();
		this.addDrawableChild(this.backButton);
	}

	@Override
	public void render(DrawContext context, int mouseX, int mouseY, float delta) {
		this.renderBackground(context);
		context.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, 20, 0xFFFFFF);
		super.render(context, mouseX, mouseY, delta);
	}

	@Override
	public boolean shouldCloseOnEsc() {
		return true;
	}
}