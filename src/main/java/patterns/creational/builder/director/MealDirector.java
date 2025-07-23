package patterns.creational.builder.director;

import patterns.creational.builder.builder.MealBuilder;

public class MealDirector {
    public void constructMeal(MealBuilder builder) {
        builder.buildMainItem();
        builder.buildDrink();
    }
}

