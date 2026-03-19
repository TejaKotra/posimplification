package se.telenor.posimplification.integration.rabbit;

import org.springframework.amqp.core.Message;
import org.springframework.amqp.core.MessageDeliveryMode;
import org.springframework.amqp.core.MessagePostProcessor;
import org.springframework.stereotype.Component;

import java.time.ZonedDateTime;
import java.util.Date;
import java.util.UUID;

@Component
public class RabbitMessagePostProcessor implements MessagePostProcessor {

  @Override
  public Message postProcessMessage(Message message) {
    message.getMessageProperties().setDeliveryMode(MessageDeliveryMode.PERSISTENT);
    message.getMessageProperties().setMessageId(UUID.randomUUID().toString());
    message.getMessageProperties().setTimestamp(Date.from(ZonedDateTime.now().toInstant()));

    return message;
  }
}