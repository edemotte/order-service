package com.kafka400.order_service.entity;

import jakarta.persistence.*;
//import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@NoArgsConstructor
@Getter
@Entity
@Table(name = "customer_order")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID orderId;

    @Column(nullable = false)
    private String customerName;

    @Column(nullable = false)
    private String deliveryAddress;

    @Column(nullable = false)
    private String itemName;

    @Column(nullable = false)
    private int quantity;

    //    @Builder
    public Order(
            String customerName,
            String deliveryAddress,
            String itemName,
            int quantity
    ) {
        this.customerName = customerName;
        this.deliveryAddress = deliveryAddress;
        this.itemName = itemName;
        this.quantity = quantity;
    }
}