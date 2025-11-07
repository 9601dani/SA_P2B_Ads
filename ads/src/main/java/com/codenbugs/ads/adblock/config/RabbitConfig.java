package com.codenbugs.ads.adblock.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    // === AD PAID CONFIGURATION ===
    @Value("${rabbitmq.exchange.ad:ad.exchange}")
    private String adExchange;

    @Value("${rabbitmq.routing.ad_paid:ad.paid}")
    private String adPaidRoutingKey;

    @Value("${rabbitmq.queues.ad_paid_notify:ad.paid.queue}")
    private String adPaidQueue;

    @Bean
    public TopicExchange adExchange() {
        return new TopicExchange(adExchange, true, false);
    }

    @Bean
    public Queue adPaidQueue() {
        return new Queue(adPaidQueue, true);
    }

    @Bean
    public Binding adPaidBinding(Queue adPaidQueue, TopicExchange adExchange) {
        return BindingBuilder.bind(adPaidQueue)
                .to(adExchange)
                .with(adPaidRoutingKey);
    }

    // === BLOCK AD ===
    @Value("${rabbitmq.exchange.blockAd:blockAd.exchange}")
    private String blockAdExchange;

    @Value("${rabbitmq.routing.blockAd_created:blockAd.created}")
    private String blockAdCreatedRoutingKey;

    @Value("${rabbitmq.queues.blockAd_created_notify:blockAd.created.queue}")
    private String blockAdCreatedQueue;

    // === REVERT BLOCK AD ===
    @Value("${rabbitmq.exchange.revBlockAd:revBlockAd.exchange}")
    private String revBlockAdExchange;

    @Value("${rabbitmq.routing.revBlockAd_created:revBlockAd.created}")
    private String revBlockAdCreatedRoutingKey;

    @Value("${rabbitmq.queues.revBlockAd_created_notify:revBlockAd.created.queue}")
    private String revBlockAdCreatedQueue;



    // === BLOCK AD CONFIGURATION ===
    @Bean
    public TopicExchange blockAdExchange() {
        return new TopicExchange(blockAdExchange, true, false);
    }

    @Bean
    public Queue blockAdCreatedQueue() {
        return new Queue(blockAdCreatedQueue, true);
    }

    @Bean
    public Binding blockAdBinding(Queue blockAdCreatedQueue, TopicExchange blockAdExchange) {
        return BindingBuilder.bind(blockAdCreatedQueue)
                .to(blockAdExchange)
                .with(blockAdCreatedRoutingKey);
    }

    // === REVERT BLOCK AD CONFIGURATION ===
    @Bean
    public TopicExchange revBlockAdExchange() {
        return new TopicExchange(revBlockAdExchange, true, false);
    }

    @Bean
    public Queue revBlockAdCreatedQueue() {
        return new Queue(revBlockAdCreatedQueue, true);
    }

    @Bean
    public Binding revBlockAdBinding(Queue revBlockAdCreatedQueue, TopicExchange revBlockAdExchange) {
        return BindingBuilder.bind(revBlockAdCreatedQueue)
                .to(revBlockAdExchange)
                .with(revBlockAdCreatedRoutingKey);
    }

    // === COMMON ===
    @Bean
    public Jackson2JsonMessageConverter jackson2JsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory,
                                         Jackson2JsonMessageConverter converter) {
        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(converter);
        return rabbitTemplate;
    }

    // === REVERT AD CONFIGURATION ===
    @Value("${rabbitmq.exchange.revAd:revAd.exchange}")
    private String revAdExchange;

    @Value("${rabbitmq.routing.revAd_created:revAd.created}")
    private String revAdCreatedRoutingKey;

    @Value("${rabbitmq.queues.revAd_created_notify:revAd.created.queue}")
    private String revAdCreatedQueue;

    @Bean
    public TopicExchange revAdExchange() {
        return new TopicExchange(revAdExchange, true, false);
    }

    @Bean
    public Queue revAdCreatedQueue() {
        return new Queue(revAdCreatedQueue, true);
    }

    @Bean
    public Binding revAdBinding(Queue revAdCreatedQueue, TopicExchange revAdExchange) {
        return BindingBuilder.bind(revAdCreatedQueue)
                .to(revAdExchange)
                .with(revAdCreatedRoutingKey);
    }
}

