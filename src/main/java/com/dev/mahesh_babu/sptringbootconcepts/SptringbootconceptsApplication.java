package com.dev.mahesh_babu.sptringbootconcepts;

import com.dev.mahesh_babu.sptringbootconcepts.eventhandling.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SptringbootconceptsApplication implements ApplicationRunner {

    private final OrderService orderService;

    @Autowired
    public SptringbootconceptsApplication(OrderService orderService) {
        this.orderService = orderService;
    }

    public static void main(String[] args) {
        SpringApplication.run(SptringbootconceptsApplication.class, args);
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {

        orderService.createOrder();

    }
}
