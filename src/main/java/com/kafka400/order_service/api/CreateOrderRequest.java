package com.kafka400.order_service.api;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record CreateOrderRequest(

        @NotBlank(message = "Customer name is required")
        String customerName,

        @NotBlank(message = "Delivery address is required")
        String deliveryAddress,

        @NotBlank(message = "Item name is required")
        String itemName,

        @Min(value = 1, message = "Quantity must be at least 1")
        int quantity
) {
}
