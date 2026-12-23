package com.mdevlearning.client.entities;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartNames;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

// MiniGolemEntityModel defines the visual model for the Mini Golem entity
// Extends EntityModel, and specifies how the entity's body parts are named
public class MiniGolemEntityModel extends EntityModel<MiniGolemEntityRenderState> {
    private final ModelPart head;
    private final ModelPart leftLeg;
    private final ModelPart rightLeg;

    public MiniGolemEntityModel(ModelPart root) {
        super(root);
        this.head = root.getChild(PartNames.HEAD);
        this.leftLeg = root.getChild(PartNames.LEFT_LEG);
        this.rightLeg = root.getChild(PartNames.RIGHT_LEG);
    }

    /* This function defines the Mini Golems 3D model
    It creates its body, head, and legs as cuboids, setting their positions and texture mappings, and returns a LayerDefinition for rendering */
    /* Each part is added with an offset point, which is the origin for all of the transformations applied to that part
    All other coordinates in the model part are measured relative to this offset point */
    // Note: Higher Y values in the model correspond to the bottom of the entity. This is the reverse, compared to in-game coordinates
    public static LayerDefinition getTexturedModelData() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition root = modelData.getRoot();
        root.addOrReplaceChild(
                PartNames.BODY,
                CubeListBuilder.create().addBox(
                        /* x: */ -6,
                        /* y: */ -6,
                        /* z: */ -6,
                        /* width: */ 12,
                        /* height: */ 12,
                        /* depth: */ 12
                ),
                PartPose.offset(0, 8, 0)
        );
        root.addOrReplaceChild(
                PartNames.HEAD,
                CubeListBuilder.create().texOffs(36, 0).addBox(-3, -6, -3, 6, 6, 6),
                PartPose.offset(0, 2, 0)
        );
        root.addOrReplaceChild(
                PartNames.LEFT_LEG,
                CubeListBuilder.create().texOffs(48, 12).addBox(-2, 0, -2, 4, 10, 4),
                PartPose.offset(-2.5f, 14, 0)
        );
        root.addOrReplaceChild(
                PartNames.RIGHT_LEG,
                CubeListBuilder.create().texOffs(48, 12).addBox(-2, 0, -2, 4, 10, 4),
                PartPose.offset(2.5f, 14, 0)
        );

        return LayerDefinition.create(modelData, 64, 32);
        
    }

    // This gives the entity a walking animation
    @Override
    public void setupAnim(MiniGolemEntityRenderState state) {
        super.setupAnim(state);

        // TODO - Add comments explaining what these lines do
        this.head.xRot = state.xRot * Mth.DEG_TO_RAD;
        this.head.yRot = state.yRot * Mth.DEG_TO_RAD;
        float limbSwingAmplitude = state.walkAnimationSpeed;
        float limbSwingAnimationProgress = state.walkAnimationPos;
        this.leftLeg.xRot = Mth.cos(limbSwingAnimationProgress * 0.2f + Mth.PI) * 1.4f * limbSwingAmplitude;
        this.rightLeg.xRot = Mth.cos(limbSwingAnimationProgress * 0.2f) * 1.4f * limbSwingAmplitude;
    }
}
