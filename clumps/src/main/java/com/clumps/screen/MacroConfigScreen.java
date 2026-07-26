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
import com.clumps.macro.MacroAction;
import java.io.IOException;
import java.nio.file.Paths;

@Environment(EnvType.CLIENT)
public class MacroConfigScreen extends Screen {
	private final Screen parent;
	private final Macro macro;
	private TextFieldWidget durationField;
	private TextFieldWidget toggleKeyField;
	private ButtonWidget addKeyPressButton;
	private ButtonWidget addMouseClickButton;
	private ButtonWidget addScrollButton;
	private ButtonWidget saveMacroButton;
	private ButtonWidget exportMacroButton;
	private ButtonWidget backButton;

	public MacroConfigScreen(Screen parent, Macro macro) {
		super(Text.literal("Macro Config: " + macro.getName()));
		this.parent = parent;
		this.macro = macro;
	}

	@Override
	protected void init() {
		super.init();

		int centerX = this.width / 2;
		int startY = 30;

		// Duration Input
		this.durationField = new TextFieldWidget(this.textRenderer, centerX - 100, startY, 90, 20, Text.literal("Duration"));
		this.durationField.setText(String.valueOf(this.macro.getTotalDuration()));
		this.addDrawableChild(this.durationField);

		// Toggle Key Input
		this.toggleKeyField = new TextFieldWidget(this.textRenderer, centerX + 20, startY, 90, 20, Text.literal("Toggle Key"));
		this.toggleKeyField.setText(String.valueOf(this.macro.getToggleKey()));
		this.addDrawableChild(this.toggleKeyField);

		// Add Key Press Button
		this.addKeyPressButton = ButtonWidget.builder(Text.literal("Add Key Press"), button -> {
			this.client.setScreen(new MacroActionEditorScreen(this, this.macro, MacroAction.ActionType.KEY_PRESS));
		}).dimensions(centerX - 100, startY + 30, 95, 20).build();
		this.addDrawableChild(this.addKeyPressButton);

		// Add Mouse Click Button
		this.addMouseClickButton = ButtonWidget.builder(Text.literal("Add Mouse Click"), button -> {
			this.client.setScreen(new MacroActionEditorScreen(this, this.macro, MacroAction.ActionType.MOUSE_LEFT_CLICK));
		}).dimensions(centerX + 5, startY + 30, 95, 20).build();
		this.addDrawableChild(this.addMouseClickButton);

		// Add Scroll Button
		this.addScrollButton = ButtonWidget.builder(Text.literal("Add Scroll"), button -> {
			this.client.setScreen(new MacroActionEditorScreen(this, this.macro, MacroAction.ActionType.MOUSE_SCROLL_UP));
		}).dimensions(centerX - 100, startY + 60, 200, 20).build();
		this.addDrawableChild(this.addScrollButton);

		// Display macro actions
		int yOffset = startY + 100;
		for (int i = 0; i < this.macro.getActions().size(); i++) {
			MacroAction action = this.macro.getActions().get(i);
			final int actionIndex = i;
			ButtonWidget actionButton = ButtonWidget.builder(
				Text.literal(actionIndex + ": " + action.getType().name() + " (Duration: " + action.getDuration() + "ms)"),
				button -> {
					// TODO: Edit action
				}
			).dimensions(centerX - 100, yOffset, 180, 20).build();
			this.addDrawableChild(actionButton);

			ButtonWidget deleteButton = ButtonWidget.builder(Text.literal("Delete"), button -> {
				this.macro.removeAction(actionIndex);
				this.client.setScreen(new MacroConfigScreen(this.parent, this.macro));
			}).dimensions(centerX + 90, yOffset, 50, 20).build();
			this.addDrawableChild(deleteButton);

			yOffset += 25;
		}

		// Save Macro Button
		this.saveMacroButton = ButtonWidget.builder(Text.literal("Save Macro"), button -> {
			try {
				int duration = Integer.parseInt(this.durationField.getText());
				int toggleKey = Integer.parseInt(this.toggleKeyField.getText());
				this.macro.setTotalDuration(duration);
				this.macro.setToggleKey(toggleKey);
				Clumps.macroManager.saveMacro(this.macro);
				this.client.setScreen(this.parent);
			} catch (NumberFormatException | IOException e) {
				Clumps.LOGGER.error("Failed to save macro", e);
			}
		}).dimensions(centerX - 100, this.height - 60, 90, 20).build();
		this.addDrawableChild(this.saveMacroButton);

		// Export Macro Button
		this.exportMacroButton = ButtonWidget.builder(Text.literal("Export Macro"), button -> {
			try {
				String exportPath = "clumps/exports/" + this.macro.getName() + ".macro";
				Clumps.macroManager.exportMacro(this.macro.getName(), Paths.get(exportPath));
				Clumps.LOGGER.info("Macro exported to: {}", exportPath);
			} catch (IOException e) {
				Clumps.LOGGER.error("Failed to export macro", e);
			}
		}).dimensions(centerX + 10, this.height - 60, 90, 20).build();
		this.addDrawableChild(this.exportMacroButton);

		// Back Button
		this.backButton = ButtonWidget.builder(Text.literal("Back"), button -> {
			this.client.setScreen(this.parent);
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