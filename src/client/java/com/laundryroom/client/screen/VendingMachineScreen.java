package com.laundryroom.client.screen;

import com.laundryroom.LaundryRoomMod;
import com.laundryroom.menu.VendingMachineMenu;
import com.laundryroom.registry.ModItems;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;

public class VendingMachineScreen extends AbstractContainerScreen<VendingMachineMenu> {
	private static final Identifier TEXTURE = LaundryRoomMod.id("textures/gui/container/vending_machine.png");
	private static final ItemStack DETERGENT_PREVIEW = new ItemStack(ModItems.DETERGENT);

	private Button buyOneButton;
	private Button buyFiveButton;

	public VendingMachineScreen(VendingMachineMenu menu, Inventory playerInventory, Component title) {
		super(menu, playerInventory, title);
		this.inventoryLabelY = 72;
	}

	@Override
	protected void init() {
		super.init();
		this.buyOneButton = this.addRenderableWidget(
			Button.builder(
				Component.translatable("gui.laundryroom.buy_1"),
				button -> clickButton(VendingMachineMenu.BUY_ONE_BUTTON_ID)
			)
			.bounds(this.leftPos + 46, this.topPos + 22, 74, 18)
			.build()
		);

		this.buyFiveButton = this.addRenderableWidget(
			Button.builder(
				Component.translatable("gui.laundryroom.buy_5"),
				button -> clickButton(VendingMachineMenu.BUY_FIVE_BUTTON_ID)
			)
			.bounds(this.leftPos + 46, this.topPos + 44, 74, 18)
			.build()
		);
	}

	private void clickButton(int buttonId) {
		if (this.minecraft != null && this.minecraft.gameMode != null) {
			this.minecraft.gameMode.handleInventoryButtonClick(this.menu.containerId, buttonId);
		}
	}

	@Override
	protected void containerTick() {
		super.containerTick();
		if (this.minecraft == null || this.minecraft.player == null) {
			return;
		}
		boolean creative = this.minecraft.player.getAbilities().instabuild;
		int levels = this.minecraft.player.experienceLevel;
		ItemStack tray = this.menu.getSlot(0).getItem();

		if (this.buyOneButton != null) {
			boolean trayHasRoom = tray.isEmpty() || (tray.is(ModItems.DETERGENT) && tray.getCount() + 1 <= tray.getMaxStackSize());
			this.buyOneButton.active = trayHasRoom && (creative || levels >= 1);
		}
		if (this.buyFiveButton != null) {
			boolean trayHasRoom = tray.isEmpty() || (tray.is(ModItems.DETERGENT) && tray.getCount() + 5 <= tray.getMaxStackSize());
			this.buyFiveButton.active = trayHasRoom && (creative || levels >= 5);
		}
	}

	@Override
	public void extractBackground(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTick) {
		guiGraphics.blit(
			RenderPipelines.GUI_TEXTURED,
			TEXTURE,
			this.leftPos,
			this.topPos,
			0.0F,
			0.0F,
			this.imageWidth,
			this.imageHeight,
			256,
			256
		);

		// Render Detergent icon inside the display window on the left
		guiGraphics.item(DETERGENT_PREVIEW, this.leftPos + 18, this.topPos + 35);
	}

	@Override
	protected void extractLabels(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY) {
		super.extractLabels(guiGraphics, mouseX, mouseY);
		Component label = Component.translatable("gui.laundryroom.tray");
		guiGraphics.text(this.font, label, 128, 22, 0xFF404040, false);
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTick) {
		super.extractRenderState(guiGraphics, mouseX, mouseY, partialTick);
		this.extractTooltip(guiGraphics, mouseX, mouseY);
	}
}
