package net.ayfery.rotten_town.entity;

import net.ayfery.rotten_town.RottenTown;
import net.ayfery.rotten_town.entity.custom.DeerEntity;
import net.ayfery.rotten_town.entity.custom.StarvedEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class RottenEntities {
    public static final EntityType<StarvedEntity> STARVED = Registry.register(Registries.ENTITY_TYPE,
            Identifier.of(RottenTown.MOD_ID, "starved"),
            EntityType.Builder.create(StarvedEntity::new, SpawnGroup.MONSTER)
                    .dimensions(0.6f, 1.812f)
                    .eyeHeight(1.75f)
                    .build());
    public static final EntityType<DeerEntity> DEER = Registry.register(Registries.ENTITY_TYPE,
            Identifier.of(RottenTown.MOD_ID, "deer"),
            EntityType.Builder.create(DeerEntity::new, SpawnGroup.CREATURE)
                    .dimensions(0.7f, 1.8f)
                    .eyeHeight(1.616f)
                    .build());


    public static void registerModEntities() {
        RottenTown.LOGGER.info("Registering Mod Entities for " + RottenTown.MOD_ID);
    }
}
