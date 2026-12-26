package com.laundryroom.registry;

import com.laundryroom.LaundryRoomMod;
import com.laundryroom.entity.SeatEntity;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class ModEntities {
	public static final ResourceKey<EntityType<?>> SEAT_KEY = ResourceKey.create(
		Registries.ENTITY_TYPE,
		LaundryRoomMod.id("seat")
	);

	public static final EntityType<SeatEntity> SEAT = Registry.register(
		BuiltInRegistries.ENTITY_TYPE,
		SEAT_KEY,
		EntityType.Builder.of(SeatEntity::new, MobCategory.MISC)
			.sized(0.01F, 0.01F)
			.noSummon()
			.build(SEAT_KEY)
	);

	public static void register() {
	}
}
