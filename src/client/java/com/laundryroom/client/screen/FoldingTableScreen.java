package com.laundryroom.client.screen;

import com.laundryroom.LaundryRoomMod;
import com.laundryroom.menu.FoldingTableMenu;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

public class FoldingTableScreen extends AbstractContainerScreen<FoldingTableMenu> {
	private static final Identifier TEXTURE = LaundryRoomMod.id("textures/gui/container/folding_table.png");

	public FoldingTableScreen(FoldingTableMenu menu, Inventory playerInventory, Component title) {
		super(menu, playerInventory, title);
		this.inventoryLabelY = 72;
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

		int slotCount = this.menu.getSlotCount();
		int startX = this.leftPos + (slotCount == 2 ? 70 : 52);
		int y = this.topPos + 34;

		for (int i = 0; i < slotCount; i++) {
			int sx = startX + i * 18;
			guiGraphics.fill(sx, y, sx + 17, y + 1, 0xFF555555);
			guiGraphics.fill(sx, y, sx + 1, y + 17, 0xFF555555);
			guiGraphics.fill(sx + 1, y + 17, sx + 18, y + 18, 0xFFFFFFFF);
			guiGraphics.fill(sx + 17, y + 1, sx + 18, y + 18, 0xFFFFFFFF);
			guiGraphics.fill(sx + 1, y + 1, sx + 17, y + 17, 0xFF8B8B8B);
		}
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTick) {
		super.extractRenderState(guiGraphics, mouseX, mouseY, partialTick);
		this.extractTooltip(guiGraphics, mouseX, mouseY);
	}
}
