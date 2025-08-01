package patterns.behavioral.strategy;

import patterns.behavioral.strategy.example.Duck;
import patterns.behavioral.strategy.example.FlyOverWater;
import patterns.behavioral.strategy.example.SwimFast;
import patterns.behavioral.strategy.example.WalkClumsily;
import patterns.behavioral.strategy.taxes.CanadaTaxStrategy;
import patterns.behavioral.strategy.taxes.GermanyTaxStrategy;
import patterns.behavioral.strategy.taxes.TaxCalculator;
import patterns.behavioral.strategy.taxes.USATaxStrategy;

/**
 * ! Patrón Strategy
 *
 * El patrón Strategy es un patrón de diseño de software que define una familia de algoritmos,
 * los encapsula y los hace intercambiables.
 *
 *
 * * Es útil cuando se tiene una clase que tiene un comportamiento que puede cambiar en tiempo de
 * ejecución y se quiere delegar la responsabilidad de la implementación a otra clase.
 *
 * https://refactoring.guru/es/design-patterns/strategy
 */
public class StrategyApp {

    public static void main(String[] args) {
//        Duck duck1 = new Duck("Patito rápido", new SwimFast());
//        Duck duck2 = new Duck("Patito volador", new FlyOverWater());
//        Duck duck3 = new Duck("Patito torpe", new WalkClumsily());
//
//        System.out.println("Comienza la carrera de patos!");
//        duck1.performMove();
//        duck2.performMove();
//        duck3.performMove();
//
//        duck3.setStrategy(new FlyOverWater());
//        duck3.performMove();
//
//        duck3.setStrategy(new SwimFast());
//        duck3.performMove();

        TaxCalculator taxCalculator = new TaxCalculator(new USATaxStrategy());
        System.out.println();
        System.out.println("Cálculo de impuestos:");
        System.out.println("USA: $" + taxCalculator.calculate(100));

        System.out.println("\nCambiando a estrategia para Canada...");
        taxCalculator.setStrategy(new CanadaTaxStrategy());
        System.out.println("Canada: $" + taxCalculator.calculate(100));

        System.out.println("\nCambiando a estrategia para Germany...");
        taxCalculator.setStrategy(new GermanyTaxStrategy());
        System.out.println("Germany: $" + taxCalculator.calculate(100));
    }
}
