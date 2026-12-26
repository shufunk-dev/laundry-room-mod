package com.laundryroom.registry;

import com.laundryroom.LaundryRoomMod;
import com.laundryroom.menu.FoldingTableMenu;
import com.laundryroom.menu.LaundryCartMenu;
import com.laundryroom.menu.VendingMachineMenu;
import com.laundryroom.menu.WasherMachineMenu;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;

public class ModMenuTypes {
	public static final MenuType<WasherMachineMenu> WASHER_MACHINE = Registry.register(
		BuiltInRegistries.MENU,
		LaundryRoomMod.id("washer_machine"),
		new MenuType<>(WasherMachineMenu::new, FeatureFlags.VANILLA_SET)
	);

	public static final MenuType<VendingMachineMenu> VENDING_MACHINE = Registry.register(
		BuiltInRegistries.MENU,
		LaundryRoomMod.id("vending_machine"),
		new MenuType<>(VendingMachineMenu::new, FeatureFlags.VANILLA_SET)
	);

	public static final MenuType<LaundryCartMenu> LAUNDRY_CART = Registry.register(
		BuiltInRegistries.MENU,
		LaundryRoomMod.id("laundry_cart"),
		new MenuType<>(LaundryCartMenu::new, FeatureFlags.VANILLA_SET)
	);

	public static final MenuType<FoldingTableMenu> SMALL_FOLDING_TABLE = Registry.register(
		BuiltInRegistries.MENU,
		LaundryRoomMod.id("small_folding_table"),
		new MenuType<>(FoldingTableMenu::createSmall, FeatureFlags.VANILLA_SET)
	);

	public static final MenuType<FoldingTableMenu> LARGE_FOLDING_TABLE = Registry.register(
		BuiltInRegistries.MENU,
		LaundryRoomMod.id("large_folding_table"),
		new MenuType<>(FoldingTableMenu::createLarge, FeatureFlags.VANILLA_SET)
	);

	public static void register() {
	}
}
