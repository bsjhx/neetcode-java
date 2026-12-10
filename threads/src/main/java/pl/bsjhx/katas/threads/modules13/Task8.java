package pl.bsjhx.katas.threads.modules13;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Task8 {

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        Future<Integer> f1;
        Future<Integer> f2;
        Future<Integer> f3;

        try (var executor = Executors.newFixedThreadPool(3)) {
            f1 = executor.submit(getCallable(10, 1000));
            f2 = executor.submit(getCallable(20, 3000));
            f3 = executor.submit(getCallable(30, 5000));
        }

        int sum = f1.get();
        sum += f2.get();
        sum += f3.get();

        System.out.println("Sum: " + sum);
    }

    private static Callable<Integer> getCallable(int n, int ms) {
        return () -> {
            Thread.sleep(ms);
            return n;
        };
    }
}
