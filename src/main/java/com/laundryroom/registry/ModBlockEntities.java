package com.laundryroom.registry;

import com.laundryroom.LaundryRoomMod;
import com.laundryroom.block.entity.LaundryCartBlockEntity;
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

	public static void register() {
	}
}
