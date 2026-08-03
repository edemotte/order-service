package com.kafka400.order_service.service;

import com.kafka400.order_service.api.CreateOrderRequest;
import com.kafka400.order_service.domain.Order;
import com.kafka400.order_service.event.OrderCreatedEvent;
import com.kafka400.order_service.event.OrderEventPublisher;
import com.kafka400.order_service.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderEventPublisher orderEventPublisher;

    public OrderService(OrderRepository orderRepository,
                        OrderEventPublisher orderEventPublisher
    ) {
        this.orderRepository = orderRepository;
        this.orderEventPublisher = orderEventPublisher;
    }

    @Transactional
    public Order createOrder(CreateOrderRequest request) {
        Order order = new Order(
                UUID.randomUUID().toString(),
                request.customerName(),
                request.deliveryAddress(),
                request.itemName(),
                request.quantity()
        );

        Order savedOrder = orderRepository.save(order);

        OrderCreatedEvent event = new OrderCreatedEvent(
                UUID.randomUUID().toString(),
                savedOrder.getOrderId(),
                savedOrder.getCustomerName(),
                savedOrder.getDeliveryAddress(),
                savedOrder.getItemName(),
                savedOrder.getQuantity()
        );

        orderEventPublisher.publish(event);

        return orderRepository.save(order);
    }
}
