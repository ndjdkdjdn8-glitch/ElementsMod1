package com.legacy.client;

import com.legacy.CreatorEntity;
import com.legacy.LegacyMod;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class CreatorRenderer extends MobRenderer<CreatorEntity, CreatorModel> {
    private static final ResourceLocation TEXTURE = LegacyMod.id("textures/entity/creator.png");
    private static final RenderType GLOW = RenderType.eyes(LegacyMod.id("textures/entity/creator_glow.png"));

    public CreatorRenderer(EntityRendererProvider.Context context) {
        super(context, new CreatorModel(context.bakeLayer(LegacyClient.LAYER)), 1.0F);
        addLayer(new EyesLayer<CreatorEntity, CreatorModel>(this) {
            @Override
            public RenderType renderType() { return GLOW; }
        });
    }

    @Override
    public ResourceLocation getTextureLocation(CreatorEntity entity) { return TEXTURE; }

    @Override
    protected void scale(CreatorEntity entity, PoseStack pose, float partialTick) { pose.scale(1.3F, 1.3F, 1.3F); }
}
