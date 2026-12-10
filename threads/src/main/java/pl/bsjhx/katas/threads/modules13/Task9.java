package pl.bsjhx.katas.threads.modules13;

import java.util.concurrent.*;

public class Task9 {

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        Future<Integer> f1;
        Future<Integer> f2;
        Future<Integer> f3;

        try (var executor = Executors.newFixedThreadPool(3)) {
            CompletionService<Integer> completionService =
                    new ExecutorCompletionService<>(executor);

            completionService.submit(getCallable(10, 1000));
            completionService.submit(getCallable(20, 3000));
            completionService.submit(getCallable(30, 5000));

            Future<Integer> take1 = completionService.take();
            System.out.println("completed: " + take1.get());

            Future<Integer> take2 = completionService.take();
            System.out.println("completed: " + take2.get());

            Future<Integer> take3 = completionService.take();
            System.out.println("completed: " + take3.get());
        }

    }

    private static Callable<Integer> getCallable(int n, int ms) {
        return () -> {
            Thread.sleep(ms);
            return n;
        };
    }
}
