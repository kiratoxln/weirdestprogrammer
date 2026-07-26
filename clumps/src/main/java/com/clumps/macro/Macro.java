package com.clumps.macro;

import java.util.*;

public class Macro {
	private String name;
	private List<MacroAction> actions;
	private int toggleKey;
	private int totalDuration;
	private boolean enabled;

	public Macro(String name) {
		this.name = name;
		this.actions = new ArrayList<>();
		this.toggleKey = -1;
		this.totalDuration = 0;
		this.enabled = false;
	}

	public void addAction(MacroAction action) {
		actions.add(action);
	}

	public void removeAction(int index) {
		if (index >= 0 && index < actions.size()) {
			actions.remove(index);
		}
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<MacroAction> getActions() {
		return actions;
	}

	public int getToggleKey() {
		return toggleKey;
	}

	public void setToggleKey(int toggleKey) {
		this.toggleKey = toggleKey;
	}

	public int getTotalDuration() {
		return totalDuration;
	}

	public void setTotalDuration(int totalDuration) {
		this.totalDuration = totalDuration;
	}

	public boolean isEnabled() {
		return enabled;
	}

	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
	}
}