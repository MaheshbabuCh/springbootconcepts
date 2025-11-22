package com.dev.mahesh_babu.sptringbootconcepts.eventhandling.eventpayloads;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderCreatedEvent {

    Long orderId;
    OrderStatus orderStatus;


    public OrderCreatedEvent(Long orderId) {
        this(orderId, OrderStatus.CREATED);
    }

    public OrderCreatedEvent(Long orderId, OrderStatus orderStatus) {
        this.orderId = orderId;
        this.orderStatus = orderStatus;
    }
}
