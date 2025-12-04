package com.projetoB.GustavoMartins.ProjetoB.config;

import org.springframework.amqp.core.AmqpAdmin;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.Binding.DestinationType;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct;

@Component
public class MQConfig {

    public static final String QUEUE_NAME = "provac2GustavoMartins";
    public static final String EXCHANGE_NAME = "text.processor.exchange";

    @Autowired
    private AmqpAdmin amqpAdmin;

    private Queue queue;

    private Queue createQueue(String queueName){
        return new Queue(queueName, true, false, false);
    }

    private DirectExchange createDirectExchange(){
        return new DirectExchange(EXCHANGE_NAME);
    }

    @PostConstruct
    private void Create (){
        this.queue = createQueue(QUEUE_NAME);

        DirectExchange directExchange = createDirectExchange();

        Binding binding = new Binding(
                queue.getName(),
                DestinationType.QUEUE,
                directExchange.getName(),
                queue.getName(),
                null
        );

        amqpAdmin.declareQueue(queue);
        amqpAdmin.declareExchange(directExchange);
        amqpAdmin.declareBinding(binding);
    }
}
