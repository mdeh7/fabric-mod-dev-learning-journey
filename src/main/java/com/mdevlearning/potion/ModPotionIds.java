package com.mdevlearning.potion;

import com.mdevlearning.item.MyModJourneyItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.alchemy.Potion;

// This class holds the name of the potion, stored as a ResourceKey
// ResourceKey: Holds the name of the mod, the name of the potion, and what registry it's for
public class ModPotionIds {
    // This is a helper method that creates a ResourceKey, using the potions name. The rest of the data is filled with constants
    private static ResourceKey<Potion> create(String name) {
        Identifier id = MyModJourneyItems.id(name);

        // Creating the potion key.
        return ResourceKey.create(Registries.POTION, id);
    }

    // Creating the potion
    public static final ResourceKey<Potion> TATER_POTION = create("tater");

}
