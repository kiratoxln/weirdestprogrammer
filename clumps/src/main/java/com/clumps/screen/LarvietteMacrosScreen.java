package com.clumps.screen;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import com.clumps.Clumps;

@Environment(EnvType.CLIENT)
public class LarvietteMacrosScreen extends Screen {
	private final Screen parent;
	private ButtonWidget defaultTabButton;
	private ButtonWidget editorTabButton;
	private ButtonWidget backButton;
	private int currentTab = 0; // 0 = Default, 1 = Macro Editor

	public LarvietteMacrosScreen(Screen parent) {
		super(Text.literal("Larviette Macros"));
		this.parent = parent;
	}

	@Override
	protected void init() {
		super.init();

		int centerX = this.width / 2;
		int tabY = 30;

		// Default Tab Button
		this.defaultTabButton = ButtonWidget.builder(Text.literal("Default"), button -> {
			this.currentTab = 0;
			this.client.setScreen(new DefaultMacrosScreen(this));
		}).dimensions(centerX - 150, tabY, 140, 20).build();
		this.addDrawableChild(this.defaultTabButton);

		// Macro Editor Tab Button
		this.editorTabButton = ButtonWidget.builder(Text.literal("Macro Editor"), button -> {
			this.currentTab = 1;
			this.client.setScreen(new MacroEditorScreen(this));
		}).dimensions(centerX + 10, tabY, 140, 20).build();
		this.addDrawableChild(this.editorTabButton);

		// Back Button
		this.backButton = ButtonWidget.builder(Text.literal("Back"), button -> {
			this.client.setScreen(this.parent);
		}).dimensions(centerX - 100, this.height - 30, 200, 20).build();
		this.addDrawableChild(this.backButton);
	}

	@Override
	public void render(DrawContext context, int mouseX, int mouseY, float delta) {
		this.renderBackground(context);
		context.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, 10, 0xFFFFFF);
		super.render(context, mouseX, mouseY, delta);
	}

	@Override
	public boolean shouldCloseOnEsc() {
		return true;
	}
}