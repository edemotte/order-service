package com.kafka400.order_service.service;

import com.kafka400.order_service.dto.CreateOrderRequest;
import com.kafka400.order_service.entity.Order;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestBody;

public interface OrderService {
    Order createOrder(@Valid @RequestBody CreateOrderRequest request);
}
