package net.ayfery.rotten_town.item;

import net.ayfery.rotten_town.RottenTown;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class RottenItems {

    public static final Item CLOTH = registerItems("cloth", new Item(new Item.Settings()));
    public static final Item STEEL_INGOT = registerItems("steel_ingot", new Item(new Item.Settings()));

    private static Item registerItems(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(RottenTown.MOD_ID, name), item);
    }

    public static void registerModItems(){
        RottenTown.LOGGER.info("Registering Mod Itmes for " + RottenTown.MOD_ID);
    }
}
