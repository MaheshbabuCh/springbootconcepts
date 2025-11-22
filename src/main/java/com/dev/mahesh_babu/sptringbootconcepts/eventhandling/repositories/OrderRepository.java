package com.dev.mahesh_babu.springbootconcepts.eventhandling.repositories;

import com.dev.mahesh_babu.springbootconcepts.eventhandling.models.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
}
