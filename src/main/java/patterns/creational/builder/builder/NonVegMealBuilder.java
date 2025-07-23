package patterns.creational.builder.builder;

import patterns.creational.builder.product.Meal;
import patterns.creational.builder.product.Coke;
import patterns.creational.builder.product.ChickenBurger;

public class NonVegMealBuilder implements MealBuilder {
    private Meal meal = new Meal();

    @Override
    public void buildMainItem() {
        meal.addItem(new ChickenBurger());
    }

    @Override
    public void buildDrink() {
        meal.addItem(new Coke());
    }

    @Override
    public Meal getMeal() {
        return meal;
    }
}
