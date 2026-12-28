package com.legacy.client;

import com.legacy.LegacyMod;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@Mod(value = LegacyMod.ID, dist = Dist.CLIENT)
public class LegacyClient {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(LegacyMod.id("creator"), "main");

    public LegacyClient(IEventBus bus) {
        bus.addListener((EntityRenderersEvent.RegisterLayerDefinitions e) -> e.registerLayerDefinition(LAYER, CreatorModel::createLayer));
        bus.addListener((EntityRenderersEvent.RegisterRenderers e) -> e.registerEntityRenderer(LegacyMod.CREATOR.get(), CreatorRenderer::new));
    }
}
