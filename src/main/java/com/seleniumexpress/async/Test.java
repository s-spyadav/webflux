package com.seleniumexpress.async;

import java.util.concurrent.*;

public class Test {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
//        for (int i = 0; i < 10; i++) {
//            Thread task1 = new Thread(new Task());
//            task1.start();
//        }

        ExecutorService executorService = Executors.newFixedThreadPool(1);
        Future<String> submit = executorService.submit(new Task2());
        //String s = submit.get();
        //System.out.println(s);
        System.out.println("main method called"+Thread.currentThread().getName());
    }
}

class  Task implements Runnable{
    @Override
    public void run() {
        System.out.println("Task running method getting called");
    }
}
class Task2 implements Callable<String>{
    @Override
    public String call() throws Exception {
        for (int i = 0; i < 10; i++) {
            System.out.println("Called by..."+Thread.currentThread().getName());
        }
        return "done with call method";
    }
}
