package com.clumps.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import com.clumps.Clumps;

@Environment(EnvType.CLIENT)
public class ClumpsClient implements ClientModInitializer {

	@Override
	public void onInitializeClient() {
		Clumps.LOGGER.info("Initializing Clumps client!");
		
		ScreenEvents.AFTER_INIT.register((client, screen, scaledWidth, scaledHeight) -> {
			// Client initialization
		});
	}
}