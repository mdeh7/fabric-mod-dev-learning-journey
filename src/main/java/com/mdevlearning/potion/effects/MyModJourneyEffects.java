package com.mdevlearning.potion.effects;

import com.mdevlearning.item.MyModJourneyItems;
import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;

// Registering the custom effect
public class MyModJourneyEffects implements ModInitializer {
    // registerForHolder() 3 params: Name of Registry, Custom effect id (path), Custom effect instance
    public static final Holder<MobEffect> TATER =
            Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT, MyModJourneyItems.id("tater"), new TaterEffect());

    @Override
    public void onInitialize() {
        // ...
    }
}
