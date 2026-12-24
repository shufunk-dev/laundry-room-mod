package com.laundryroom.client.screen;

import com.laundryroom.LaundryRoomMod;
import com.laundryroom.menu.LaundryCartMenu;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

public class LaundryCartScreen extends AbstractContainerScreen<LaundryCartMenu> {
	private static final Identifier TEXTURE = LaundryRoomMod.id("textures/gui/container/laundry_cart.png");

	public LaundryCartScreen(LaundryCartMenu menu, Inventory playerInventory, Component title) {
		super(menu, playerInventory, title);
		this.inventoryLabelY = 91;
	}

	@Override
	protected void init() {
		// 176x184 panel height for 4x4 cart grid + player inventory
		super.init();
		this.topPos = (this.height - 184) / 2;
	}

	@Override
	protected boolean hasClickedOutside(double mouseX, double mouseY, int leftPos, int topPos) {
		return mouseX < leftPos
			|| mouseY < topPos
			|| mouseX >= leftPos + this.imageWidth
			|| mouseY >= topPos + 184;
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
			176,
			184,
			256,
			256
		);
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTick) {
		super.extractRenderState(guiGraphics, mouseX, mouseY, partialTick);
		this.extractTooltip(guiGraphics, mouseX, mouseY);
	}
}
