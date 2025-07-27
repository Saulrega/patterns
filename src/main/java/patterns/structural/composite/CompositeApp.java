package patterns.structural.composite;

import patterns.structural.composite.example.File;
import patterns.structural.composite.example.Folder;
import patterns.structural.composite.menu.MenuCategory;
import patterns.structural.composite.menu.MenuComponent;
import patterns.structural.composite.menu.MenuItem;

import java.util.ArrayList;
import java.util.Arrays;

/**
 * ! Patrón Composite
 * Es un patrón de diseño estructural que permite componer objetos
 * en estructuras de árbol para representar jerarquías.
 *
 * El patrón permite a los clientes tratar de manera uniforme a los objetos
 * individuales y a sus composiciones.
 *
 * * Es útil cuando necesitas tratar a los objetos individuales
 * * y a sus composiciones de manera uniforme, y la estructura
 * * de los objetos forma una jerarquía en árbol.
 *
 * https://refactoring.guru/es/design-patterns/composite
 *
 */
public class CompositeApp {

    public static void main(String[] args) {
//        File file1 = new File("archivo1.txt");
//        File file2 = new File("archivo2.txt");
//        File file3 = new File("archivo3.txt");
//        File file4 = new File("archivo4.txt");
//
//        Folder folder1 = new Folder("Carpeta 1");
//
//        folder1.add(file1);
//        folder1.add(file2);
//
//        Folder folder2 = new Folder("Carpeta 2");
//        folder2.add(file3);
//
//        Folder folder3 = new Folder("Carpeta 2");
//        folder3.add(file4);
//        folder2.add(folder3);
//
//        Folder rootFolder = new Folder("Carpeta Root");
//
//
//        rootFolder.add(folder1);
//        rootFolder.add(folder2);
//
//        rootFolder.showDetails("");

        MenuItem salad = new MenuItem("Ensalada", 5.99);
        MenuItem soup = new MenuItem("Sopa de tomate", 4.99);
        MenuItem steak = new MenuItem("Bistec", 15.99);
        MenuItem soda = new MenuItem("Refresco", 2.5);
        MenuItem dessert = new MenuItem("Pastel de chocolate", 6.5);
        MenuItem coffee = new MenuItem("Café", 1.99);

        // Crear categorías de menú y añadir ítems
        MenuCategory appetizers = new MenuCategory("Entradas");
        appetizers.add(salad);
        appetizers.add(soup);

        MenuCategory mainCourse = new MenuCategory("Plato Principal");
        mainCourse.add(steak);

        MenuCategory beverages = new MenuCategory("Bebidas");
        beverages.add(soda);
        beverages.add(coffee);

        MenuCategory desserts = new MenuCategory("Postres");
        desserts.add(dessert);

        // Crear un menú principal que contiene todas las categorías
        MenuCategory mainMenu = new MenuCategory("Menú Principal");
        mainMenu.add(new ArrayList<MenuComponent>(Arrays.asList(appetizers, beverages, desserts)));
         mainMenu.add(mainCourse);
        // mainMenu.add(beverages);
        // mainMenu.add(desserts);

        // Mostrar la estructura completa del menú
        System.out.println("Menú del Restaurante:");
        mainMenu.showDetails(" ");
    }
}
