package net.ayfery.rotten_town.item;

import net.ayfery.rotten_town.block.RottenBlocks;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.ayfery.rotten_town.RottenTown;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class RottenItemsGroup {
    public static final ItemGroup ROTTEN_TOWN_ITEMS_GROUP = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(RottenTown.MOD_ID, "rotten_town_items"),
            FabricItemGroup.builder().icon(() -> new ItemStack(RottenItems.KNEECAPPER))
                    .displayName(Text.translatable("itemgroup.rotten_town_items_group"))
                    .entries((displayContext, entries) -> {
                        entries.add(RottenItems.KNEECAPPER);

                        entries.add(RottenItems.IRON_SHOVEL);
                        entries.add(RottenItems.IRON_PICKAXE);
                        entries.add(RottenItems.IRON_AXE);
                        entries.add(RottenItems.IRON_HOE);
                        entries.add(RottenItems.MACHETE);

                        entries.add(RottenBlocks.GOLD_BRICKS);

                        entries.add(RottenItems.CRUDE_STEEL);
                        entries.add(RottenItems.STEEL_INGOT);
                        entries.add(RottenBlocks.STEEL_BRICKS);
                        entries.add(RottenBlocks.STEEL_BLOCK);
                        entries.add(RottenItems.STEEL_SHOVEL);
                        entries.add(RottenItems.STEEL_PICKAXE);
                        entries.add(RottenItems.STEEL_AXE);
                        entries.add(RottenItems.STEEL_HOE);

                        entries.add(RottenItems.STARVED_SPAWN_EGG);
                        entries.add(RottenBlocks.STARVED_HEAD);

                        entries.add(RottenItems.DEER_SPAWN_EGG);
                        entries.add(RottenItems.VENISON);
                        entries.add(RottenItems.COOKED_VENISON);

                    }).build());

    public static void registerItemsGroup() {
        RottenTown.LOGGER.info("Registering items group for " + RottenTown.MOD_ID);
    }
}
