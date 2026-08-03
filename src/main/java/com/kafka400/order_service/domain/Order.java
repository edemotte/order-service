package com.kafka400.order_service.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;

@Getter
@Entity
@Table(name = "orders")
public class Order {

    @Id
    private String orderId;

    @Column(nullable = false)
    private String customerName;

    @Column(nullable = false)
    private String deliveryAddress;

    @Column(nullable = false)
    private String itemName;

    @Column(nullable = false)
    private int quantity;

    protected Order() {
        // Required by JPA
    }

    public Order(
            String orderId,
            String customerName,
            String deliveryAddress,
            String itemName,
            int quantity
    ) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.deliveryAddress = deliveryAddress;
        this.itemName = itemName;
        this.quantity = quantity;
    }

}