package com.lpu.demo.config;

import java.util.HashMap;
import java.util.Map;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {
	
	public static final String Recharge_Queue = "Recharge_Queue";
	public static final String Payment_Queue = "Payment_Queue";
	
	public static final String DLQ_NAME = "DL_Queue";
	public static final String DLQ_Exchange = "DLQ_Exchange";
	public static final String DLQ_Key = "DLQ_Key";
	
	public static final String recharge_key = "Recharge_Key";
	public static final String payment_key = "Payment_Key";
	public static final String Exchange_Name = "Recharge_Exchange";
	
	@Bean
	public Queue rechargeQueue()
	{
		return new Queue(Recharge_Queue, true);
	}
	
	@Bean
	public Queue paymentQueue()
	{
		Map<String, Object> args = new HashMap<>();
		args.put("x-message-ttl", 10000); // -> 10 sec try
		args.put("x-dead-letter-exchange", DLQ_Exchange);
		args.put("x-dead-letter-routing-key", DLQ_Key);
		
		return new Queue(Payment_Queue, true, false, false, args);
	}
	
	@Bean
	public Binding paymentBinding()
	{
		return BindingBuilder.bind(paymentQueue()).to(exchange()).with(payment_key);
	}
	
	@Bean
	public DirectExchange exchange()
	{
		return new DirectExchange(Exchange_Name);
	}
	
	@Bean
	public Queue dlq()
	{
		return new Queue(DLQ_NAME, true);
	}
	
	@Bean
	public Binding dqlBinding()
	{
		return BindingBuilder.bind(dlq()).to(dlqExchange()).with(DLQ_Key);
	}
	
	@Bean
	public DirectExchange dlqExchange()
	{
		return new DirectExchange(DLQ_Exchange);
	}
	
	@Bean
	public MessageConverter jsonMessageConverter()
	{
		return new Jackson2JsonMessageConverter();
	}
	
	
	@Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory) {

        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setObservationEnabled(true);   // ADD HERE

        return rabbitTemplate;
    }

    @Bean
    public SimpleRabbitListenerContainerFactory rabbitListenerContainerFactory(
            ConnectionFactory connectionFactory) {

        SimpleRabbitListenerContainerFactory factory =
                new SimpleRabbitListenerContainerFactory();

        factory.setConnectionFactory(connectionFactory);
        factory.setObservationEnabled(true);   // ADD HERE

        return factory;
    }
}
