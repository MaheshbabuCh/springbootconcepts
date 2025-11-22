package com.dev.mahesh_babu.sptringbootconcepts.eventhandling.eventlisteners;

import com.dev.mahesh_babu.sptringbootconcepts.eventhandling.eventpayloads.OrderCreatedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
public class OrderEventsListener {

    @EventListener
    public void onOrderCreatedSendEmail(OrderCreatedEvent event) {
        System.out.println("Hey User, your order " + event.getOrderId() + " is created successfully. Status: " + event.getOrderStatus());
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void onOrderCreatedUpdateInventory(OrderCreatedEvent event) {
        System.out.println("Updating inventory for order " + event.getOrderId() + " with status: " + event.getOrderStatus());
    }

    @EventListener
    @Async("asyncExecutor")
    public void onOrderCreateSendAnalyticsData(OrderCreatedEvent event) {
        System.out.println("Running in thread: " + Thread.currentThread().getName());
        System.out.println("Sending analytics data for order " + event.getOrderId() + " with status: " + event.getOrderStatus());
        updateLogs();
        sendEventsToKafka();
    }

    public void updateLogs(){
        System.out.println("Updating logs for order events");
    }

    public void sendEventsToKafka(){
        System.out.println("Sending order events to Kafka topic");
    }
}
