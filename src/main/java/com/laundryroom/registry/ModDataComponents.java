package com.laundryroom.registry;

import com.laundryroom.LaundryRoomMod;
import com.mojang.serialization.Codec;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.codec.ByteBufCodecs;

public class ModDataComponents {
	public static final DataComponentType<Boolean> FOLDING_OPEN = Registry.register(
		BuiltInRegistries.DATA_COMPONENT_TYPE,
		LaundryRoomMod.id("folding_open"),
		DataComponentType.<Boolean>builder()
			.persistent(Codec.BOOL)
			.networkSynchronized(ByteBufCodecs.BOOL)
			.build()
	);

	public static void register() {
	}
}
