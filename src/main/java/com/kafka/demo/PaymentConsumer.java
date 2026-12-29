package com.kafka.demo;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class PaymentConsumer {
    
    @KafkaListener(groupId = "payment-group", topics = "order-events")
    public void orderConsumer(OrderModel orderModel){
        log.info("Payment Service received event: " + orderModel);
        log.info( "Processing payment for order: " + orderModel.orderId());

    }
}
