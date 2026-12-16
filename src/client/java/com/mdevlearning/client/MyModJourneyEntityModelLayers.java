package com.mdevlearning.client;

import com.mdevlearning.MyModJourney;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.model.geom.ModelLayerLocation;

// This class deals with the entity model layers
public class MyModJourneyEntityModelLayers {
    public static final ModelLayerLocation MINI_GOLEM = createMain("mini_golem");

    private static ModelLayerLocation createMain(String name) {
        return new ModelLayerLocation(MyModJourney.id(name), "main");
    }

    public static void registerModelLayers() {
        ModelLayerRegistry.registerModelLayer(MyModJourneyEntityModelLayers.MINI_GOLEM, MiniGolemEntityModel::getTexturedModelData);
    }
}
