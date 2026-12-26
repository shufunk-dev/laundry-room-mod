package com.laundryroom.registry;

import com.laundryroom.LaundryRoomMod;
import com.laundryroom.block.entity.FoldingTableBlockEntity;
import com.laundryroom.block.entity.LaundryCartBlockEntity;
import com.laundryroom.block.entity.RadioBlockEntity;
import com.laundryroom.block.entity.WasherMachineBlockEntity;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class ModBlockEntities {
	public static final BlockEntityType<WasherMachineBlockEntity> WASHER_MACHINE = Registry.register(
		BuiltInRegistries.BLOCK_ENTITY_TYPE,
		LaundryRoomMod.id("washer_machine"),
		FabricBlockEntityTypeBuilder.create(WasherMachineBlockEntity::new, ModBlocks.WASHER_MACHINE).build()
	);

	public static final BlockEntityType<LaundryCartBlockEntity> LAUNDRY_CART = Registry.register(
		BuiltInRegistries.BLOCK_ENTITY_TYPE,
		LaundryRoomMod.id("laundry_cart"),
		FabricBlockEntityTypeBuilder.create(LaundryCartBlockEntity::new, ModBlocks.LAUNDRY_CART).build()
	);

	public static final BlockEntityType<FoldingTableBlockEntity> FOLDING_TABLE = Registry.register(
		BuiltInRegistries.BLOCK_ENTITY_TYPE,
		LaundryRoomMod.id("folding_table"),
		FabricBlockEntityTypeBuilder.create(
			FoldingTableBlockEntity::new,
			ModBlocks.SMALL_FOLDING_TABLE,
			ModBlocks.LARGE_FOLDING_TABLE
		).build()
	);

	public static final BlockEntityType<RadioBlockEntity> RADIO = Registry.register(
		BuiltInRegistries.BLOCK_ENTITY_TYPE,
		LaundryRoomMod.id("radio"),
		FabricBlockEntityTypeBuilder.create(RadioBlockEntity::new, ModBlocks.RADIO, ModBlocks.SMART_SPEAKER).build()
	);

	public static void register() {
	}
}
