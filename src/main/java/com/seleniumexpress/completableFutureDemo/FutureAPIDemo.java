package com.seleniumexpress.completableFutureDemo;

import java.util.concurrent.*;

public class FutureAPIDemo {

    public String getFirstName() throws InterruptedException {
        Thread.sleep(4000);
        return "Shyam";
    }

    public String getLastName() throws InterruptedException {
        Thread.sleep(4000);
        return "Yadav";
    }

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        FutureAPIDemo futureAPIDemo = new FutureAPIDemo();

        Callable task1 = new Callable<String>() {
            @Override
            public String call() throws Exception {
                return futureAPIDemo.getFirstName();
            }
        };

        Callable task2 = new Callable<String>() {
            @Override
            public String call() throws Exception {
                return futureAPIDemo.getLastName();
            }
        };

        ExecutorService executorService = Executors.newFixedThreadPool(2);
        Future<String> futureFirstName = executorService.submit(task1);
        Future<String> futureLastName = executorService.submit(task2);

        String firstname = futureFirstName.get();
        String lastname =  futureLastName.get();
        System.out.println(firstname+" "+lastname);

        System.out.println("done..");

    }
}
