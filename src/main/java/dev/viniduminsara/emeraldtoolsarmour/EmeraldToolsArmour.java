package dev.viniduminsara.emeraldtoolsarmour;

import dev.viniduminsara.emeraldtoolsarmour.item.ModItems;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class EmeraldToolsArmour implements ModInitializer {
	public static final String MOD_ID = "emeraldtoolsarmour";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("Hello Fabric world!");

		ModItems.registerModItems();
	}
}