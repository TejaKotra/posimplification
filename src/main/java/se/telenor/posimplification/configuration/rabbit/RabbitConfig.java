package se.telenor.posimplification.configuration.rabbit;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.amqp.SimpleRabbitListenerContainerFactoryConfigurer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import se.telenor.posimplification.integration.rabbit.RabbitMessagePostProcessor;

@Slf4j
@Configuration
public class RabbitConfig {

  @Value("${dl.exchange.name}")
  private String dlExchangeName;
  @Value("${dl.product.ordering.routing.key}")
  private String dlProductOrderRoutingKey;

  @Value("${exchange.name}")
  private String exchangeName;

  @Value("${product.order.create.queue.name}")
  private String productOrderCreateQueueName;

  @Value("${product.order.create.routing.key}")
  private String productOrderCreateRoutingKey;

  @Value("${resource.order.state.change.queue.name}")
  private String resourceOrderQueueName;

  @Value("${resource.order.state.change.routing.key}")
  private String resourceOrderRoutingKey;

  private static final String X_DEAD_LETTER_EXCHANGE = "x-dead-letter-exchange";
  private static final String X_DEAD_LETTER_ROUTING_KEY = "x-dead-letter-routing-key";

  @Bean(name = "productOrderCreateQueue")
  Queue productOrderCreateQueue() {
    return QueueBuilder.durable(productOrderCreateQueueName)
        .withArgument(X_DEAD_LETTER_EXCHANGE, dlExchangeName)
        .withArgument(X_DEAD_LETTER_ROUTING_KEY, dlProductOrderRoutingKey)
        .build();
  }

  @Bean(name = "resourceOrderQueue")
  Queue resourceOrderQueue() {
    return QueueBuilder.durable(resourceOrderQueueName)
            .withArgument(X_DEAD_LETTER_EXCHANGE, dlExchangeName)
            .withArgument(X_DEAD_LETTER_ROUTING_KEY, dlProductOrderRoutingKey)
            .build();
  }

  @Bean
  @Profile({"local", "cucumber"})
  TopicExchange topicExchange() {
    return getDefaultExchange();
  }

  TopicExchange getDefaultExchange() {
    return new TopicExchange(exchangeName, true, false);
  }

  @Bean
  Binding productOrderCreateBinding(@Qualifier("productOrderCreateQueue") Queue queue) {
    return BindingBuilder.bind(queue).to(getDefaultExchange()).with(productOrderCreateRoutingKey);
  }

  @Bean
  Binding resourceOrderQueueBinding(@Qualifier("resourceOrderQueue") Queue queue) {
    return BindingBuilder.bind(queue).to(getDefaultExchange()).with(resourceOrderRoutingKey);
  }

  @Bean
  public MessageConverter jsonMessageConverter(ObjectMapper objectMapper) {
    return new Jackson2JsonMessageConverter(objectMapper);
  }

  @Bean
  public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory, MessageConverter messageConverter,
      RabbitMessagePostProcessor rabbitMessagePostProcessor) {
    final var rabbitTemplate = new RabbitTemplate(connectionFactory);
    rabbitTemplate.setMessageConverter(messageConverter);
    rabbitTemplate.addBeforePublishPostProcessors(rabbitMessagePostProcessor);
    String sb = "\n" + "host: " + connectionFactory.getHost()
        + ", port:" + connectionFactory.getPort()
        + ", vhost: " + connectionFactory.getVirtualHost()
        + ", user: " + connectionFactory.getUsername();
    log.info("ConnectionFactory configuration: {}", sb);
    return rabbitTemplate;
  }

  @Bean(name = "rabbitListenerContainerFactory")
  public SimpleRabbitListenerContainerFactory simpleRabbitListenerContainerFactory(
      SimpleRabbitListenerContainerFactoryConfigurer configurer,
      ConnectionFactory connectionFactory, Slf4jMDCFilterForRabbitListener slf4jMDCFilterForRabbitListener) {
    var factory = new SimpleRabbitListenerContainerFactory();
    factory.setAfterReceivePostProcessors(slf4jMDCFilterForRabbitListener);
    factory.setAdviceChain(slf4jMDCFilterForRabbitListener);
    configurer.configure(factory, connectionFactory);
    return factory;
  }

}