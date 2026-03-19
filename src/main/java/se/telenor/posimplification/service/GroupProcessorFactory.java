package se.telenor.posimplification.service;

import se.telenor.posimplification.orchestration.workflow.WorkflowActivityBase;

@FunctionalInterface
public interface GroupProcessorFactory {
    GroupProcessor create(WorkflowActivityBase activities);
}
