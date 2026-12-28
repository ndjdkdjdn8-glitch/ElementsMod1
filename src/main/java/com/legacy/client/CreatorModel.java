package com.legacy.client;

import com.legacy.CreatorEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class CreatorModel extends HierarchicalModel<CreatorEntity> {
    private static final float ORB_Y = 0F;
    private final ModelPart base, root;

    public CreatorModel(ModelPart base) {
        this.base = base;
        this.root = base.getChild("root");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot().addOrReplaceChild("root", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(128,0).addBox(-11F,14F,-5.0F,22F,6F,10F)
            .texOffs(0,64).addBox(-11F,14F,-5.5F,2F,6F,1F)
            .texOffs(0,64).addBox(9F,14F,-5.5F,2F,6F,1F)
            .texOffs(128,0).addBox(-9F,8F,-4.5F,18F,6F,9F)
            .texOffs(0,64).addBox(-9F,8F,-5.0F,2F,6F,1F)
            .texOffs(0,64).addBox(7F,8F,-5.0F,2F,6F,1F)
            .texOffs(128,0).addBox(-8F,2F,-4.0F,16F,6F,8F)
            .texOffs(0,64).addBox(-8F,2F,-4.5F,2F,6F,1F)
            .texOffs(0,64).addBox(6F,2F,-4.5F,2F,6F,1F)
            .texOffs(0,64).addBox(-11F,20F,-5.5F,22F,1F,11F)
            .texOffs(0,0).addBox(-7F,-12F,-4F,14F,14F,8F)
            .texOffs(0,64).addBox(-7F,0F,-4.5F,14F,2F,9F)
            .texOffs(0,64).addBox(-1F,14F,-6F,2F,3F,1F)
            .texOffs(128,192).addBox(-6F,14F,-6F,2F,3F,1F)
            .texOffs(0,192).addBox(4F,14F,-6F,2F,3F,1F)
            .texOffs(0,64).addBox(-1F,9F,-6F,2F,3F,1F)
            .texOffs(128,192).addBox(-6F,9F,-6F,2F,3F,1F)
            .texOffs(0,192).addBox(4F,9F,-6F,2F,3F,1F)
            .texOffs(0,64).addBox(-1F,4F,-6F,2F,3F,1F)
            .texOffs(128,192).addBox(-6F,4F,-6F,2F,3F,1F)
            .texOffs(0,192).addBox(4F,4F,-6F,2F,3F,1F)
            .texOffs(0,64).addBox(-3F,-9F,-5.5F,6F,6F,2F)
            .texOffs(0,192).addBox(-2F,-8F,-6F,4F,4F,1F)
            .texOffs(0,0).addBox(-9F,-12F,5F,18F,31F,1F)
            , PartPose.offset(0F,0F,0F));
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(128,64).addBox(-5F,-10F,-5F,10F,10F,10F)
            .texOffs(128,128).addBox(-3.5F,-5F,-5.5F,2F,1F,1F)
            .texOffs(128,128).addBox(1.5F,-5F,-5.5F,2F,1F,1F)
            .texOffs(0,64).addBox(-5.5F,-11F,-5.5F,11F,2F,11F)
            .texOffs(0,64).addBox(-5.5F,-15F,-5.5F,2F,4F,2F)
            .texOffs(0,64).addBox(-1F,-17F,-5.5F,2F,6F,2F)
            .texOffs(0,64).addBox(3.5F,-15F,-5.5F,2F,4F,2F)
            .texOffs(0,64).addBox(-5.5F,-15F,3.5F,2F,4F,2F)
            .texOffs(0,64).addBox(3.5F,-15F,3.5F,2F,4F,2F)
            .texOffs(0,192).addBox(-0.5F,-11F,-6F,1F,2F,1F)
            , PartPose.offset(0F,-12F,0F));
        PartDefinition armR = root.addOrReplaceChild("armR", CubeListBuilder.create().texOffs(0,0).addBox(-3F,-1F,-3F,6F,13F,6F)
            .texOffs(0,64).addBox(-3.5F,10F,-3.5F,7F,2F,7F)
            .texOffs(128,64).addBox(-2F,12F,-2F,4F,4F,4F)
            .texOffs(0,64).addBox(-4F,-2F,-4F,8F,4F,8F)
            , PartPose.offset(-10F,-11F,0F));
        PartDefinition armL = root.addOrReplaceChild("armL", CubeListBuilder.create().texOffs(0,0).addBox(-3F,-1F,-3F,6F,13F,6F)
            .texOffs(0,64).addBox(-3.5F,10F,-3.5F,7F,2F,7F)
            .texOffs(128,64).addBox(-2F,12F,-2F,4F,4F,4F)
            .texOffs(0,64).addBox(-4F,-2F,-4F,8F,4F,8F)
            , PartPose.offset(10F,-11F,0F));
        PartDefinition staff = armR.addOrReplaceChild("staff", CubeListBuilder.create().texOffs(0,0).addBox(-2F,-10F,-4F,2F,42F,2F)
            .texOffs(0,64).addBox(-2.5F,25F,-4.5F,3F,2F,3F)
            .texOffs(0,64).addBox(-2.5F,3F,-4.5F,3F,2F,3F)
            .texOffs(0,64).addBox(-2.5F,-11F,-4.5F,3F,2F,3F)
            .texOffs(0,64).addBox(-5F,-13F,-4F,8F,2F,2F)
            .texOffs(0,64).addBox(-5F,-22F,-4F,8F,2F,2F)
            .texOffs(0,64).addBox(-6F,-20F,-4F,2F,7F,2F)
            .texOffs(0,64).addBox(2F,-20F,-4F,2F,7F,2F)
            .texOffs(128,192).addBox(-3F,-19F,-4F,4F,4F,2F)
            , PartPose.offset(0F,0F,0F));
        PartDefinition orbs = root.addOrReplaceChild("orbs", CubeListBuilder.create(), PartPose.offset(0F,0F,0F));
        PartDefinition ring1 = root.addOrReplaceChild("ring1", CubeListBuilder.create().texOffs(0,448).addBox(16F,7F,-1F,2F,1F,2F)
            .texOffs(0,448).addBox(16F,7F,2F,2F,1F,2F)
            .texOffs(0,448).addBox(15F,7F,4F,2F,1F,2F)
            .texOffs(0,448).addBox(14F,7F,7F,2F,1F,2F)
            .texOffs(0,448).addBox(13F,7F,9F,2F,1F,2F)
            .texOffs(0,448).addBox(11F,7F,11F,2F,1F,2F)
            .texOffs(0,448).addBox(9F,7F,13F,2F,1F,2F)
            .texOffs(0,448).addBox(7F,7F,14F,2F,1F,2F)
            .texOffs(0,448).addBox(4F,7F,15F,2F,1F,2F)
            .texOffs(0,448).addBox(2F,7F,16F,2F,1F,2F)
            .texOffs(0,448).addBox(-1F,7F,16F,2F,1F,2F)
            .texOffs(0,448).addBox(-4F,7F,16F,2F,1F,2F)
            .texOffs(0,448).addBox(-6F,7F,15F,2F,1F,2F)
            .texOffs(0,448).addBox(-9F,7F,14F,2F,1F,2F)
            .texOffs(0,448).addBox(-11F,7F,13F,2F,1F,2F)
            .texOffs(0,448).addBox(-13F,7F,11F,2F,1F,2F)
            .texOffs(0,448).addBox(-15F,7F,9F,2F,1F,2F)
            .texOffs(0,448).addBox(-16F,7F,7F,2F,1F,2F)
            .texOffs(0,448).addBox(-17F,7F,4F,2F,1F,2F)
            .texOffs(0,448).addBox(-18F,7F,2F,2F,1F,2F)
            .texOffs(0,448).addBox(-18F,7F,-1F,2F,1F,2F)
            .texOffs(0,448).addBox(-18F,7F,-4F,2F,1F,2F)
            .texOffs(0,448).addBox(-17F,7F,-6F,2F,1F,2F)
            .texOffs(0,448).addBox(-16F,7F,-9F,2F,1F,2F)
            .texOffs(0,448).addBox(-15F,7F,-11F,2F,1F,2F)
            .texOffs(0,448).addBox(-13F,7F,-13F,2F,1F,2F)
            .texOffs(0,448).addBox(-11F,7F,-15F,2F,1F,2F)
            .texOffs(0,448).addBox(-9F,7F,-16F,2F,1F,2F)
            .texOffs(0,448).addBox(-6F,7F,-17F,2F,1F,2F)
            .texOffs(0,448).addBox(-4F,7F,-18F,2F,1F,2F)
            .texOffs(0,448).addBox(-1F,7F,-18F,2F,1F,2F)
            .texOffs(0,448).addBox(2F,7F,-18F,2F,1F,2F)
            .texOffs(0,448).addBox(4F,7F,-17F,2F,1F,2F)
            .texOffs(0,448).addBox(7F,7F,-16F,2F,1F,2F)
            .texOffs(0,448).addBox(9F,7F,-15F,2F,1F,2F)
            .texOffs(0,448).addBox(11F,7F,-13F,2F,1F,2F)
            .texOffs(0,448).addBox(13F,7F,-11F,2F,1F,2F)
            .texOffs(0,448).addBox(14F,7F,-9F,2F,1F,2F)
            .texOffs(0,448).addBox(15F,7F,-6F,2F,1F,2F)
            .texOffs(0,448).addBox(16F,7F,-4F,2F,1F,2F)
            , PartPose.offset(0F,0F,0F));
        PartDefinition ring2 = root.addOrReplaceChild("ring2", CubeListBuilder.create().texOffs(128,192).addBox(13F,14F,-1F,2F,1F,2F)
            .texOffs(128,192).addBox(13F,14F,2F,2F,1F,2F)
            .texOffs(128,192).addBox(12F,14F,4F,2F,1F,2F)
            .texOffs(128,192).addBox(11F,14F,6F,2F,1F,2F)
            .texOffs(128,192).addBox(9F,14F,8F,2F,1F,2F)
            .texOffs(128,192).addBox(7F,14F,10F,2F,1F,2F)
            .texOffs(128,192).addBox(5F,14F,12F,2F,1F,2F)
            .texOffs(128,192).addBox(3F,14F,12F,2F,1F,2F)
            .texOffs(128,192).addBox(0F,14F,13F,2F,1F,2F)
            .texOffs(128,192).addBox(-2F,14F,13F,2F,1F,2F)
            .texOffs(128,192).addBox(-5F,14F,12F,2F,1F,2F)
            .texOffs(128,192).addBox(-7F,14F,12F,2F,1F,2F)
            .texOffs(128,192).addBox(-9F,14F,10F,2F,1F,2F)
            .texOffs(128,192).addBox(-11F,14F,8F,2F,1F,2F)
            .texOffs(128,192).addBox(-13F,14F,6F,2F,1F,2F)
            .texOffs(128,192).addBox(-14F,14F,4F,2F,1F,2F)
            .texOffs(128,192).addBox(-15F,14F,2F,2F,1F,2F)
            .texOffs(128,192).addBox(-15F,14F,-1F,2F,1F,2F)
            .texOffs(128,192).addBox(-15F,14F,-4F,2F,1F,2F)
            .texOffs(128,192).addBox(-14F,14F,-6F,2F,1F,2F)
            .texOffs(128,192).addBox(-13F,14F,-8F,2F,1F,2F)
            .texOffs(128,192).addBox(-11F,14F,-10F,2F,1F,2F)
            .texOffs(128,192).addBox(-9F,14F,-12F,2F,1F,2F)
            .texOffs(128,192).addBox(-7F,14F,-14F,2F,1F,2F)
            .texOffs(128,192).addBox(-5F,14F,-14F,2F,1F,2F)
            .texOffs(128,192).addBox(-2F,14F,-15F,2F,1F,2F)
            .texOffs(128,192).addBox(0F,14F,-15F,2F,1F,2F)
            .texOffs(128,192).addBox(3F,14F,-14F,2F,1F,2F)
            .texOffs(128,192).addBox(5F,14F,-14F,2F,1F,2F)
            .texOffs(128,192).addBox(7F,14F,-12F,2F,1F,2F)
            .texOffs(128,192).addBox(9F,14F,-10F,2F,1F,2F)
            .texOffs(128,192).addBox(11F,14F,-8F,2F,1F,2F)
            .texOffs(128,192).addBox(12F,14F,-6F,2F,1F,2F)
            .texOffs(128,192).addBox(13F,14F,-4F,2F,1F,2F)
            , PartPose.offset(0F,0F,0F));
        PartDefinition orb_fire = orbs.addOrReplaceChild("orb_fire", CubeListBuilder.create().texOffs(0,256).addBox(16F,-9F,8F,6F,6F,6F)
            .texOffs(0,256).addBox(14F,-9F,11F,1F,1F,1F)
            .texOffs(0,256).addBox(23F,-2F,13F,1F,1F,1F)
            .texOffs(0,256).addBox(21F,-11F,8F,1F,1F,1F)
            .texOffs(0,256).addBox(16F,-1F,9F,1F,1F,1F)
            , PartPose.offset(0F,0F,0F));
        PartDefinition orb_ice = orbs.addOrReplaceChild("orb_ice", CubeListBuilder.create().texOffs(128,256).addBox(-3F,-9F,19F,6F,6F,6F)
            .texOffs(128,256).addBox(-5F,-9F,22F,1F,1F,1F)
            .texOffs(128,256).addBox(4F,-2F,24F,1F,1F,1F)
            .texOffs(128,256).addBox(2F,-11F,19F,1F,1F,1F)
            .texOffs(128,256).addBox(-3F,-1F,20F,1F,1F,1F)
            , PartPose.offset(0F,0F,0F));
        PartDefinition orb_nature = orbs.addOrReplaceChild("orb_nature", CubeListBuilder.create().texOffs(0,320).addBox(-22F,-9F,8F,6F,6F,6F)
            .texOffs(0,320).addBox(-24F,-9F,11F,1F,1F,1F)
            .texOffs(0,320).addBox(-15F,-2F,13F,1F,1F,1F)
            .texOffs(0,320).addBox(-17F,-11F,8F,1F,1F,1F)
            .texOffs(0,320).addBox(-22F,-1F,9F,1F,1F,1F)
            , PartPose.offset(0F,0F,0F));
        PartDefinition orb_water = orbs.addOrReplaceChild("orb_water", CubeListBuilder.create().texOffs(128,384).addBox(-22F,-9F,-14F,6F,6F,6F)
            .texOffs(128,384).addBox(-24F,-9F,-11F,1F,1F,1F)
            .texOffs(128,384).addBox(-15F,-2F,-9F,1F,1F,1F)
            .texOffs(128,384).addBox(-17F,-11F,-14F,1F,1F,1F)
            .texOffs(128,384).addBox(-22F,-1F,-13F,1F,1F,1F)
            , PartPose.offset(0F,0F,0F));
        PartDefinition orb_bolt = orbs.addOrReplaceChild("orb_bolt", CubeListBuilder.create().texOffs(0,384).addBox(-3F,-9F,-25F,6F,6F,6F)
            .texOffs(0,384).addBox(-5F,-9F,-22F,1F,1F,1F)
            .texOffs(0,384).addBox(4F,-2F,-20F,1F,1F,1F)
            .texOffs(0,384).addBox(2F,-11F,-25F,1F,1F,1F)
            .texOffs(0,384).addBox(-3F,-1F,-24F,1F,1F,1F)
            , PartPose.offset(0F,0F,0F));
        PartDefinition orb_void = orbs.addOrReplaceChild("orb_void", CubeListBuilder.create().texOffs(128,320).addBox(16F,-9F,-14F,6F,6F,6F)
            .texOffs(128,320).addBox(14F,-9F,-11F,1F,1F,1F)
            .texOffs(128,320).addBox(23F,-2F,-9F,1F,1F,1F)
            .texOffs(128,320).addBox(21F,-11F,-14F,1F,1F,1F)
            .texOffs(128,320).addBox(16F,-1F,-13F,1F,1F,1F)
            , PartPose.offset(0F,0F,0F));
        return LayerDefinition.create(mesh, 256, 512);
    }

    @Override
    public ModelPart root() { return base; }

    @Override
    public void setupAnim(CreatorEntity entity, float swing, float swingAmount, float age, float headYaw, float headPitch) {
        root.y = -3F + (float)Math.sin(age * 0.08F) * 2F;
        ModelPart head = root.getChild("head");
        head.yRot = headYaw * ((float)Math.PI / 180F);
        head.xRot = headPitch * ((float)Math.PI / 180F);
        ModelPart orbs = root.getChild("orbs");
        orbs.yRot = age * 0.04F;
        orbs.getChild("orb_fire").y = (float)Math.sin(age * 0.1F + 0) * 3F + ORB_Y;
        orbs.getChild("orb_ice").y = (float)Math.sin(age * 0.1F + 1) * 3F + ORB_Y;
        orbs.getChild("orb_nature").y = (float)Math.sin(age * 0.1F + 2) * 3F + ORB_Y;
        orbs.getChild("orb_water").y = (float)Math.sin(age * 0.1F + 3) * 3F + ORB_Y;
        orbs.getChild("orb_bolt").y = (float)Math.sin(age * 0.1F + 4) * 3F + ORB_Y;
        orbs.getChild("orb_void").y = (float)Math.sin(age * 0.1F + 5) * 3F + ORB_Y;
        root.getChild("ring1").yRot = -age * 0.06F;
        root.getChild("ring2").yRot = age * 0.09F;
        root.getChild("armL").xRot = -0.6F + (float)Math.sin(age * 0.08F) * 0.1F;
    }
}
