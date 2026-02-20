package com.seleniumexpress.reactive.Subscriber;

import org.reactivestreams.Subscription;

public class SubscriberImpl implements org.reactivestreams.Subscriber<String> {
    Subscription subscription;
    @Override
    public void onSubscribe(Subscription subscription) {
        System.out.println("onSubscribe method called..");
        this.subscription=subscription;
    }

    @Override
    public void onNext(String s) {
        System.out.println("Data reveived :: "+s);
    }

    @Override
    public void onError(Throwable t) {
        System.out.println("onError method called..");
    }

    @Override
    public void onComplete() {
        System.out.println("onComplete method called..");
    }
    public Subscription getSubscription() {
        return subscription;
    }
}
