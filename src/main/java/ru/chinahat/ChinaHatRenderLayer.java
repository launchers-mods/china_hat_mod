package ru.chinahat;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.layers.RenderLayerParent;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;

public class ChinaHatRenderLayer extends RenderLayer<AvatarRenderState, PlayerModel> {
    private static final ResourceLocation TEXTURE =
        ResourceLocation.fromNamespaceAndPath("chinahat", "textures/entity/china_hat.png");
    private final ModelPart hat;

    public ChinaHatRenderLayer(RenderLayerParent<AvatarRenderState, PlayerModel> parent, EntityModelSet models) {
        super(parent);
        this.hat = models.bakeLayer(ChinaHatClient.HAT_LAYER).getChild("hat");
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector collector, int packedLight,
                       AvatarRenderState state, float yRot, float xRot) {
        if (!ChinaHatClient.hatEnabled) return;
        poseStack.pushPose();
        this.getParentModel().head.translateAndRotate(poseStack);
        collector.submitModelPart(this.hat, poseStack, RenderType.entityCutoutNoCull(TEXTURE), packedLight, 0);
        poseStack.popPose();
    }
}