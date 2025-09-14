package net.thefluffycart.remembrance.entity.client;

import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.util.Identifier;
import net.thefluffycart.remembrance.Remembrance;

public class MemoirEntityModelLayers {
    public static final EntityModelLayer HALLOW =
            new EntityModelLayer(Identifier.of(Remembrance.MOD_ID, "hallow"), "main");
}
