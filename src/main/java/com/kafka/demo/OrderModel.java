package com.kafka.demo;

public record OrderModel(
    String eventType,
    String orderId,
    String orderName
) {}