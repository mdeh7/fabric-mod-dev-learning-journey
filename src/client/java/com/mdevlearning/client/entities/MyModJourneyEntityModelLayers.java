package com.mdevlearning.client.entities;

import com.mdevlearning.item.MyModJourneyItems;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.model.geom.ModelLayerLocation;

// This class deals with the entity model layers
public class MyModJourneyEntityModelLayers {
    public static final ModelLayerLocation MINI_GOLEM = createMain("mini_golem");

    private static ModelLayerLocation createMain(String name) {
        return new ModelLayerLocation(MyModJourneyItems.id(name), "main");
    }

    public static void registerModelLayers() {
        ModelLayerRegistry.registerModelLayer(MyModJourneyEntityModelLayers.MINI_GOLEM, MiniGolemEntityModel::getTexturedModelData);
    }
}
