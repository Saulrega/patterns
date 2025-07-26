package patterns.creational.factoryFunction;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.function.Consumer;
import java.util.function.Function;

/**
 * ! Factory Function
 * Es un patrón de diseño que nos permite crear objetos o funciones de manera dinámica que serán
 * usados posteriormente en el código.
 *
 * * Es útil cuando necesitamos crear objetos o funciones de manera dinámica,
 * * es decir, en tiempo de ejecución y no en tiempo de compilación.
 *
 */
public class FactoryFunctionApp {
    public static void main(String[] args) {

        Consumer<String> greetInSpanish = createGreeter("es");
        greetInSpanish.accept("Carlos");

        Consumer<String> greetInEnglish = createGreeter("en");
        greetInEnglish.accept("Alice");

        Consumer<String> loggerInfo = createLogger("info");
        loggerInfo.accept("Aplicación iniciada correctamente.");

        Consumer<String> loggerWarn = createLogger("warn");
        loggerWarn.accept("El uso de memoria está alto.");

        Consumer<String> loggerError = createLogger("error");
        loggerError.accept("Error de conexión a la base de datos.");

    }

    public static Consumer<String> createGreeter(String lang) {
        return name -> {
            switch (lang) {
                case "es":
                    System.out.println("Hola, " + name + "!");
                    break;
                case "en":
                    System.out.println("Hello, " + name + "!");
                    break;
                case "fr":
                    System.out.println("Bonjour, " + name + "!");
                    break;
                default:
                    System.out.println("Idioma no soportado");
            }
        };
    }

    public static  Consumer<String> createLogger(String level){
        return message -> {
            switch (level){
                case "info":
                    System.out.println("[INFO: " + formatDate(new Date()) + "] " + message);
                    break;
                case "warn":
                    System.out.println("[WARN: " + formatDate(new Date()) + "] " + message);
                    break;
                case "error":
                    System.out.println("[ERROR: " + formatDate(new Date()) + "] " + message);
                    break;
                default:
                    System.out.println("Level not supported");
            }
        };
    }


    public static String formatDate(Date date){
        String pattern = "yyyy-MM-dd HH:mm:ss";
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
        return simpleDateFormat.format(date);
    }
}
