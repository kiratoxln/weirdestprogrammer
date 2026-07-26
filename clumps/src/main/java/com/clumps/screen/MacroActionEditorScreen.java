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

@Environment(EnvType.CLIENT)
public class MacroActionEditorScreen extends Screen {
	private final Screen parent;
	private final Macro macro;
	private final MacroAction.ActionType actionType;
	private TextFieldWidget keyCodeField;
	private TextFieldWidget durationField;
	private TextFieldWidget delayField;
	private ButtonWidget addButton;
	private ButtonWidget backButton;

	public MacroActionEditorScreen(Screen parent, Macro macro, MacroAction.ActionType actionType) {
		super(Text.literal("Add " + actionType.name()));
		this.parent = parent;
		this.macro = macro;
		this.actionType = actionType;
	}

	@Override
	protected void init() {
		super.init();

		int centerX = this.width / 2;
		int startY = this.height / 4;

		// Key Code Input
		if (this.actionType == MacroAction.ActionType.KEY_PRESS) {
			this.keyCodeField = new TextFieldWidget(this.textRenderer, centerX - 100, startY, 200, 20, Text.literal("Key Code"));
			this.keyCodeField.setMaxLength(3);
			this.addDrawableChild(this.keyCodeField);
			startY += 30;
		}

		// Duration Input
		this.durationField = new TextFieldWidget(this.textRenderer, centerX - 100, startY, 200, 20, Text.literal("Duration (ms)"));
		this.durationField.setText("100");
		this.durationField.setMaxLength(5);
		this.addDrawableChild(this.durationField);

		// Delay Input
		this.delayField = new TextFieldWidget(this.textRenderer, centerX - 100, startY + 30, 200, 20, Text.literal("Delay (ms)"));
		this.delayField.setText("0");
		this.delayField.setMaxLength(5);
		this.addDrawableChild(this.delayField);

		// Add Button
		this.addButton = ButtonWidget.builder(Text.literal("Add Action"), button -> {
			try {
				int keyCode = 0;
				if (this.keyCodeField != null) {
					keyCode = Integer.parseInt(this.keyCodeField.getText());
				}
				int duration = Integer.parseInt(this.durationField.getText());
				int delay = Integer.parseInt(this.delayField.getText());

				MacroAction action = new MacroAction(this.actionType, keyCode, duration, delay);
				this.macro.addAction(action);

				this.client.setScreen(new MacroConfigScreen(this.parent, this.macro));
			} catch (NumberFormatException e) {
				Clumps.LOGGER.error("Invalid input", e);
			}
		}).dimensions(centerX - 100, startY + 70, 200, 20).build();
		this.addDrawableChild(this.addButton);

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