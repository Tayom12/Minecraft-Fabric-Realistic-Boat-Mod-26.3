package com.speedboat;

import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;

public class SpeedBoatMod implements ModInitializer {
	public static final String MOD_ID = "speedboat";

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}

	@Override
	public void onInitialize() {
		ModEntities.init();
		ModItems.init();
	}
}
