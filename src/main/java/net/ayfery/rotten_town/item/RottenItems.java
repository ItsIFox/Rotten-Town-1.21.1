package net.ayfery.rotten_town.item;

import net.ayfery.rotten_town.RottenTown;
import net.ayfery.rotten_town.entity.RottenEntites;
import net.ayfery.rotten_town.item.custom.BatItem;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.UnbreakableComponent;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class RottenItems {

    public static final Item CLOTH = registerItems("cloth",
            new Item(new Item.Settings()));
    public static final Item KNEECAPPER = registerItems("kneecapper",
            new BatItem(RottenToolMaterials.WOOD, new Item.Settings()
                    .attributeModifiers(BatItem.createAttributeModifiers(RottenToolMaterials.WOOD, 5,-2.4F))));

    public static final Item IRON_SHOVEL = registerItems("iron_shovel",
            new ShovelItem(RottenToolMaterials.IRON, new Item.Settings()
                    .attributeModifiers(ShovelItem.createAttributeModifiers(RottenToolMaterials.IRON, 2.0F,-3.0F))));
    public static final Item IRON_PICKAXE = registerItems("iron_pickaxe",
            new PickaxeItem(RottenToolMaterials.IRON, new Item.Settings()
                    .attributeModifiers(PickaxeItem.createAttributeModifiers(RottenToolMaterials.IRON, 1.0F,-2.8f))));
    public static final Item IRON_AXE = registerItems("iron_axe",
            new AxeItem(RottenToolMaterials.IRON, new Item.Settings()
                    .attributeModifiers(AxeItem.createAttributeModifiers(RottenToolMaterials.IRON, 3.0F,-3.2F))));
    public static final Item IRON_HOE = registerItems("iron_hoe",
            new HoeItem(RottenToolMaterials.IRON, new Item.Settings()
                    .attributeModifiers(HoeItem.createAttributeModifiers(RottenToolMaterials.IRON, 1.0F,-2.4F))));
    public static final Item MACHETE = registerItems("machete",
            new SwordItem(RottenToolMaterials.IRON, new Item.Settings()
                    .attributeModifiers(HoeItem.createAttributeModifiers(RottenToolMaterials.IRON, 2.0F,-2.4F))));

    public static final Item CRUDE_STEEL = registerItems("crude_steel",
            new Item(new Item.Settings()));
    public static final Item STEEL_INGOT = registerItems("steel_ingot",
            new Item(new Item.Settings()));
    public static final Item STEEL_SHOVEL = registerItems("steel_shovel",
            new ShovelItem(RottenToolMaterials.STEEL, new Item.Settings()
                    .attributeModifiers(ShovelItem.createAttributeModifiers(RottenToolMaterials.STEEL, 2.0F,-3.0F))
                    .component(DataComponentTypes.UNBREAKABLE, new UnbreakableComponent(true))));
    public static final Item STEEL_PICKAXE = registerItems("steel_pickaxe",
            new PickaxeItem(RottenToolMaterials.STEEL, new Item.Settings()
                    .attributeModifiers(PickaxeItem.createAttributeModifiers(RottenToolMaterials.STEEL, 1.0F,-2.8f))
                    .component(DataComponentTypes.UNBREAKABLE, new UnbreakableComponent(true))));
    public static final Item STEEL_AXE = registerItems("steel_axe",
            new AxeItem(RottenToolMaterials.STEEL, new Item.Settings()
                    .attributeModifiers(AxeItem.createAttributeModifiers(RottenToolMaterials.STEEL, 3.0F,-3.2F))
                    .component(DataComponentTypes.UNBREAKABLE, new UnbreakableComponent(true))));
    public static final Item STEEL_HOE = registerItems("steel_hoe",
            new HoeItem(RottenToolMaterials.STEEL, new Item.Settings()
                    .attributeModifiers(HoeItem.createAttributeModifiers(RottenToolMaterials.STEEL, 1.0F,-2.4F))
                    .component(DataComponentTypes.UNBREAKABLE, new UnbreakableComponent(true))));

    public static final Item STARVED_SPAWN_EGG = registerItems("starved_spawn_egg",
            new SpawnEggItem(RottenEntites.STARVED, 0x817171,0xCCCCCC, new Item.Settings()));


    private static Item registerItems(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(RottenTown.MOD_ID, name), item);
    }

    public static void registerModItems(){
        RottenTown.LOGGER.info("Registering Mod Items for " + RottenTown.MOD_ID);
    }
}
