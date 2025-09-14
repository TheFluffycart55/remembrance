package net.thefluffycart.remembrance.entity.client;

import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.feature.HeldItemFeatureRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.thefluffycart.remembrance.Remembrance;
import net.thefluffycart.remembrance.entity.custom.HallowEntity;

public class HallowRenderer extends MobEntityRenderer<HallowEntity, HallowModel> {

    private static final Identifier TEXTURE = Identifier.of(Remembrance.MOD_ID, "textures/entity/hallow.png");

    public HallowRenderer(EntityRendererFactory.Context context) {
        super(context, new HallowModel(context.getPart(MemoirEntityModelLayers.HALLOW)), 0.5f);
        this.addFeature(new HeldItemFeatureRenderer<>(this, context.getHeldItemRenderer()));
    }

    @Override
    public Identifier getTexture(HallowEntity entity) {
        return TEXTURE;
    }

    @Override
    public void render(HallowEntity livingEntity, float f, float g, MatrixStack matrixStack,
                       VertexConsumerProvider vertexConsumerProvider, int i) {
        super.render(livingEntity, f, g, matrixStack, vertexConsumerProvider, i);
    }
}