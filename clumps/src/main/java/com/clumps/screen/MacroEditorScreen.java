package com.clumps.screen;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import com.clumps.Clumps;
import com.clumps.macro.Macro;
import java.util.Map;

@Environment(EnvType.CLIENT)
public class MacroEditorScreen extends Screen {
	private final Screen parent;
	private TextFieldWidget macroNameField;
	private ButtonWidget createNewButton;
	private ButtonWidget importButton;
	private ButtonWidget backButton;

	public MacroEditorScreen(Screen parent) {
		super(Text.literal("Larviette Macros - Macro Editor"));
		this.parent = parent;
	}

	@Override
	protected void init() {
		super.init();

		int centerX = this.width / 2;
		int startY = this.height / 4;

		// Macro Name Input
		this.macroNameField = new TextFieldWidget(this.textRenderer, centerX - 100, startY, 200, 20, Text.literal("Macro Name"));
		this.macroNameField.setMaxLength(32);
		this.addDrawableChild(this.macroNameField);

		// Create New Macro Button
		this.createNewButton = ButtonWidget.builder(Text.literal("Create New Macro"), button -> {
			String macroName = this.macroNameField.getText();
			if (!macroName.isEmpty()) {
				Macro newMacro = new Macro(macroName);
				this.client.setScreen(new MacroConfigScreen(this, newMacro));
			}
		}).dimensions(centerX - 100, startY + 30, 200, 20).build();
		this.addDrawableChild(this.createNewButton);

		// Import Macro Button
		this.importButton = ButtonWidget.builder(Text.literal("Import Macro"), button -> {
			// TODO: Implement file browser for importing macros
		}).dimensions(centerX - 100, startY + 60, 200, 20).build();
		this.addDrawableChild(this.importButton);

		// Display loaded macros
		Map<String, Macro> loadedMacros = Clumps.macroManager.getLoadedMacros();
		int yOffset = startY + 100;
		for (Map.Entry<String, Macro> entry : loadedMacros.entrySet()) {
			final String macroName = entry.getKey();
			ButtonWidget macroButton = ButtonWidget.builder(Text.literal(macroName), button -> {
				Macro macro = Clumps.macroManager.getMacro(macroName);
				if (macro != null) {
					this.client.setScreen(new MacroConfigScreen(this, macro));
				}
			}).dimensions(centerX - 100, yOffset, 200, 20).build();
			this.addDrawableChild(macroButton);
			yOffset += 25;
		}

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