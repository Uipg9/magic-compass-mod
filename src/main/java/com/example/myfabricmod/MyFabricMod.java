package com.example.myfabricmod;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MyFabricMod implements ModInitializer {
	public static final String MOD_ID = "myfabricmod";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("Initializing " + MOD_ID + " for Minecraft 1.21.11");
		
		// Future features will be added here
		
		LOGGER.info(MOD_ID + " initialized successfully!");
	}
}
