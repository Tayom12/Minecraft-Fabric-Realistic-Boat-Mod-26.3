package com.speedboat.client;

import com.speedboat.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

public class SpeedBoatClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		EntityRendererRegistry.register(ModEntities.SPEED_BOAT, SpeedBoatRenderer::new);
	}
}
