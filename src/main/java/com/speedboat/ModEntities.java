package com.speedboat;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public final class ModEntities {
	public static final ResourceKey<EntityType<?>> SPEED_BOAT_KEY =
			ResourceKey.create(Registries.ENTITY_TYPE, SpeedBoatMod.id("speed_boat"));

	public static final EntityType<SpeedBoatEntity> SPEED_BOAT = Registry.register(
			BuiltInRegistries.ENTITY_TYPE,
			SPEED_BOAT_KEY,
			EntityType.Builder.<SpeedBoatEntity>of(SpeedBoatEntity::new, MobCategory.MISC)
					.noLootTable()
					.sized(1.8F, 0.6F)
					.eyeHeight(0.5F)
					.clientTrackingRange(10)
					.build(SPEED_BOAT_KEY));

	private ModEntities() {}

	public static void init() {}
}
