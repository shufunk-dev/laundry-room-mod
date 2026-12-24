package com.laundryroom.client.screen;

import com.laundryroom.LaundryRoomMod;
import com.laundryroom.block.entity.WasherMachineBlockEntity;
import com.laundryroom.menu.WasherMachineMenu;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

import java.util.List;
import java.util.Optional;

public class WasherMachineScreen extends AbstractContainerScreen<WasherMachineMenu> {
	private static final Identifier TEXTURE = LaundryRoomMod.id("textures/gui/container/washer_machine.png");

	public WasherMachineScreen(WasherMachineMenu menu, Inventory playerInventory, Component title) {
		super(menu, playerInventory, title);
		this.inventoryLabelY = 73;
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

		// Water gauge (left bar: x+10, y+20, w=10, h=44)
		int waterHeight = Math.round(44.0F * this.menu.getWater() / WasherMachineBlockEntity.MAX_WATER);
		if (waterHeight > 0) {
			guiGraphics.fill(
				this.leftPos + 10,
				this.topPos + 20 + (44 - waterHeight),
				this.leftPos + 20,
				this.topPos + 64,
				0xFF2E86DE
			);
		}

		// Detergent gauge (right bar: x+158, y+20, w=10, h=44)
		int detergentHeight = Math.round(44.0F * this.menu.getDetergent() / WasherMachineBlockEntity.MAX_DETERGENT);
		if (detergentHeight > 0) {
			guiGraphics.fill(
				this.leftPos + 158,
				this.topPos + 20 + (44 - detergentHeight),
				this.leftPos + 168,
				this.topPos + 64,
				0xFF48DBFB
			);
		}

		// Cycle progress bar over arrow (x+100..115, y+52..56)
		int progress = this.menu.getWashProgress();
		int total = this.menu.getCycleTicks();
		if (progress > 0) {
			int fillWidth = Math.max(1, Math.round(15.0F * progress / total));
			guiGraphics.fill(
				this.leftPos + 100,
				this.topPos + 52,
				this.leftPos + 100 + fillWidth,
				this.topPos + 56,
				0xFF48DBFB
			);
		}
	}

	private boolean hasAnyInput() {
		for (int i = 0; i < WasherMachineBlockEntity.INPUT_SLOT_COUNT; i++) {
			if (!this.menu.getSlot(WasherMachineBlockEntity.INPUT_SLOT_START + i).getItem().isEmpty()) {
				return true;
			}
		}
		return false;
	}

	private boolean hasAnyOutput() {
		for (int i = 0; i < WasherMachineBlockEntity.OUTPUT_SLOT_COUNT; i++) {
			if (!this.menu.getSlot(WasherMachineBlockEntity.OUTPUT_SLOT_START + i).getItem().isEmpty()) {
				return true;
			}
		}
		return false;
	}

	@Override
	protected void extractLabels(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY) {
		super.extractLabels(guiGraphics, mouseX, mouseY);

		Component statusText = null;
		int color = 0xFFFFFFFF;

		if (hasAnyInput()) {
			if (this.menu.getWater() < WasherMachineBlockEntity.WATER_PER_WASH) {
				statusText = Component.translatable("gui.laundryroom.need_water");
				color = 0xFFFF5555;
			} else if (this.menu.getDetergent() <= 0) {
				statusText = Component.translatable("gui.laundryroom.need_detergent");
				color = 0xFFFFAA00;
			} else if (this.menu.getWashProgress() > 0) {
				int pct = Math.round(100.0F * this.menu.getWashProgress() / this.menu.getCycleTicks());
				statusText = Component.translatable("gui.laundryroom.washing", pct);
				color = 0xFF48DBFB;
			}
		} else if (hasAnyOutput()) {
			statusText = Component.translatable("gui.laundryroom.done_collect");
			color = 0xFF55FF55;
		}

		if (statusText != null) {
			int textWidth = this.font.width(statusText);
			guiGraphics.text(this.font, statusText, (this.imageWidth - textWidth) / 2, 65, color, true);
		}
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTick) {
		super.extractRenderState(guiGraphics, mouseX, mouseY, partialTick);
		this.extractTooltip(guiGraphics, mouseX, mouseY);

		if (isHovering(10, 20, 10, 44, mouseX, mouseY)) {
			guiGraphics.setTooltipForNextFrame(
				this.font,
				List.of(
					Component.translatable(
						"gui.laundryroom.water_tooltip",
						this.menu.getWater(),
						WasherMachineBlockEntity.MAX_WATER
					),
					Component.translatable("gui.laundryroom.water_hint")
				),
				Optional.empty(),
				mouseX,
				mouseY
			);
		} else if (isHovering(158, 20, 10, 44, mouseX, mouseY)) {
			guiGraphics.setTooltipForNextFrame(
				this.font,
				List.of(
					Component.translatable(
						"gui.laundryroom.detergent_tooltip",
						this.menu.getDetergent(),
						WasherMachineBlockEntity.MAX_DETERGENT
					),
					Component.translatable("gui.laundryroom.detergent_hint")
				),
				Optional.empty(),
				mouseX,
				mouseY
			);
		}
	}
}
