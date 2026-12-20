package ru.chinahat;

import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartPose;

public final class ChinaHatModel {
    private ChinaHatModel() {}

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        CubeListBuilder hat = CubeListBuilder.create()
            .texOffs(0, 0).addBox(-8.0F, -1.0F, -8.0F, 16.0F, 1.0F, 16.0F)
            .texOffs(0, 0).addBox(-6.0F, -3.0F, -6.0F, 12.0F, 2.0F, 12.0F)
            .texOffs(0, 0).addBox(-4.0F, -5.0F, -4.0F, 8.0F, 2.0F, 8.0F)
            .texOffs(0, 0).addBox(-2.0F, -7.0F, -2.0F, 4.0F, 2.0F, 4.0F);
        mesh.getRoot().addOrReplaceChild("hat", hat, PartPose.ZERO);
        return LayerDefinition.create(mesh, 32, 32);
    }
}