package patterns.creational.builder.builder;

import patterns.creational.builder.product.Meal;

public interface MealBuilder {
    void buildMainItem();
    void buildDrink();
    Meal getMeal();
}

