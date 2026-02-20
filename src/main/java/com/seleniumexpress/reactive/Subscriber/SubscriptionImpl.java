package com.seleniumexpress.reactive.Subscriber;

import com.github.javafaker.Faker;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public class SubscriptionImpl implements Subscription {
    private Subscriber subscriber;

    Faker faker = Faker.instance();
    int max = 10;
    int count = 0;
    boolean isCancelled = false;
    public SubscriptionImpl(Subscriber subscriber){
        this.subscriber=subscriber;
    }

    @Override
    public void request(long n) {
        if(isCancelled){
            return;
        }
        System.out.println("request method called.."+n);
        for (int i = 0; i < n & count<max; i++) {
            subscriber.onNext(faker.name().firstName()+" "+faker.name().lastName());
            count++;
        }

    }

    @Override
    public void cancel() {
        System.out.println("cancel method callled");
        isCancelled = true;
    }
}
