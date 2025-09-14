package net.thefluffycart.remembrance.entity;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.thefluffycart.remembrance.Remembrance;
import net.thefluffycart.remembrance.entity.custom.HallowEntity;

public class MemoirEntities {
    public static final EntityType<HallowEntity> HALLOW = Registry.register(Registries.ENTITY_TYPE,
            Identifier.of(Remembrance.MOD_ID, "hallow"),
            EntityType.Builder.create(HallowEntity::new, SpawnGroup.MONSTER).dimensions(0.8f, 1.8f).build());

    public static void registerModEntities()
    {
        Remembrance.LOGGER.info("Registering Mod Entities for " + Remembrance.MOD_ID);
    }
}
