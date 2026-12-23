package com.mdevlearning.entities;

import com.mdevlearning.item.MyModJourneyItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;

// This class holds the ID of the potion, stored as a ResourceKey
// ResourceKey: Holds the name of the mod, the name of the potion, and what registry it's for
public class MyModJourneyEntityTypeIds {

    // This is a helper method that creates a ResourceKey, using the entity name. The rest of the data is filled with constants
    private static ResourceKey<EntityType<?>> create(String name) {

        // Creating the entity ID.
        return ResourceKey.create(Registries.ENTITY_TYPE, MyModJourneyItems.id(name));
    }

    // Creating the entity
    public static ResourceKey<EntityType<?>> MINI_GOLEM = create("mini_golem");
}
