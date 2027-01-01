package net.ayfery.rotten_town;

import net.ayfery.rotten_town.block.RottenBlocks;
import net.ayfery.rotten_town.entity.RottenEntities;
import net.ayfery.rotten_town.entity.custom.DeerEntity;
import net.ayfery.rotten_town.entity.custom.StarvedEntity;
import net.ayfery.rotten_town.item.RottenItemsGroup;
import net.ayfery.rotten_town.item.RottenItems;
import net.ayfery.rotten_town.world.gen.RottenWorldGeneration;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.util.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class 	RottenTown implements ModInitializer {
	public static final String MOD_ID = "rotten_town";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		RottenItemsGroup.registerItemsGroup();
		RottenItems.registerModItems();
		RottenBlocks.registerRottenBlocks();
		RottenEntities.registerModEntities();
		RottenWorldGeneration.generateRottenWorldGen();

		FabricDefaultAttributeRegistry.register(RottenEntities.STARVED, StarvedEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(RottenEntities.DEER, DeerEntity.createAttributes());
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		LOGGER.info("Hello Fabric world!");
	}

	public static Identifier id(String path) {
		return Identifier.of(MOD_ID, path);
	}
}
