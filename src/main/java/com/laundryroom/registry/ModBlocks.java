package com.laundryroom.registry;

import com.laundryroom.LaundryRoomMod;
import com.laundryroom.block.LaundryCartBlock;
import com.laundryroom.block.VendingMachineBlock;
import com.laundryroom.block.WasherMachineBlock;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

public class ModBlocks {
	public static final ResourceKey<Block> WASHER_MACHINE_KEY = ResourceKey.create(
		Registries.BLOCK,
		LaundryRoomMod.id("washer_machine")
	);
	public static final ResourceKey<Item> WASHER_MACHINE_ITEM_KEY = ResourceKey.create(
		Registries.ITEM,
		LaundryRoomMod.id("washer_machine")
	);

	public static final ResourceKey<Block> VENDING_MACHINE_KEY = ResourceKey.create(
		Registries.BLOCK,
		LaundryRoomMod.id("vending_machine")
	);
	public static final ResourceKey<Block> LAUNDRY_CART_KEY = ResourceKey.create(
		Registries.BLOCK,
		LaundryRoomMod.id("laundry_cart")
	);
	public static final ResourceKey<Item> LAUNDRY_CART_ITEM_KEY = ResourceKey.create(
		Registries.ITEM,
		LaundryRoomMod.id("laundry_cart")
	);

	public static final Block WASHER_MACHINE = registerBlock(
		WASHER_MACHINE_KEY,
		WASHER_MACHINE_ITEM_KEY,
		new WasherMachineBlock(
			BlockBehaviour.Properties.of()
				.setId(WASHER_MACHINE_KEY)
				.mapColor(MapColor.METAL)
				.requiresCorrectToolForDrops()
				.strength(3.5F, 6.0F)
				.sound(SoundType.METAL)
				.noOcclusion()
		)
	);

	public static final ResourceKey<Item> VENDING_MACHINE_ITEM_KEY = ResourceKey.create(
		Registries.ITEM,
		LaundryRoomMod.id("vending_machine")
	);

	public static final Block LAUNDRY_CART = registerBlock(
		LAUNDRY_CART_KEY,
		LAUNDRY_CART_ITEM_KEY,
		new LaundryCartBlock(
			BlockBehaviour.Properties.of()
				.setId(LAUNDRY_CART_KEY)
				.mapColor(MapColor.METAL)
				.requiresCorrectToolForDrops()
				.strength(2.5F, 4.0F)
				.sound(SoundType.METAL)
				.noOcclusion()
		)
	);
	public static final Block VENDING_MACHINE = registerBlock(
		VENDING_MACHINE_KEY,
		VENDING_MACHINE_ITEM_KEY,
		new VendingMachineBlock(
			BlockBehaviour.Properties.of()
				.setId(VENDING_MACHINE_KEY)
				.mapColor(MapColor.COLOR_BLUE)
				.requiresCorrectToolForDrops()
				.strength(3.5F, 6.0F)
				.sound(SoundType.METAL)
		)
	);

	private static Block registerBlock(ResourceKey<Block> blockKey, ResourceKey<Item> itemKey, Block block) {
		Block registered = Registry.register(BuiltInRegistries.BLOCK, blockKey, block);
		Registry.register(
			BuiltInRegistries.ITEM,
			itemKey,
			new BlockItem(registered, new Item.Properties().setId(itemKey).useBlockDescriptionPrefix())
		);
		return registered;
	}

	public static void register() {
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS)
			.register(output -> {
				output.accept(WASHER_MACHINE);
				output.accept(VENDING_MACHINE);
				output.accept(LAUNDRY_CART);
			});
	}
}
