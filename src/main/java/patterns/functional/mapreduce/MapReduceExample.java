package patterns.functional.mapreduce;

import java.util.Arrays;
import java.util.List;

public class MapReduceExample {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("hola", "mundo", "java", "pattern", "mapreduce");

        // Map: transformamos cada palabra en su longitud
        // Reduce: sumamos las longitudes
        int totalLength = words.stream()
                .map(String::length)   // Map
                .reduce(0, Integer::sum); // Reduce

        System.out.println("Longitud total de todas las palabras: " + totalLength);
    }
}
