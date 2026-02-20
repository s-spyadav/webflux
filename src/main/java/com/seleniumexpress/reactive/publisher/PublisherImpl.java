package com.seleniumexpress.reactive.publisher;

import com.seleniumexpress.reactive.Subscriber.SubscriptionImpl;
import org.reactivestreams.Subscriber;

public class PublisherImpl implements org.reactivestreams.Publisher {
    @Override
    public void subscribe(Subscriber subscriber) {
        SubscriptionImpl subscription = new SubscriptionImpl(subscriber);
        subscriber.onSubscribe(subscription);
    }
}
