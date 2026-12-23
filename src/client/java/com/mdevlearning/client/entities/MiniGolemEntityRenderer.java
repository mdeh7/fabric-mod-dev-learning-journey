package com.mdevlearning.client.entities;

import com.mdevlearning.entities.MiniGolemEntity;
import com.mdevlearning.item.MyModJourneyItems;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

// Entity renderer allows you to view the entity in the game
// It tells Minecraft what texture, model, and entity render state to use for the entityee
public class MiniGolemEntityRenderer extends MobRenderer<MiniGolemEntity, MiniGolemEntityRenderState, MiniGolemEntityModel> {
    // The entity texture file location
    private static final Identifier TEXTURE = MyModJourneyItems.id("textures/entity/mini_golem.png");

    public MiniGolemEntityRenderer(EntityRendererProvider.Context context) {
        super(context, new MiniGolemEntityModel(context.bakeLayer(MyModJourneyEntityModelLayers.MINI_GOLEM)), 0.375f);
    }

    @Override
    public MiniGolemEntityRenderState createRenderState() {
        return new MiniGolemEntityRenderState();
    }

    @Override
    public Identifier getTextureLocation(MiniGolemEntityRenderState state) {
        return TEXTURE;
    }
}
