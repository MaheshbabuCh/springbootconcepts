package com.dev.mahesh_babu.springbootconcepts;

import com.dev.mahesh_babu.springbootconcepts.eventhandling.services.OrderService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

@SpringBootTest
class SptringbootconceptsApplicationTests {

    @Autowired
    private OrderService orderService;

    @Test
    void contextLoads() {
    }

    @Test
    @Rollback
   public void testOrderCreationEvent() {
        orderService.createOrder();
    }

}
