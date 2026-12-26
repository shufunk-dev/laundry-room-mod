package com.laundryroom.client;

import com.laundryroom.client.render.FoldingTableRenderer;
import com.laundryroom.client.render.LaundryCartRenderer;
import com.laundryroom.client.render.WasherMachineRenderer;
import com.laundryroom.client.screen.FoldingTableScreen;
import com.laundryroom.client.screen.LaundryCartScreen;
import com.laundryroom.client.screen.VendingMachineScreen;
import com.laundryroom.client.screen.WasherMachineScreen;
import com.laundryroom.registry.ModBlockEntities;
import com.laundryroom.registry.ModEntities;
import com.laundryroom.registry.ModMenuTypes;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.NoopRenderer;

public class LaundryRoomModClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		MenuScreens.register(ModMenuTypes.WASHER_MACHINE, WasherMachineScreen::new);
		MenuScreens.register(ModMenuTypes.VENDING_MACHINE, VendingMachineScreen::new);
		MenuScreens.register(ModMenuTypes.LAUNDRY_CART, LaundryCartScreen::new);
		MenuScreens.register(ModMenuTypes.SMALL_FOLDING_TABLE, FoldingTableScreen::new);
		MenuScreens.register(ModMenuTypes.LARGE_FOLDING_TABLE, FoldingTableScreen::new);
		BlockEntityRenderers.register(ModBlockEntities.WASHER_MACHINE, WasherMachineRenderer::new);
		BlockEntityRenderers.register(ModBlockEntities.LAUNDRY_CART, LaundryCartRenderer::new);
		BlockEntityRenderers.register(ModBlockEntities.FOLDING_TABLE, FoldingTableRenderer::new);
		EntityRenderers.register(ModEntities.SEAT, NoopRenderer::new);
	}
}
