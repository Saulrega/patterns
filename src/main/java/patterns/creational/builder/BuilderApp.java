package patterns.creational.builder;

import static patterns.creational.builder.QueryBuilder.Directions.ASC;
import static patterns.creational.builder.QueryBuilder.Directions.DESC;

/**
 * ! Patrón Builder:
 * Es un patrón de diseño creacional que nos permite construir objetos complejos paso a paso.
 *
 * El patrón nos permite producir distintos tipos y representaciones de un objeto empleando el mismo
 * código de construcción.
 *
 * Es útil cuando se necesita construir un objeto complejo con muchas partes y se quiere que el proceso
 * de construcción sea independiente de las partes que lo componen.
 *
 * https://refactoring.guru/es/design-patterns/builder
 *
 */

public class BuilderApp {
    public static void main(String[] args) {
        Computer basicComputer = new ComputerBuilder()
                .setCPU("Intel Core 2")
                .setRAM("4 GB")
                .setStorage("128 GB")
                .build();

        System.out.println("Basic Computer");
        basicComputer.displayConfiguration();

        String usersQuery = new QueryBuilder("users")
                .select("id", "name", "email")
                .where("age > 18")
                .where("country = 'Cri'")
                .orderBy("name", ASC)
                .orderBy("age", DESC)
                .limit(10)
                .execute();

        System.out.println(usersQuery);
    }
}


