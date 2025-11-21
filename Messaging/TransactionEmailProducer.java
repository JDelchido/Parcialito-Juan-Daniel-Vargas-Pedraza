package com.parcialito.demo.Messaging;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class TransactionEmailProducer {

    private final RabbitTemplate rabbitTemplate;

    @Value("${app.rabbitmq.exchange}")
    private String exchangeName;

    @Value("${app.rabbitmq.routing-key}")
    private String routingKey;

    public TransactionEmailProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendTransactionEmail(TransactionEmailMessage message) {
        System.out.println("[PRODUCER] Enviando mensaje a la cola: " + message.getTransactionId());
        rabbitTemplate.convertAndSend(exchangeName, routingKey, message);
    }
}
