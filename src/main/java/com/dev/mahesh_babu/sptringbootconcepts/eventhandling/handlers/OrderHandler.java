package com.dev.mahesh_babu.sptringbootconcepts.eventhandling.handlers;

import com.dev.mahesh_babu.sptringbootconcepts.eventhandling.eventpayloads.OrderStatus;
import com.dev.mahesh_babu.sptringbootconcepts.eventhandling.models.Order;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class OrderHandler {

    public Order buildOrder() {
        // Logic to save order to database can be added here

        Order order = new Order();
        order.setOrderNumber("ORD123456");
        order.setOrderStatus(OrderStatus.CREATED);
        order.setCreatedAt(new Date());

        System.out.println("Order build with order number: " + order.getOrderNumber());
        return order;
    }
}
