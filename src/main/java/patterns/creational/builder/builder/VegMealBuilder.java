package patterns.creational.builder.builder;

import patterns.creational.builder.product.Meal;
import patterns.creational.builder.product.OrangeJuice;
import patterns.creational.builder.product.VegBurger;

public class VegMealBuilder implements MealBuilder {
    private Meal meal = new Meal();

    @Override
    public void buildMainItem() {
        meal.addItem(new VegBurger());
    }

    @Override
    public void buildDrink() {
        meal.addItem(new OrangeJuice());
    }

    @Override
    public Meal getMeal() {
        return meal;
    }
}


