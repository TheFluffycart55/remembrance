package net.thefluffycart.remembrance;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.RenderLayer;
import net.thefluffycart.remembrance.block.MemoirBlocks;
import net.thefluffycart.remembrance.entity.MemoirEntities;
import net.thefluffycart.remembrance.entity.client.HallowModel;
import net.thefluffycart.remembrance.entity.client.HallowRenderer;
import net.thefluffycart.remembrance.entity.client.MemoirEntityModelLayers;

public class RemembranceClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        {
            EntityModelLayerRegistry.registerModelLayer(MemoirEntityModelLayers.HALLOW, HallowModel::getTexturedModelData);
            EntityRendererRegistry.register(MemoirEntities.HALLOW, HallowRenderer::new);
            BlockRenderLayerMap.INSTANCE.putBlock(MemoirBlocks.ECHO_FIRE, RenderLayer.getCutout());
        }
    }
}
