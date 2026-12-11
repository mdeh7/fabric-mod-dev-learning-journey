package com.mdevlearning;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.function.Function;

public class MyModJourney implements ModInitializer {
	public static final String MOD_ID = "modjourney";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		LOGGER.info("Hello Fabric world!");
		MyModJourney.initialize(); // Statically initialising the class so the item is in the game
	}

	// Note: Calling a method on a class statically initialises it, if it hasn't been previously loaded.
	// This means all static fields are evaluated. This is what the dummy (or empty) initalise method is for
    private static void initialize() {
		// Getting the even for modifying entries
		// Then registering an event handler that adds the item to the ingredients group in the game
		/*CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS)
				.register((creativeTab) -> creativeTab.accept(MyModJourney.SUSPICIOUS_SUBSTANCE));*/

		Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, CUSTOM_CREATIVE_TAB_KEY, CUSTOM_CREATIVE_TAB);

    }

	public static final ResourceKey<CreativeModeTab> CUSTOM_CREATIVE_TAB_KEY = ResourceKey.create(
			BuiltInRegistries.CREATIVE_MODE_TAB.key(), MyModJourney.id("creative_tab")
	);

	public static final CreativeModeTab CUSTOM_CREATIVE_TAB = FabricCreativeModeTab.builder()
			.icon(() -> new ItemStack(MyModJourney.SUSPICIOUS_SUBSTANCE))
			.title(Component.translatable("creativeTab.modjourney"))
			.displayItems((params, output) -> {
				output.accept(MyModJourney.SUSPICIOUS_SUBSTANCE);

			})
			.build();

    // This method is for registering items in the game
	public static Item register(ResourceKey<Item> itemKey, Function<Item.Properties, Item> itemFactory, Item.Properties settings) {
		// ResourceKey: Holds the name of the mod, the name of the item, and what registry it's for
		// Function<Item.Properties, Item>: e.g. Function<T, R>. Accepts one argument and produces an output. <T> is the type of input. <R> is the type of result
		// Item.Properties: Properties of the item


		// Create the item instance
		Item item = itemFactory.apply(settings.setId(itemKey));

		// Register the item
		Registry.register(BuiltInRegistries.ITEM, itemKey, item); // Params: Name of Registry, ResourceKey, Item instance

		return item;
	}

	// Registering the item in the game
	public static final Item SUSPICIOUS_SUBSTANCE = register(
			ModItemIds.SUSPICIOUS_SUBSTANCE,
			Item::new, // Item::new creates an instance of Item from Item.Properties, calling the constructor and taking Item.Properties as the parameter
			new Item.Properties()
	);

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
