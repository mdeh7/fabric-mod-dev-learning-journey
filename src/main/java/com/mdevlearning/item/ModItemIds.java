package com.mdevlearning.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

// This class holds the name of the item, stored as a ResourceKey
// ResourceKey: Holds the name of the mod, the name of the item, and what registry it's for
public class ModItemIds {
    // This is a helper method that creates a ResourceKey, using the items name. The rest of the data is filled with constants
    public static ResourceKey<Item> create(String name) {
        // Creating the item key.
        return ResourceKey.create(Registries.ITEM, MyModJourneyItems.id(name));
    }

    // Creating the item
    public static final ResourceKey<Item> SUSPICIOUS_SUBSTANCE = create("suspicious_substance");
    public static final ResourceKey<Item> POISONOUS_APPLE = create("poisonous_apple");
    public static final ResourceKey<Item> QUARK_MATTER = create("quark_matter");
    public static final ResourceKey<Item> BONE_MARROW = create("bone_marrow");
    public static final ResourceKey<Item> REGULAR_FROG_SPAWN_EGG = create("regular_frog_spawn_egg");
    public static final ResourceKey<Item> MINI_GOLEM_SPAWN_EGG = create("mini_golem_spawn_egg");
    public static final ResourceKey<Item> GUIDITE_SWORD = create("guidite_sword");
    public static final ResourceKey<Item> GUIDITE_PICKAXE = create("guidite_pickaxe");
    public static final ResourceKey<Item> GUIDITE_AXE = create("guidite_axe");
    public static final ResourceKey<Item> GUIDITE_SHOVEL = create("guidite_shovel");
    public static final ResourceKey<Item> GUIDITE_HOE = create("guidite_hoe");
    public static final ResourceKey<Item> GUIDITE_SPEAR = create("guidite_spear");
}
