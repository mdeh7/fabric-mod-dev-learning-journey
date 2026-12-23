package com.mdevlearning.client;

import com.mdevlearning.client.entities.MiniGolemEntityRenderer;
import com.mdevlearning.client.entities.MyModJourneyEntityModelLayers;
import com.mdevlearning.entities.MyModJourneyEntityTypes;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class MyModJourneyClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.
		EntityRenderers.register(MyModJourneyEntityTypes.MINI_GOLEM, MiniGolemEntityRenderer::new); // Registering the entity
		MyModJourneyEntityModelLayers.registerModelLayers(); // Initialising the entity model layer class
	}
}