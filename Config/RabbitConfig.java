package com.parcialito.demo.Config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    @Value("${app.rabbitmq.exchange}")
    private String exchangeName;

    @Value("${app.rabbitmq.queue}")
    private String queueName;

    @Value("${app.rabbitmq.routing-key}")
    private String routingKey;

    @Bean
    public Queue transactionEmailQueue() {
        return new Queue(queueName, true); // Cola duradera
    }

    @Bean
    public DirectExchange transactionExchange() {
        return new DirectExchange(exchangeName);
    }

    @Bean
    public Binding transactionBinding(Queue transactionEmailQueue,
                                      DirectExchange transactionExchange) {
        return BindingBuilder.bind(transactionEmailQueue)
                .to(transactionExchange)
                .with(routingKey);
    }
}
