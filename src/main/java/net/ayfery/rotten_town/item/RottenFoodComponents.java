package net.ayfery.rotten_town.item;

import net.minecraft.component.type.FoodComponent;

public class RottenFoodComponents {
    public static final FoodComponent VENISON = new FoodComponent.Builder()
            .nutrition(3)
            .saturationModifier(0.6F)
            .build();
    public static final FoodComponent COOKED_VENISON = new FoodComponent.Builder()
            .nutrition(9)
            .saturationModifier(0.9F)
            .build();
}
