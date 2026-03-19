package se.telenor.posimplification.configuration.rabbit;

import lombok.extern.slf4j.Slf4j;
import org.aopalliance.intercept.MethodInterceptor;
import org.aopalliance.intercept.MethodInvocation;
import org.slf4j.MDC;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.core.MessagePostProcessor;
import org.springframework.stereotype.Component;
import se.telenor.posimplification.constants.LogConstants;

@Slf4j
@Component
public class Slf4jMDCFilterForRabbitListener implements MessagePostProcessor, MethodInterceptor {

  @Override
  public Message postProcessMessage(Message message) {
    MDC.clear();

    MDC.put(LogConstants.MESSAGE_ID, message.getMessageProperties().getMessageId());
    MDC.put(LogConstants.MESSAGE_TIMESTAMP, String.valueOf(message.getMessageProperties().getTimestamp()));

    return message;
  }

  @Override
  public Object invoke(MethodInvocation invocation) throws Throwable {
    try {
      return invocation.proceed();
    } finally {
      MDC.clear();
    }
  }
}
