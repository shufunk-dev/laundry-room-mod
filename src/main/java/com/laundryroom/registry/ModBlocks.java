package com.laundryroom.registry;

import com.laundryroom.LaundryRoomMod;
import com.laundryroom.block.FoldingChairBlock;
import com.laundryroom.block.LargeFoldingTableBlock;
import com.laundryroom.block.LaundryCartBlock;
import com.laundryroom.block.RadioBlock;
import com.laundryroom.block.RetroTvBlock;
import com.laundryroom.block.SmallFoldingTableBlock;
import com.laundryroom.block.VendingMachineBlock;
import com.laundryroom.block.WasherMachineBlock;
import com.laundryroom.item.FoldingChairItem;
import com.laundryroom.item.FoldingTableItem;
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
	public static final ResourceKey<Block> FOLDING_CHAIR_KEY = ResourceKey.create(
		Registries.BLOCK,
		LaundryRoomMod.id("folding_chair")
	);
	public static final ResourceKey<Item> FOLDING_CHAIR_ITEM_KEY = ResourceKey.create(
		Registries.ITEM,
		LaundryRoomMod.id("folding_chair")
	);
	public static final ResourceKey<Block> SMALL_FOLDING_TABLE_KEY = ResourceKey.create(
		Registries.BLOCK,
		LaundryRoomMod.id("small_folding_table")
	);
	public static final ResourceKey<Item> SMALL_FOLDING_TABLE_ITEM_KEY = ResourceKey.create(
		Registries.ITEM,
		LaundryRoomMod.id("small_folding_table")
	);
	public static final ResourceKey<Block> LARGE_FOLDING_TABLE_KEY = ResourceKey.create(
		Registries.BLOCK,
		LaundryRoomMod.id("large_folding_table")
	);
	public static final ResourceKey<Item> LARGE_FOLDING_TABLE_ITEM_KEY = ResourceKey.create(
		Registries.ITEM,
		LaundryRoomMod.id("large_folding_table")
	);
	public static final ResourceKey<Block> RADIO_KEY = ResourceKey.create(
		Registries.BLOCK,
		LaundryRoomMod.id("radio")
	);
	public static final ResourceKey<Item> RADIO_ITEM_KEY = ResourceKey.create(
		Registries.ITEM,
		LaundryRoomMod.id("radio")
	);
	public static final ResourceKey<Block> SMART_SPEAKER_KEY = ResourceKey.create(
		Registries.BLOCK,
		LaundryRoomMod.id("smart_speaker")
	);
	public static final ResourceKey<Item> SMART_SPEAKER_ITEM_KEY = ResourceKey.create(
		Registries.ITEM,
		LaundryRoomMod.id("smart_speaker")
	);
	public static final ResourceKey<Block> RETRO_TV_KEY = ResourceKey.create(
		Registries.BLOCK,
		LaundryRoomMod.id("retro_tv")
	);
	public static final ResourceKey<Item> RETRO_TV_ITEM_KEY = ResourceKey.create(
		Registries.ITEM,
		LaundryRoomMod.id("retro_tv")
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

	public static final Block FOLDING_CHAIR = registerBlockWithCustomItem(
		FOLDING_CHAIR_KEY,
		new FoldingChairBlock(
			BlockBehaviour.Properties.of()
				.setId(FOLDING_CHAIR_KEY)
				.mapColor(MapColor.METAL)
				.strength(1.5F, 3.0F)
				.sound(SoundType.METAL)
				.noOcclusion()
		),
		block -> new FoldingChairItem(
			block,
			new Item.Properties().setId(FOLDING_CHAIR_ITEM_KEY).useBlockDescriptionPrefix().stacksTo(16)
		),
		FOLDING_CHAIR_ITEM_KEY
	);

	public static final Block SMALL_FOLDING_TABLE = registerBlockWithCustomItem(
		SMALL_FOLDING_TABLE_KEY,
		new SmallFoldingTableBlock(
			BlockBehaviour.Properties.of()
				.setId(SMALL_FOLDING_TABLE_KEY)
				.mapColor(MapColor.METAL)
				.strength(1.5F, 3.0F)
				.sound(SoundType.METAL)
				.noOcclusion()
		),
		block -> new FoldingTableItem(
			block,
			new Item.Properties().setId(SMALL_FOLDING_TABLE_ITEM_KEY).useBlockDescriptionPrefix().stacksTo(16),
			false
		),
		SMALL_FOLDING_TABLE_ITEM_KEY
	);

	public static final Block LARGE_FOLDING_TABLE = registerBlockWithCustomItem(
		LARGE_FOLDING_TABLE_KEY,
		new LargeFoldingTableBlock(
			BlockBehaviour.Properties.of()
				.setId(LARGE_FOLDING_TABLE_KEY)
				.mapColor(MapColor.METAL)
				.strength(1.5F, 3.0F)
				.sound(SoundType.METAL)
				.noOcclusion()
		),
		block -> new FoldingTableItem(
			block,
			new Item.Properties().setId(LARGE_FOLDING_TABLE_ITEM_KEY).useBlockDescriptionPrefix().stacksTo(16),
			true
		),
		LARGE_FOLDING_TABLE_ITEM_KEY
	);

	public static final Block RADIO = registerBlock(
		RADIO_KEY,
		RADIO_ITEM_KEY,
		new RadioBlock(
			BlockBehaviour.Properties.of()
				.setId(RADIO_KEY)
				.mapColor(MapColor.METAL)
				.strength(1.5F, 3.0F)
				.sound(SoundType.METAL)
				.noOcclusion(),
			false
		)
	);

	public static final Block SMART_SPEAKER = registerBlock(
		SMART_SPEAKER_KEY,
		SMART_SPEAKER_ITEM_KEY,
		new RadioBlock(
			BlockBehaviour.Properties.of()
				.setId(SMART_SPEAKER_KEY)
				.mapColor(MapColor.COLOR_BLACK)
				.strength(1.5F, 3.0F)
				.sound(SoundType.METAL)
				.noOcclusion(),
			true
		)
	);

	public static final Block RETRO_TV = registerBlock(
		RETRO_TV_KEY,
		RETRO_TV_ITEM_KEY,
		new RetroTvBlock(
			BlockBehaviour.Properties.of()
				.setId(RETRO_TV_KEY)
				.mapColor(MapColor.WOOD)
				.strength(1.8F, 3.0F)
				.sound(SoundType.WOOD)
				.lightLevel(state -> state.getValue(RetroTvBlock.POWERED) ? 5 : 0)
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

	private static Block registerBlockWithCustomItem(
		ResourceKey<Block> blockKey,
		Block block,
		java.util.function.Function<Block, Item> itemFactory,
		ResourceKey<Item> itemKey
	) {
		Block registered = Registry.register(BuiltInRegistries.BLOCK, blockKey, block);
		Registry.register(BuiltInRegistries.ITEM, itemKey, itemFactory.apply(registered));
		return registered;
	}

	public static void register() {
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS)
			.register(output -> {
				output.accept(WASHER_MACHINE);
				output.accept(VENDING_MACHINE);
				output.accept(LAUNDRY_CART);
				output.accept(FOLDING_CHAIR);
				output.accept(SMALL_FOLDING_TABLE);
				output.accept(LARGE_FOLDING_TABLE);
			});
	}
}
