package com.dev.mahesh_babu.springbootconcepts.eventhandling.services;

import com.dev.mahesh_babu.springbootconcepts.eventhandling.eventpayloads.OrderCreatedEvent;
import com.dev.mahesh_babu.springbootconcepts.eventhandling.handlers.OrderHandler;
import com.dev.mahesh_babu.springbootconcepts.eventhandling.models.Order;
import com.dev.mahesh_babu.springbootconcepts.eventhandling.repositories.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {

    ApplicationEventPublisher eventPublisher;
    OrderRepository orderRepository;
    OrderHandler orderHandler;

    @Autowired
    public OrderService(ApplicationEventPublisher eventPublisher, OrderRepository orderRepository, OrderHandler orderHandler) {
        this.eventPublisher = eventPublisher;
        this.orderRepository = orderRepository;
        this.orderHandler = orderHandler;
    }

    @Transactional(rollbackFor = Exception.class)
    public void createOrder() {
        Order order = orderHandler.buildOrder();

        Order savedOrder = orderRepository.save(order);
        System.out.println("Creating order " + savedOrder.getId());

        // Programmatic rollback example (uncomment to force rollback without throwing):
        // TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();

        eventPublisher.publishEvent(new OrderCreatedEvent(savedOrder.getId()));
    }


}
