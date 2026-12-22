package com.mdevlearning;

import com.mdevlearning.item.armour.GuiditeArmourMaterial;
import net.fabricmc.api.ModInitializer;
// import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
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
		MyModJourneyEntityTypes.initialize(); // Registering the custom mini golem entity
	}

	// Note: Calling a method on a class statically initialises it, if it hasn't been previously loaded.
	// This means all static fields are evaluated. This is what the dummy (or empty) initalise method is for
    private static void initialize() {
		// Getting the even for modifying entries
		// Then registering an event handler that adds the item to the ingredients group in the game
		/*CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS)
				.register((creativeTab) -> creativeTab.accept(MyModJourney.SUSPICIOUS_SUBSTANCE));*/

		Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, CUSTOM_CREATIVE_TAB_KEY, CUSTOM_CREATIVE_TAB);

		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.SPAWN_EGGS).register(creativeTab -> {
			creativeTab.accept(MyModJourney.REGULAR_FROG_SPAWN_EGG);
			creativeTab.accept(MyModJourney.MINI_GOLEM_SPAWN_EGG);
		});

		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES)
				.register((creativeTab) -> {
					creativeTab.accept(MyModJourney.GUIDITE_SWORD);
					creativeTab.accept(MyModJourney.GUIDITE_PICKAXE);
					creativeTab.accept(MyModJourney.GUIDITE_AXE);
					creativeTab.accept(MyModJourney.GUIDITE_SPEAR);
					creativeTab.accept(MyModJourney.GUIDITE_HOE);
					creativeTab.accept(MyModJourney.GUIDITE_SHOVEL);
				});

		// Modifying the cooking time for the custom fuel
		/*DefaultItemComponentEvents.MODIFY.register(modifyContext -> {
			modifyContext.modify(MyModJourney.QUARK_MATTER, (builder, provider, item) -> builder.set(DataComponents.COOKING_FUEL,
					new CookingFuel(ContextIntProviders.COOKING_TIME_COAL, ContextFloatProviders.COOKING_FAST_SPEED_MULTIPLIER)));
		});*/

    }

	// ToolMaterial tag
	// Blocks with this tag will not drop anything, if mined with this ToolMaterial
	public static final TagKey<Block> INCORRECT_FOR_GUIDITE_TOOL = TagKey.create(Registries.BLOCK, MyModJourney.id("incorrect_for_guidite_tool"));

	public static final ToolMaterial GUIDITE_TOOL_MATERIAL = new ToolMaterial(
			INCORRECT_FOR_GUIDITE_TOOL, // Blocks with this tag will not drop anything if this ToolMaterial is used on them
			455, // Durability of tools
			5.0F, // Mining speed
			1.5F, // Additional attack damage this ToolMaterial will have
			22, // Enchantability of tools of this Tool Material
			GuiditeArmourMaterial.REPAIRS_GUIDITE_ARMOUR // Items with this tag can be used to repair tools of this ToolMaterial
	);

	public static final ResourceKey<CreativeModeTab> CUSTOM_CREATIVE_TAB_KEY = ResourceKey.create(
			BuiltInRegistries.CREATIVE_MODE_TAB.key(), MyModJourney.id("creative_tab")
	);

	public static final CreativeModeTab CUSTOM_CREATIVE_TAB = FabricCreativeModeTab.builder()
			.icon(() -> new ItemStack(MyModJourney.SUSPICIOUS_SUBSTANCE))
			.title(Component.translatable("creativeTab.modjourney"))
			.displayItems((params, output) -> {
				output.accept(MyModJourney.SUSPICIOUS_SUBSTANCE);
				output.accept(MyModJourney.POISONOUS_APPLE);
				output.accept(MyModJourney.QUARK_MATTER);
				output.accept(MyModJourney.BONE_MARROW);

				// Custom ItemStacks
				// This creates a copy of an existing item, changes the item name and adds lore
				// It also makes it part of the mod
				ItemStack stack = new ItemStack(Items.SEA_PICKLE);
				stack.set(DataComponents.ITEM_NAME, Component.literal("Pickle Rick"));
				stack.set(DataComponents.LORE, new ItemLore(List.of(Component.literal("I'm pickle riiiick!"))));
				output.accept(stack);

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

	// Potion instance -> Creating the potion in the game
	// Note: Potion instance code must be in a class that implements ModInitializer
	// registerForHolder() 3 params: Name of registry, Potion ResourceKey, Potion object (with name and MobEffect, including the effect, duration and amplifier)
	public static final Holder<Potion> TATER_POTION =
			Registry.registerForHolder(
					BuiltInRegistries.POTION,
					ModPotionIds.TATER_POTION,
					new Potion("tater",
							new MobEffectInstance(
									MyModJourneyEffects.TATER,
									3600,
									0
							)
					)
			);

	// This adds effects to the player when eating the food
	public static final Consumable POISON_FOOD_CONSUMABLE_COMPONENT = Consumables.defaultFood()
			.onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.POISON, 10 * 20, 1), 1.0f))
			.onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.NAUSEA, 10 * 20, 1), 1.0f))
			.build();

	// This always make the food always edible
	public static final FoodProperties POISON_FOOD_COMPONENT = new FoodProperties.Builder()
			.alwaysEdible()
			.build();

	// Registering the item in the game
	public static final Item SUSPICIOUS_SUBSTANCE = register(
			ModItemIds.SUSPICIOUS_SUBSTANCE,
			Item::new, // Item::new creates an instance of Item from Item.Properties, calling the constructor and taking Item.Properties as the parameter
			new Item.Properties()
	);

	public static final Item QUARK_MATTER = register(
			ModItemIds.QUARK_MATTER,
			Item::new, // Item::new creates an instance of Item from Item.Properties, calling the constructor and taking Item.Properties as the parameter
			new Item.Properties().cookingFuel(ContextIntProviders.COOKING_TIME_COAL)

	);

	public static final Item POISONOUS_APPLE = register(
			ModItemIds.POISONOUS_APPLE,
			Item::new, // Item::new creates an instance of Item from Item.Properties, calling the constructor and taking Item.Properties as the parameter
			new Item.Properties().food(POISON_FOOD_COMPONENT, POISON_FOOD_CONSUMABLE_COMPONENT) // Adding the food Component to the item
	);

	public static final Item BONE_MARROW = register(
			ModItemIds.BONE_MARROW,
			Item::new, // Item::new creates an instance of Item from Item.Properties, calling the constructor and taking Item.Properties as the parameter
			new Item.Properties().compostable(ContextIntProviders.COMPOSTABLE_ALWAYS_ADD_ONE)
	);

	public static final Item REGULAR_FROG_SPAWN_EGG = register(
			ModItemIds.REGULAR_FROG_SPAWN_EGG,
			SpawnEggItem::new, // SpawnEggItem::new creates an instance of SpawnEggItem from Item.Properties, calling the constructor and taking Item.Properties as the parameter
			new Item.Properties().spawnEgg(EntityTypes.FROG)
	);

	public static final Item MINI_GOLEM_SPAWN_EGG = register(
			ModItemIds.MINI_GOLEM_SPAWN_EGG,
			SpawnEggItem::new, // SpawnEggItem::new creates an instance of SpawnEggItem from Item.Properties, calling the constructor and taking Item.Properties as the parameter
			new Item.Properties().spawnEgg(MyModJourneyEntityTypes.MINI_GOLEM)
	);

	public static final Item GUIDITE_SWORD = register(
			ModItemIds.GUIDITE_SWORD,
			Item::new, // Item::new creates an instance of Item from Item.Properties, calling the constructor and taking Item.Properties as the parameter
			new Item.Properties().sword(GUIDITE_TOOL_MATERIAL, 1f, 1f) // Params: ToolMaterial, attackDamage, attackSpeed
	);

	public static final Item GUIDITE_PICKAXE = register(
			ModItemIds.GUIDITE_PICKAXE,
			Item::new, // Item::new creates an instance of Item from Item.Properties, calling the constructor and taking Item.Properties as the parameter
			new Item.Properties().pickaxe(GUIDITE_TOOL_MATERIAL, 2.0F, -1.0F) // Params: ToolMaterial, attackDamage, attackSpeed
	);

	public static final Item GUIDITE_AXE = register(
			ModItemIds.GUIDITE_AXE,
			Item::new, // Item::new creates an instance of Item from Item.Properties, calling the constructor and taking Item.Properties as the parameter
			new Item.Properties().axe(GUIDITE_TOOL_MATERIAL, 5.0F, -3.0F) // Params: ToolMaterial, attackDamage, attackSpeed
	);

	public static final Item GUIDITE_SHOVEL = register(
			ModItemIds.GUIDITE_SHOVEL,
			Item::new, // Item::new creates an instance of Item from Item.Properties, calling the constructor and taking Item.Properties as the parameter
			new Item.Properties().shovel(GUIDITE_TOOL_MATERIAL, 1.0F, -1.0F) // Params: ToolMaterial, attackDamage, attackSpeed
	);

	public static final Item GUIDITE_HOE = register(
			ModItemIds.GUIDITE_HOE,
			Item::new, // Item::new creates an instance of Item from Item.Properties, calling the constructor and taking Item.Properties as the parameter
			new Item.Properties().hoe(GUIDITE_TOOL_MATERIAL, 2.0F, -1.0F) // Params: ToolMaterial, attackDamage, attackSpeed
	);

	public static final Item GUIDITE_SPEAR = register(
			ModItemIds.GUIDITE_SPEAR,
			Item::new, // Item::new creates an instance of Item from Item.Properties, calling the constructor and taking Item.Properties as the parameter
			// Params: ToolMaterial, attackDuration, damageMultiplier, delay, dismountTime, dismountThreshold, knockbackTime, knockbackThreshold, damageTime, damageThreshold
			new Item.Properties().spear(GUIDITE_TOOL_MATERIAL, 2.8f, 0.3f, 1.4f, 1.1f, 2.0f, 1.1f, 0.15f, 0.25f, 0.45f)
	);


	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
