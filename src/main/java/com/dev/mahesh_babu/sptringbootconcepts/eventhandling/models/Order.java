package com.dev.mahesh_babu.sptringbootconcepts.eventhandling.models;


import com.dev.mahesh_babu.sptringbootconcepts.eventhandling.eventpayloads.OrderStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.Setter;

@Entity(name= "OrderTable")
@Getter
@Setter
public class Order extends BaseModel{

    String orderNumber;
    @Enumerated(EnumType.STRING)
    OrderStatus orderStatus;

}
