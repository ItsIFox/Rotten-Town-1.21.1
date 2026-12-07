package net.ayfery.rotten_town.item;

import net.ayfery.rotten_town.RottenTown;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.UnbreakableComponent;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class RottenItems {

    public static final Item CLOTH = registerItems("cloth", new Item(new Item.Settings()));

    public static final Item STEEL_SHOVEL = registerItems("steel_shovel",
            new ShovelItem(RottenToolMaterials.STEEL, new Item.Settings()
                    .attributeModifiers(ShovelItem.createAttributeModifiers(RottenToolMaterials.STEEL, 3.0F,-3.0F))
                    .component(DataComponentTypes.UNBREAKABLE, new UnbreakableComponent(true))));
    public static final Item STEEL_PICKAXE = registerItems("steel_pickaxe",
            new PickaxeItem(RottenToolMaterials.STEEL, new Item.Settings()
                    .attributeModifiers(PickaxeItem.createAttributeModifiers(RottenToolMaterials.STEEL, 2.0F,-2.8f))
                    .component(DataComponentTypes.UNBREAKABLE, new UnbreakableComponent(true))));
    public static final Item STEEL_AXE = registerItems("steel_axe",
            new AxeItem(RottenToolMaterials.STEEL, new Item.Settings()
                    .attributeModifiers(AxeItem.createAttributeModifiers(RottenToolMaterials.STEEL, 4.0F,-3.2F))
                    .component(DataComponentTypes.UNBREAKABLE, new UnbreakableComponent(true))));
    public static final Item STEEL_HOE = registerItems("steel_hoe",
            new HoeItem(RottenToolMaterials.STEEL, new Item.Settings()
                    .attributeModifiers(HoeItem.createAttributeModifiers(RottenToolMaterials.STEEL, 2.0F,-2.5F))
                    .component(DataComponentTypes.UNBREAKABLE, new UnbreakableComponent(true))));
    public static final Item STEEL_INGOT = registerItems("steel_ingot", new Item(new Item.Settings()));

    private static Item registerItems(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(RottenTown.MOD_ID, name), item);
    }

    public static void registerModItems(){
        RottenTown.LOGGER.info("Registering Mod Itmes for " + RottenTown.MOD_ID);
    }
}
