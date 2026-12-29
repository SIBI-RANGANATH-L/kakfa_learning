package com.kafka.demo;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class OrderProducer {
    private final KafkaTemplate<String,OrderModel> kafkaTemplate;

    public OrderProducer(KafkaTemplate<String,OrderModel> kafkaTemplate){
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishOrder(OrderModel orderModel){
        kafkaTemplate.send(
            "order-events",
            orderModel.orderId(),
            orderModel
        ).whenComplete((result, exception)->{
            if(exception!=null){
                log.info("Kafka publishing failed: " + exception.getMessage());
            }
            else{
                log.info("Published to partition: " +
                    result.getRecordMetadata().partition());
            }
        });
    }
}
