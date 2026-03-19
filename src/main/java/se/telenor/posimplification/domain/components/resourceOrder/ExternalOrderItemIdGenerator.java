package se.telenor.posimplification.domain.components.resourceOrder;

import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class ExternalOrderItemIdGenerator {
    public ExternalOrderItemIdGenerator() {
    }

    public String generateNewExternalOrderItemId() {
        return UUID.randomUUID().toString();
    }
}