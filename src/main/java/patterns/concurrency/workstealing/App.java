package patterns.concurrency.workstealing;

import java.util.concurrent.ForkJoinPool;

public class App {
    public static void main(String[] args) {
        long[] array = new long[10_000];
        for (int i = 0; i < array.length; i++) {
            array[i] = i + 1;
        }

        ForkJoinPool pool = new ForkJoinPool();
        SumTask task = new SumTask(array, 0, array.length);

        long result = pool.invoke(task);

        System.out.println("Suma total: " + result);
    }
}
