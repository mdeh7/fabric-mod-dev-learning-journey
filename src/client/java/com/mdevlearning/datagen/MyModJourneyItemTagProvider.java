package com.mdevlearning.datagen;

import com.mdevlearning.item.ModItemIds;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.ItemTags;

import java.util.concurrent.CompletableFuture;

public class MyModJourneyItemTagProvider extends FabricTagsProvider.ItemTagsProvider {
    public MyModJourneyItemTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider wrapperLookup) {
        builder(ItemTags.SWORDS)
                .add(ModItemIds.GUIDITE_SWORD);
        builder(ItemTags.PICKAXES)
                .add(ModItemIds.GUIDITE_PICKAXE);
        builder(ItemTags.AXES)
                .add(ModItemIds.GUIDITE_AXE);
        builder(ItemTags.SHOVELS)
                .add(ModItemIds.GUIDITE_SHOVEL);
        builder(ItemTags.HOES)
                .add(ModItemIds.GUIDITE_HOE);
        builder(ItemTags.SPEARS)
                .add(ModItemIds.GUIDITE_SPEAR);
    }

}
