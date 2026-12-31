package net.ayfery.rotten_town.block;

import net.ayfery.rotten_town.RottenTown;
import net.ayfery.rotten_town.block.custom.RottenSkullBlock;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.MapColor;
import net.minecraft.block.enums.NoteBlockInstrument;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;

public class RottenBlocks {
    public static final Block STEEL_BLOCK = registerBlock("steel_block",
            new Block(AbstractBlock.Settings.create().strength(4f)
                    .mapColor(MapColor.BLACK)
                    .requiresTool()
                    .strength(50.0F, 1200.0F)
                    .sounds(BlockSoundGroup.METAL)));

    public static final Block STEEL_BRICKS = registerBlock("steel_bricks",
            new Block(AbstractBlock.Settings.create().strength(4f)
                    .mapColor(MapColor.BLACK)
                    .requiresTool()
                    .strength(50.0F, 1200.0F)
                    .sounds(BlockSoundGroup.METAL)));
    public static final Block GOLD_BRICKS = registerBlock("gold_bricks",
            new Block(AbstractBlock.Settings.create()
                    .mapColor(MapColor.GOLD)
                    .instrument(NoteBlockInstrument.BELL)
                    .requiresTool()
                    .strength(3.0F, 6.0F)
                    .sounds(BlockSoundGroup.METAL)));

    public static final Block STARVED_HEAD = registerBlock("starved_head",
            new RottenSkullBlock(AbstractBlock.Settings.create()
                    .strength(1.0F)
                    .pistonBehavior(PistonBehavior.DESTROY)));

    private static Block registerBlock(String name, Block block) {
        registerBlockItem(name, block);
        return Registry.register(Registries.BLOCK, Identifier.of(RottenTown.MOD_ID, name), block);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(Registries.ITEM, Identifier.of(RottenTown.MOD_ID, name),
                new BlockItem(block, new Item.Settings()));
    }

    public static void registerRottenBlocks() {
        RottenTown.LOGGER.info("Registering Mod Blocks for " + RottenTown.MOD_ID);
    }
}
