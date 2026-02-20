package com.seleniumexpress.completableFutureDemo;

import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class CompletableFutureDemo {
    public String getFirstName()  {
        try {
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return "Shyam";
    }

    public String getLastName()  {
        try {
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return "Yadav";
    }

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        CompletableFutureDemo completableFutureDemo = new CompletableFutureDemo();

        CompletableFuture<String> completableFuturefname = CompletableFuture.supplyAsync(() -> completableFutureDemo.getFirstName());
        CompletableFuture<String> completableFuturelame = CompletableFuture.supplyAsync(() -> completableFutureDemo.getLastName());

        CompletableFuture<String> completableFuture = completableFuturefname.thenCombine(completableFuturelame, (str1, str2) -> str1 + " " + str2);
        String fullname = completableFuture.get();
        System.out.println(fullname);
        System.out.println("done..");

        Thread.sleep(5000);
    }
}
