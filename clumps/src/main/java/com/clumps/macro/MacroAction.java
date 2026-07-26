package com.clumps.macro;

public class MacroAction {
	public enum ActionType {
		KEY_PRESS,
		MOUSE_LEFT_CLICK,
		MOUSE_RIGHT_CLICK,
		MOUSE_SCROLL_UP,
		MOUSE_SCROLL_DOWN
	}

	private ActionType type;
	private int keyCode;
	private int duration;
	private int delay;

	public MacroAction(ActionType type, int keyCode, int duration, int delay) {
		this.type = type;
		this.keyCode = keyCode;
		this.duration = duration;
		this.delay = delay;
	}

	public ActionType getType() {
		return type;
	}

	public int getKeyCode() {
		return keyCode;
	}

	public void setKeyCode(int keyCode) {
		this.keyCode = keyCode;
	}

	public int getDuration() {
		return duration;
	}

	public void setDuration(int duration) {
		this.duration = duration;
	}

	public int getDelay() {
		return delay;
	}

	public void setDelay(int delay) {
		this.delay = delay;
	}
}