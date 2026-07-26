package com.clumps;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.clumps.manager.MacroManager;
import com.clumps.manager.XPClumpManager;

public class Clumps implements ModInitializer {
	public static final String MOD_ID = "clumps";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static MacroManager macroManager;
	public static XPClumpManager xpClumpManager;

	@Override
	public void onInitialize() {
		LOGGER.info("Initializing Clumps mod!");
		
		macroManager = new MacroManager();
		xpClumpManager = new XPClumpManager();
		
		macroManager.initialize();
		xpClumpManager.initialize();
		
		LOGGER.info("Clumps mod initialized successfully!");
	}
}