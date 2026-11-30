package com.speedboat;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BoatItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

public final class ModItems {
	public static final ResourceKey<Item> SPEED_BOAT_KEY =
			ResourceKey.create(Registries.ITEM, SpeedBoatMod.id("speed_boat"));

	public static final Item SPEED_BOAT = Registry.register(
			BuiltInRegistries.ITEM,
			SPEED_BOAT_KEY,
			new BoatItem(ModEntities.SPEED_BOAT, new Item.Properties().setId(SPEED_BOAT_KEY).stacksTo(1)));

	private ModItems() {}

	public static void init() {
		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES)
				.register(entries -> entries.accept(SPEED_BOAT));
	}
}
