package com.alga.textprocessor.textprocessorservice.infrastructure.rabbitmq;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitAdmin;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class RabbitMQConfig {

    public static final String FANOUT_RESULT_EXCHANGE = "post-service.post-processing-result.v1.e";
    public static final String QUEUE_PROCESSING = "text-processor-service.post-processing.v1.q";
    public static final String DEAD_LETTER_QUEUE_PROCESSING = "text-processor-service.post-processing.v1.dlq";

    @Bean
    public Jackson2JsonMessageConverter jackson2JsonMessageConverter(ObjectMapper objectMapper) {
        return new Jackson2JsonMessageConverter(objectMapper);
    }

    @Bean
    public RabbitAdmin rabbitAdmin(ConnectionFactory connectionFactory) {
        return new RabbitAdmin(connectionFactory);
    }

    @Bean
    public FanoutExchange resultExchange() {
        return ExchangeBuilder.fanoutExchange(FANOUT_RESULT_EXCHANGE).build();
    }

    @Bean
    public Queue queueProcessing() {
        Map<String, Object> args = new HashMap<>();
        args.put("x-dead-letter-exchange", "");
        args.put("x-dead-letter-routing-key", DEAD_LETTER_QUEUE_PROCESSING);
        return QueueBuilder.durable(QUEUE_PROCESSING).withArguments(args).build();
    }

    @Bean
    public Queue deadLetterProcessingQueue() {
        return QueueBuilder.durable(DEAD_LETTER_QUEUE_PROCESSING).build();
    }

    public FanoutExchange processingExchange() {
        return ExchangeBuilder.fanoutExchange("text-processor-service.post-processing.v1.e").build();
    }

    @Bean
    public Binding binding() {
        return BindingBuilder.bind(queueProcessing()).to(processingExchange());
    }
}
