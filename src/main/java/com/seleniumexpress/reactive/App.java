package com.seleniumexpress.reactive;

import com.seleniumexpress.reactive.Subscriber.SubscriberImpl;
import com.seleniumexpress.reactive.publisher.PublisherImpl;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        PublisherImpl publisherImpl = new PublisherImpl();
        SubscriberImpl subscriberimpl = new SubscriberImpl();
        publisherImpl.subscribe(subscriberimpl);
        subscriberimpl.getSubscription().request(2);
        subscriberimpl.getSubscription().request(2);
        subscriberimpl.getSubscription().cancel();
        subscriberimpl.getSubscription().request(2);



    }
}
