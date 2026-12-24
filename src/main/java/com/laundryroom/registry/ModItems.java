package com.laundryroom.registry;

import com.laundryroom.LaundryRoomMod;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

public class ModItems {
	public static final ResourceKey<Item> DETERGENT_KEY = ResourceKey.create(
		Registries.ITEM,
		LaundryRoomMod.id("detergent")
	);

	public static final Item DETERGENT = Registry.register(
		BuiltInRegistries.ITEM,
		DETERGENT_KEY,
		new Item(new Item.Properties().setId(DETERGENT_KEY).stacksTo(64))
	);

	public static void register() {
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS)
			.register(output -> output.accept(DETERGENT));
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS)
			.register(output -> output.accept(DETERGENT));
	}
}
