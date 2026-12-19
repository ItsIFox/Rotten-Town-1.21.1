package net.ayfery.rotten_town.world.gen;

import net.ayfery.rotten_town.entity.RottenEntites;
import net.fabricmc.fabric.api.biome.v1.BiomeModification;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.SpawnLocationTypes;
import net.minecraft.entity.SpawnRestriction;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.world.Difficulty;
import net.minecraft.world.Heightmap;
import net.minecraft.world.biome.BiomeKeys;

public class RottenEntitySpawns {
    public static void addSpawns() {
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(),
                SpawnGroup.MONSTER, RottenEntites.STARVED, 50, 2, 16);

        SpawnRestriction.register(RottenEntites.STARVED, SpawnLocationTypes.ON_GROUND,
                Heightmap.Type.MOTION_BLOCKING_NO_LEAVES,
                (type, world, spawnReason, pos, random) -> {
                    if (world.getLightLevel(pos) > 7) {
                        return false;
                    }
                    if (world.getDifficulty() == Difficulty.PEACEFUL) {
                        return false;
                    }
                    return true;
                });

    }
}
