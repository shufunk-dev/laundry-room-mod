package com.laundryroom.registry;

import com.laundryroom.LaundryRoomMod;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ModCreativeTabs {
	public static final CreativeModeTab LAUNDRY_ROOM = Registry.register(
		BuiltInRegistries.CREATIVE_MODE_TAB,
		LaundryRoomMod.id("laundry_room"),
		FabricCreativeModeTab.builder()
			.icon(() -> new ItemStack(ModBlocks.WASHER_MACHINE))
			.title(Component.translatable("itemGroup.laundryroom.laundry_room"))
			.displayItems((params, output) -> {
				output.accept(ModBlocks.WASHER_MACHINE);
				output.accept(ModBlocks.VENDING_MACHINE);
				output.accept(ModItems.DETERGENT);
				output.accept(ModBlocks.LAUNDRY_CART);
				output.accept(ModBlocks.FOLDING_CHAIR);
				output.accept(ModBlocks.SMALL_FOLDING_TABLE);
				output.accept(ModBlocks.LARGE_FOLDING_TABLE);
				output.accept(ModBlocks.RADIO);
				output.accept(ModBlocks.SMART_SPEAKER);
				output.accept(ModBlocks.RETRO_TV);
			})
			.build()
	);

	public static void register() {
	}
}
