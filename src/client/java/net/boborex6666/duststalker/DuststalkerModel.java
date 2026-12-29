package net.boborex6666.duststalker;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public final class DuststalkerModel extends EntityModel<DuststalkerRenderState> {
    private float opacity = 0.25F;

    public DuststalkerModel(ModelPart root) {
        super(root);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        // Cuboids reconstructed from the six boxes in the supplied Blockbench OBJ.
        root.addOrReplaceChild("head",
                CubeListBuilder.create().texOffs(0, 0).addBox(-5, -23, -5, 10, 8, 10),
                net.minecraft.client.model.geom.PartPose.ZERO);
        root.addOrReplaceChild("body",
                CubeListBuilder.create().texOffs(0, 32).addBox(-8, -15, -8, 16, 22, 16),
                net.minecraft.client.model.geom.PartPose.ZERO);
        root.addOrReplaceChild("right_arm",
                CubeListBuilder.create().texOffs(64, 0).addBox(7, -4, -5, 16, 8, 8),
                net.minecraft.client.model.geom.PartPose.ZERO);
        root.addOrReplaceChild("left_arm",
                CubeListBuilder.create().texOffs(64, 16).addBox(-18, -4, -13, 16, 8, 8),
                net.minecraft.client.model.geom.PartPose.ZERO);
        root.addOrReplaceChild("right_leg",
                CubeListBuilder.create().texOffs(64, 32).addBox(-18, -14, -13, 16, 8, 6),
                net.minecraft.client.model.geom.PartPose.ZERO);
        root.addOrReplaceChild("left_leg",
                CubeListBuilder.create().texOffs(64, 48).addBox(-19, -14, 6, 16, 8, 8),
                net.minecraft.client.model.geom.PartPose.ZERO);
        return LayerDefinition.create(mesh, 128, 128);
    }

    public void setRevealed(boolean revealed) {
        this.opacity = revealed ? 1.0F : 0.25F;
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, int color) {
        int alpha = Math.round(this.opacity * 255.0F) << 24;
        super.renderToBuffer(poseStack, buffer, packedLight, packedOverlay, (color & 0x00FFFFFF) | alpha);
    }
}
