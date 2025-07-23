package patterns.creational.builder;

import patterns.creational.builder.builder.MealBuilder;
import patterns.creational.builder.builder.NonVegMealBuilder;
import patterns.creational.builder.builder.VegMealBuilder;
import patterns.creational.builder.director.MealDirector;
import patterns.creational.builder.product.Meal;

public class App {
    public static void main(String[] args) {
        MealDirector director = new MealDirector();

        MealBuilder vegBuilder = new VegMealBuilder();
        director.constructMeal(vegBuilder);
        Meal vegMeal = vegBuilder.getMeal();
        System.out.println("Veg Meal:");
        vegMeal.showItems();
        System.out.println("Total: $" + vegMeal.getCost());

        MealBuilder nonVegBuilder = new NonVegMealBuilder();
        director.constructMeal(nonVegBuilder);
        Meal nonVegMeal = nonVegBuilder.getMeal();
        System.out.println("\nNon-Veg Meal:");
        nonVegMeal.showItems();
        System.out.println("Total: $" + nonVegMeal.getCost());
    }
}

