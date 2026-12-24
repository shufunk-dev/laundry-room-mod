package com.laundryroom;

import com.laundryroom.registry.ModBlockEntities;
import com.laundryroom.registry.ModBlocks;
import com.laundryroom.registry.ModItems;
import com.laundryroom.registry.ModMenuTypes;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LaundryRoomMod implements ModInitializer {
	public static final String MOD_ID = "laundryroom";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModBlocks.register();
		ModItems.register();
		ModBlockEntities.register();
		ModMenuTypes.register();
		LOGGER.info("Laundry Room Mod initialized!");
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
